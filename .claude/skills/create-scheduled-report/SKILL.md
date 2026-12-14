---
name: create-scheduled-report
description: Use ONLY when creating a SIGEIF scheduling module that runs an Oracle stored procedure on cron and saves an Excel file.
metadata:
  harness-sync:
    version: 1
    origin:
      harness: opencode
      name: create-scheduled-report
      path: ".opencode/skills/create-scheduled-report/SKILL.md"
    source_sha256: "b2bdf7da725ba6e24d8d1bdd0dd112c2fb9a7ecef02f15aba9cd83eeef67ef2b"
    files: []
    transformations: [add-provenance]
    losses: []
    generated_sha256: "4a57e7e64c7f2f5f272f968b1006e47a7858e1acf73aa5d7576dd46bca96446d"
    synced_at: "2026-12-13T06:56:21Z"
---

# Create Scheduled Report

Use this skill only under `business-domain/scheduling/`. It is separate from HTTP reporting.

## Gate

Require a kebab-case module name, kebab-case report name, exact stored-procedure name, and either a complete procedure body or a complete IN parameter list. Confirm the cron expression; suggest `0 0 8 * * *` only as a default. Verify the module and report do not already exist.

The OUT cursor is `p_resultado`. Do not infer a different cursor name.

## Rules

- Follow the existing scheduling structure: properties, domain use case, infrastructure implementation, scheduler, and module exception.
- Use `BaseRepository`, `BaseReportingService`, and `BaseScheduler`; do not replace them or modify transversal scheduling infrastructure.
- Generate the Excel file from `List<Map<String, Object>>`. Throw the module-specific `NotFoundException` for an empty dataset.
- Add only the required block to `business-domain/scheduling/src/main/resources/application.yml`; do not modify profile files.
- Ask before editing `shared/`, existing scheduler configuration outside the new block, or another module.
- Never start the scheduling service or trigger schedulers as verification.

## Template variant

Use it only when the request provides an Excel template; otherwise keep `generateExcelFileAndSave`.

- Additional inputs: template file name, base path inside the scheduling module's `resources` (default `templates/excel/`), and start row (1-based, mandatory). Start column defaults to 1.
- Call `generateTemplateExcelFileAndSave(basePath, fileName, ExcelTemplateOptions.startingAtRow(n), dataset)` from `BaseReportingService` instead of `generateExcelFileAndSave`. It keeps the configured output path and file name.
- Base path, file name, and start row are constants of the use case implementation; no new `application.yml` keys.
- Mapping is positional: document in a comment the cursor column order and that it must match the template columns. Never create or edit the `.xlsx` binary.

## Summary

Report module and report names, procedure inputs, cron and output configuration, files created or updated, empty-dataset policy, pending ambiguities, and verification not run. Do not run tests, builds, compilations, services, schedulers, or Git actions.
