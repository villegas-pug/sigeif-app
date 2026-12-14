package microservice.shared_data.services;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellCopyPolicy;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFTable;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;

import lombok.extern.log4j.Log4j2;
import microservice.shared_data.exceptions.ExcelTemplateException;

/**
 * Genera reportes Excel volcando un dataset (columnas de un cursor de SP) en una
 * plantilla `.xlsx` ubicada en `resources`, preservando su diseño.
 * <p>
 * Contrato de la plantilla:
 * <ul>
 * <li>El mapeo es por posición: la columna i del dataset se escribe en la
 * columna `startColumn + i`. No se usan nombres ni marcadores.</li>
 * <li>La fila `startRow` (base 1) es la fila prototipo: sus estilos, formatos y
 * fórmulas se replican en cada registro. Los valores que contenga se
 * reemplazan.</li>
 * <li>Las filas ubicadas debajo de `startRow` se consideran pie (p. ej. totales)
 * y se desplazan hacia abajo para conservarlas.</li>
 * <li>Todas las celdas de datos reciben borde fino negro.</li>
 * </ul>
 * Limitaciones: gráficos y rangos de validación de datos no se redimensionan.
 * El libro se procesa en memoria.
 */
@Log4j2
public class BaseExcelTemplateReportingService {

   private static final String TEMPLATE_EXTENSION = ".xlsx";
   private static final String DATE_FORMAT = "dd/mm/yyyy";

   /**
    * @param baseResourcePath ruta relativa dentro de `resources` (p. ej.
    *                         `templates/excel/`).
    * @param fileName         nombre de la plantilla (p. ej. `reporte.xlsx`).
    * @param options          posición de inserción (base 1).
    * @param dataset          filas del reporte; el orden de claves del primer
    *                         registro define el orden de columnas.
    * @return contenido del archivo `.xlsx` generado.
    */
   public byte[] generateFromTemplate(String baseResourcePath, String fileName,
         ExcelTemplateOptions options, List<Map<String, Object>> dataset) {

      if (options == null) {
         throw new ExcelTemplateException("Las opciones de plantilla son obligatorias");
      }
      if (dataset == null || dataset.isEmpty()) {
         throw new ExcelTemplateException("El dataset no puede ser nulo ni vacío");
      }

      String resourcePath = this.resolveResourcePath(baseResourcePath, fileName);

      try (InputStream input = new ClassPathResource(resourcePath).getInputStream();
            XSSFWorkbook workbook = new XSSFWorkbook(input);
            ByteArrayOutputStream output = new ByteArrayOutputStream()) {

         XSSFSheet sheet = this.resolveSheet(workbook, options.sheetName(), resourcePath);
         this.fillSheet(workbook, sheet, options, dataset);

         // * Las fórmulas se recalculan al abrir el archivo en Excel
         workbook.setForceFormulaRecalculation(true);
         workbook.write(output);
         return output.toByteArray();

      } catch (IOException e) {
         log.error("No se pudo generar el reporte desde la plantilla {}: {}", resourcePath, e.getMessage());
         throw new ExcelTemplateException("No se pudo generar el reporte desde la plantilla: " + resourcePath, e);
      }
   }

   private String resolveResourcePath(String baseResourcePath, String fileName) {

      String base = baseResourcePath == null ? "" : baseResourcePath.trim().replace('\\', '/');
      while (base.startsWith("/")) {
         base = base.substring(1);
      }
      if (!base.isEmpty() && !base.endsWith("/")) {
         base = base.concat("/");
      }

      // * Evita salir de la ruta base (path traversal)
      if (base.contains("..") || base.contains(":")) {
         throw new ExcelTemplateException("Ruta base de plantilla no válida: " + baseResourcePath);
      }
      if (fileName == null || fileName.isBlank() || fileName.contains("/") || fileName.contains("\\")
            || fileName.contains("..") || !fileName.toLowerCase().endsWith(TEMPLATE_EXTENSION)) {
         throw new ExcelTemplateException("Nombre de plantilla no válido (se espera un archivo "
               + TEMPLATE_EXTENSION + " sin ruta): " + fileName);
      }

      return base.concat(fileName);
   }

   private XSSFSheet resolveSheet(XSSFWorkbook workbook, String sheetName, String resourcePath) {

      if (workbook.getNumberOfSheets() == 0) {
         throw new ExcelTemplateException("La plantilla no tiene hojas: " + resourcePath);
      }
      if (sheetName == null || sheetName.isBlank()) {
         return workbook.getSheetAt(0);
      }

      XSSFSheet sheet = workbook.getSheet(sheetName);
      if (sheet == null) {
         throw new ExcelTemplateException("La hoja '" + sheetName + "' no existe en la plantilla: " + resourcePath);
      }
      return sheet;
   }

   private void fillSheet(XSSFWorkbook workbook, XSSFSheet sheet, ExcelTemplateOptions options,
         List<Map<String, Object>> dataset) {

      int startRowIndex = options.startRow() - 1;
      int startColIndex = options.startColumn() - 1;
      int rowCount = dataset.size();

      // * El orden de claves del cursor (LinkedCaseInsensitiveMap) define el orden de columnas
      List<String> columns = new ArrayList<>(dataset.get(0).keySet());

      if (startRowIndex + rowCount > SpreadsheetVersion.EXCEL2007.getMaxRows()) {
         throw new ExcelTemplateException("El reporte supera el máximo de filas de Excel: " + rowCount);
      }
      if (startColIndex + columns.size() > SpreadsheetVersion.EXCEL2007.getMaxColumns()) {
         throw new ExcelTemplateException("El reporte supera el máximo de columnas de Excel: " + columns.size());
      }

      // * 1. Estilos con borde por columna, a partir de la fila prototipo
      XSSFCellStyle[] borderStyles = this.buildBorderStyles(workbook, sheet.getRow(startRowIndex), startColIndex,
            columns.size());
      XSSFCellStyle[] dateStyles = new XSSFCellStyle[columns.size()];

      // * 2. Reserva espacio y replica la fila prototipo
      this.makeRoom(sheet, startRowIndex, rowCount);

      // * 3. Escribe los registros
      for (int i = 0; i < rowCount; i++) {
         XSSFRow row = sheet.getRow(startRowIndex + i);
         if (row == null) {
            row = sheet.createRow(startRowIndex + i);
         }
         Map<String, Object> record = dataset.get(i);

         for (int j = 0; j < columns.size(); j++) {
            XSSFCell cell = row.getCell(startColIndex + j);
            if (cell == null) {
               cell = row.createCell(startColIndex + j);
            }
            this.writeCell(workbook, cell, record.get(columns.get(j)), borderStyles, dateStyles, j);
         }
      }

      // * 4. Amplía las tablas de Excel que contienen la fila prototipo
      this.resizeTables(sheet, startRowIndex, rowCount);
   }

   private XSSFCellStyle[] buildBorderStyles(XSSFWorkbook workbook, XSSFRow prototypeRow, int startColIndex,
         int columnCount) {

      XSSFCellStyle[] styles = new XSSFCellStyle[columnCount];

      for (int j = 0; j < columnCount; j++) {
         XSSFCell prototypeCell = prototypeRow == null ? null : prototypeRow.getCell(startColIndex + j);

         XSSFCellStyle style = workbook.createCellStyle();
         if (prototypeCell != null) {
            style.cloneStyleFrom(prototypeCell.getCellStyle());
         }

         // * Fuerza el borde conservando color de fondo, fuente y formato de la plantilla
         style.setBorderLeft(BorderStyle.THIN);
         style.setBorderRight(BorderStyle.THIN);
         style.setBorderTop(BorderStyle.THIN);
         style.setBorderBottom(BorderStyle.THIN);
         style.setLeftBorderColor(IndexedColors.BLACK.getIndex());
         style.setRightBorderColor(IndexedColors.BLACK.getIndex());
         style.setTopBorderColor(IndexedColors.BLACK.getIndex());
         style.setBottomBorderColor(IndexedColors.BLACK.getIndex());

         styles[j] = style;
      }

      return styles;
   }

   /**
    * Desplaza el pie de la plantilla y copia la fila prototipo (estilos, alto de
    * fila y fórmulas con referencias relativas ajustadas) en las filas nuevas.
    */
   private void makeRoom(XSSFSheet sheet, int startRowIndex, int rowCount) {

      if (rowCount <= 1) {
         return;
      }

      int lastRowIndex = sheet.getLastRowNum();
      if (lastRowIndex > startRowIndex) {
         // * También ajusta fórmulas, celdas combinadas y formato condicional del pie
         sheet.shiftRows(startRowIndex + 1, lastRowIndex, rowCount - 1);
      }

      if (sheet.getRow(startRowIndex) == null) {
         return;
      }

      CellCopyPolicy policy = new CellCopyPolicy.Builder()
            .cellValue(false)
            .cellStyle(true)
            .cellFormula(true)
            .rowHeight(true)
            .mergedRegions(false)
            .condenseRows(false)
            .build();

      for (int i = 1; i < rowCount; i++) {
         sheet.copyRows(startRowIndex, startRowIndex, startRowIndex + i, policy);
      }
   }

   private void writeCell(XSSFWorkbook workbook, XSSFCell cell, Object value, XSSFCellStyle[] borderStyles,
         XSSFCellStyle[] dateStyles, int columnPosition) {

      // * Elimina valor o fórmula heredados de la fila prototipo
      cell.setBlank();

      XSSFCellStyle style = borderStyles[columnPosition];

      switch (value) {
         case null -> {
            // * Celda vacía
         }
         case Number number -> cell.setCellValue(number.doubleValue());
         case Boolean bool -> cell.setCellValue(bool);
         case Date date -> {
            cell.setCellValue(date);
            style = this.dateStyle(workbook, borderStyles, dateStyles, columnPosition);
         }
         case LocalDateTime dateTime -> {
            cell.setCellValue(dateTime);
            style = this.dateStyle(workbook, borderStyles, dateStyles, columnPosition);
         }
         case LocalDate localDate -> {
            cell.setCellValue(localDate);
            style = this.dateStyle(workbook, borderStyles, dateStyles, columnPosition);
         }
         default -> cell.setCellValue(value.toString());
      }

      cell.setCellStyle(style);
   }

   /** Si la plantilla no define formato de fecha para la columna, aplica dd/mm/yyyy. */
   private XSSFCellStyle dateStyle(XSSFWorkbook workbook, XSSFCellStyle[] borderStyles, XSSFCellStyle[] dateStyles,
         int columnPosition) {

      XSSFCellStyle base = borderStyles[columnPosition];
      if (base.getDataFormat() != 0) {
         return base;
      }

      if (dateStyles[columnPosition] == null) {
         XSSFCellStyle style = workbook.createCellStyle();
         style.cloneStyleFrom(base);
         style.setDataFormat(workbook.getCreationHelper().createDataFormat().getFormat(DATE_FORMAT));
         dateStyles[columnPosition] = style;
      }
      return dateStyles[columnPosition];
   }

   private void resizeTables(XSSFSheet sheet, int startRowIndex, int rowCount) {

      if (rowCount <= 1) {
         return;
      }

      for (XSSFTable table : sheet.getTables()) {
         AreaReference area = table.getCellReferences();
         CellReference first = area.getFirstCell();
         CellReference last = area.getLastCell();

         if (first.getRow() <= startRowIndex && startRowIndex <= last.getRow()) {
            CellReference newLast = new CellReference(last.getRow() + rowCount - 1, last.getCol());
            table.setCellReferences(new AreaReference(first, newLast, SpreadsheetVersion.EXCEL2007));
         }
      }
   }

}
