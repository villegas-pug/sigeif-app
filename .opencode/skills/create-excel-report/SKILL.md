---
name: create-excel-report
description: Use ONLY when adding an HTTP Excel download report to an existing SIGEIF business module using an Oracle stored procedure dataset.
---

# Create Excel Report

Use this skill only for an HTTP download report in an existing business module. Do not use it for scheduled reporting.

## Gate

Require microservice, existing module, exact stored-procedure name, complete procedure body, report method name, endpoint, and filename. Inspect the module's repository, service, reporting service, and controller. If multiple controllers are valid, ask the user to choose.

The destination controller must extend `BaseRestController`; ask before changing inheritance. Ask before changing repository architecture if it does not already use `BaseOracleRepository`.

## Rules

- The procedure already exists; do not create it or a database migration.
- Infer parameters and cursor output from the procedure body.
- Preserve the chain: controller -> reporting service -> module service -> repository -> stored procedure.
- Retrieve datasets through `BaseOracleRepository` as `List<Map<String, Object>>` unless the approved request changes that contract.
- Use the existing Apache POI reporting base pattern and `BaseRestController.buildDownloadResponseEntity(...)`.
- Infer spreadsheet headers and values from dataset rows. Empty datasets must throw `NotFoundException()`.

## Template variant

Use it only when the request provides an Excel template. Otherwise keep the dynamic-header flow above.

- Additional inputs: template file name, the base path inside `resources` (default `templates/excel/`), and the start row (1-based, mandatory). Ask for any missing one; start column defaults to 1 and the sheet to the first.
- The template lives in the module at `src/main/resources/<base path>/<file name>`. Never create or edit the binary; if it is missing, say so in the summary.
- Call `super.excelTemplateReportingService.generateFromTemplate(basePath, fileName, ExcelTemplateOptions.startingAtRow(n), dataset)` from the reporting service instead of `apachePOIReportingService.generateDynamicExcelFile(...)`. The reporting service must extend `BaseReportingService`.
- Base path and file name are constants of the reporting service, never request values. Keep `NotFoundException()` for empty datasets before calling the service.
- Mapping is positional: document in a comment, next to the constants, the cursor column order and that it must match the template columns, plus the start row. Do not infer column names from the template.
- Do not modify `BaseExcelTemplateReportingService` or `ExcelTemplateOptions`; ask before any change in `shared-data`.

## Summary

Report selected controller, methods added by layer, procedure mapping, endpoint, filename, empty-dataset policy, files changed, and verification not run. Do not run tests, builds, compilations, services, or Git actions.
