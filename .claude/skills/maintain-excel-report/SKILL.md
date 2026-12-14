---
name: maintain-excel-report
description: Use ONLY when fixing or making a small change to an existing SIGEIF HTTP Excel report backed by Oracle stored procedures.
metadata:
  harness-sync:
    version: 1
    origin:
      harness: opencode
      name: maintain-excel-report
      path: ".opencode/skills/maintain-excel-report/SKILL.md"
    source_sha256: "43aae98a8379579ab9f3aaba9b0ed13ece885c71d31676000aa619b49c4e6331"
    files: []
    transformations: [add-provenance]
    losses: []
    generated_sha256: "c99fff446e071a0853c986f03da7dcc522c89758a5dd033afdcd26951a984161"
    synced_at: "2026-12-13T06:56:21Z"
---

# Maintain Excel Report

Require microservice, module, and concrete change request. Verify that the module already contains the reporting flow, then inspect its controller, reporting service, module service, repository, and spreadsheet generation before editing. If it does not exist, stop and use creation.

## Rules

- Make minimal changes only: dataset columns, endpoint, filename, report method, procedure parameters, mapping, empty-dataset behavior, or similarly scoped reporting behavior.
- Preserve `BaseOracleRepository`, `List<Map<String, Object>>`, `BaseRestController`, and the existing reporting base pattern unless the approved scope explicitly changes one.
- Keep `NotFoundException()` for empty datasets unless the request explicitly changes the policy.
- Ask before changes outside the reporting area or any broad architecture rewrite.
- If the report uses `excelTemplateReportingService.generateFromTemplate(...)`, treat it as a template report: keep the constants (base path under `resources`, file name, start row 1-based), the positional column mapping, and the documented column order. A change in dataset columns or order requires updating that documentation and warning that the template must match. Never edit the `.xlsx` binary or `shared-data`.

## Summary

Report files edited, behavior fixed or added, procedure mapping changes, endpoint and filename changes, empty-dataset policy, risks, and verification not run. Do not run tests, builds, compilations, services, or Git actions.
