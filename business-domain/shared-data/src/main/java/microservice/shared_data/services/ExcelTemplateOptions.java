package microservice.shared_data.services;

/**
 * Posición de inserción de los registros dentro de una plantilla Excel.
 * <p>
 * Todas las posiciones son de base 1, tal como se ven en Excel (fila 1 = primera fila).
 *
 * @param startRow    fila donde se insertan los registros; es también la fila
 *                    prototipo de estilos y fórmulas. Obligatoria, mínimo 1.
 * @param startColumn columna donde se escribe el primer campo del dataset. Mínimo 1.
 * @param sheetName   hoja de la plantilla; si es nula o vacía se usa la primera.
 */
public record ExcelTemplateOptions(int startRow, int startColumn, String sheetName) {

   public ExcelTemplateOptions {
      if (startRow < 1) {
         throw new IllegalArgumentException("startRow debe ser >= 1 (base 1), recibido: " + startRow);
      }
      if (startColumn < 1) {
         throw new IllegalArgumentException("startColumn debe ser >= 1 (base 1), recibido: " + startColumn);
      }
   }

   /** Inserta desde la columna 1 de la primera hoja. */
   public static ExcelTemplateOptions startingAtRow(int startRow) {
      return new ExcelTemplateOptions(startRow, 1, null);
   }

}
