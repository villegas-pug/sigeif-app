---
name: maintain-procedure-module
description: Use ONLY when fixing or making a small change to an existing SIGEIF module that persists exclusively through Oracle stored procedures.
metadata:
  harness-sync:
    version: 1
    origin:
      harness: opencode
      name: maintain-procedure-module
      path: ".opencode/skills/maintain-procedure-module/SKILL.md"
    source_sha256: "2a08cc083d17f2b728597407c25817ceec610a25004be483021261ac21a79896"
    files: []
    transformations: [add-provenance]
    losses: []
    generated_sha256: "01f2e2e69624eb8ccde20823af01a67ce0372aaab0055cba5f8b07f8d3b1c3b6"
    synced_at: "2026-10-05T15:35:29Z"
---

# Maintain Procedure Module

Do not regenerate the module. Require microservice, model or module, and a concrete change request. Verify the module exists and inspect controller, service, repository implementation, and relevant stored-procedure mapping before editing.

## Rules

- Preserve `BaseOracleRepository` persistence and do not add JPA repositories, shared-data entities, or entity mappers as a replacement.
- Preserve `List<Map<String, Object>>` for flexible query outputs unless the approved request explicitly changes the contract.
- Infer selectors, cursor names, and operation values from the existing implementation or complete procedure body; never assume their names.
- Preserve multipart upload, separate download, and response safety for BLOB fields.
- Ask before modifying shared-data, unrelated modules, the stored procedure, or broad architecture.

## Summary

Report files edited, functional behavior, procedure mapping changes, compatibility risks, unresolved questions, and verification not run. Do not run tests, builds, compilations, services, or Git actions.
