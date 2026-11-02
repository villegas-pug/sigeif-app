---
name: maintain-layered-module
description: Use ONLY when fixing or making a small change to an existing SIGEIF layered JPA module in sigesu, punche, or educalle.
metadata:
  harness-sync:
    version: 1
    origin:
      harness: opencode
      name: maintain-layered-module
      path: ".opencode/skills/maintain-layered-module/SKILL.md"
    source_sha256: "5f10fa2473d7d89596d3f1d000c0ff29bea819a9b63bc537a69a3b328a1f9c1e"
    files: []
    transformations: [add-provenance]
    losses: []
    generated_sha256: "60d47ac38bc7bf63b098eb307b5d0c71edc98ecb5202626ed0fb3b70f9b8df3c"
    synced_at: "2026-10-05T15:35:29Z"
---

# Maintain Layered Module

Do not regenerate a module. This skill is only for existing JPA-backed layered modules, not `cedif`, procedure-only modules, reporting flows, or scheduling.

## Gate

Require microservice, model or module, and a concrete change request. Confirm the module exists and inspect its controller, DTOs, mappers, repositories, and services before proposing edits.

Ask before modifying shared-data, unrelated modules, broad architecture, or a physical-delete policy.

## Rules

- Make the smallest targeted change and preserve local package, endpoint, mapper, relationship, multipart, and logical-delete conventions.
- For an explicit controller-convention request, place missing null or empty validation in the service layer, then follow the target module's proven `ApiResponse` and `ResponseEntity` convention. Do not change unrelated endpoints.
- Preserve recursion controls and keep binary data out of JSON list and response DTOs unless explicitly requested.
- Never introduce stored-procedure persistence or JPA changes that conflict with the current architecture.

## Summary

Report files edited, functional behavior, API compatibility, controller-convention changes when requested, risks, unresolved questions, and verification not run. Do not run tests, builds, compilations, services, or Git actions.
