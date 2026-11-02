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
    source_sha256: "b9ad0fda4ce642ecdb2d562655a30e0c064eb5fa1ac664fd839a9ec07bb8b3ab"
    files: []
    transformations: [add-provenance]
    losses: []
    generated_sha256: "cc848d2ef79f38d12994ea78aebb54cf152178f9c6d4ceba27ab518d3bbe3870"
    synced_at: "2026-10-05T15:35:29Z"
---

# Maintain Excel Report

Require microservice, module, and concrete change request. Verify that the module already contains the reporting flow, then inspect its controller, reporting service, module service, repository, and spreadsheet generation before editing. If it does not exist, stop and use creation.

## Rules

- Make minimal changes only: dataset columns, endpoint, filename, report method, procedure parameters, mapping, empty-dataset behavior, or similarly scoped reporting behavior.
- Preserve `BaseOracleRepository`, `List<Map<String, Object>>`, `BaseRestController`, and the existing reporting base pattern unless the approved scope explicitly changes one.
- Keep `NotFoundException()` for empty datasets unless the request explicitly changes the policy.
- Ask before changes outside the reporting area or any broad architecture rewrite.

## Summary

Report files edited, behavior fixed or added, procedure mapping changes, endpoint and filename changes, empty-dataset policy, risks, and verification not run. Do not run tests, builds, compilations, services, or Git actions.
