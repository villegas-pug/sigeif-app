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
    source_sha256: "fc711f6541ea5d6d8abab8712180e0cb4f14f25b4b0c1f09cafbdf39b11818a7"
    files: []
    transformations: [add-provenance]
    losses: []
    generated_sha256: "3c79fd091d9304433cbe75a2a48796e0821ccfb2868379775894eebaa150bf80"
    synced_at: "2026-10-05T15:35:29Z"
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

## Summary

Report module and report names, procedure inputs, cron and output configuration, files created or updated, empty-dataset policy, pending ambiguities, and verification not run. Do not run tests, builds, compilations, services, schedulers, or Git actions.
