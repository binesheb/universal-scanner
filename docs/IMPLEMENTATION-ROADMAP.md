# universal-scanner — Implementation Roadmap

**Canonical roadmap** · 2026-12-14 · **NOT ASSESSED**

Repository: `binesheb/universal-scanner`. Record actual product scope, users, platforms, data sensitivity, integrations, constraints and lifecycle from code and project documentation; unknowns remain NOT ASSESSED.

## Industry baseline

Apply relevant controls proportionately:
- [NIST SSDF SP 800-218 v1.1](https://csrc.nist.gov/pubs/sp/800/218/final) — secure SDLC.
- [OWASP ASVS 5.0.0](https://asvs.owasp.org/), [OWASP Top 10](https://owasp.org/www-project-top-ten/) and [Cheat Sheets](https://cheatsheetseries.owasp.org/) — web/API controls and risk-based verification level.
- [CWE](https://cwe.mitre.org/) — weakness taxonomy.
- [SLSA v1.2](https://slsa.dev/spec/v1.2/) and [OpenSSF Scorecard](https://scorecard.dev/) — supply-chain practices.
- Applicable [CIS Benchmarks](https://www.cisecurity.org/cis-benchmarks) and platform/vendor hardening.
- Tailor to mobile, embedded, scanner/device, network, data or docs scope; no certification claim.

## Requirements and design

- [ ] Identify authoritative PRD; record if absent and whether needed.
- [ ] Trace requirements to implementation, tests and acceptance evidence.
- [ ] Reconcile outdated or conflicting docs and designate one authoritative source per topic.
- [ ] Document architecture, data flows, trust boundaries, threat model, interfaces and ADRs.
- [ ] Link related security, release, installation and operations documents.

## Delivery plan

| Phase | Deliverable / exit criteria | Status |
|---|---|---|
| P0 Discovery | Inventory PRD, source, tests, dependencies, CI, deployment and docs | NOT ASSESSED |
| P1 Design | Architecture, threat model, data flows, ADRs, acceptance criteria | NOT ASSESSED |
| P2 Foundation | Reproducible build, configuration/secrets, CI and test harness | NOT ASSESSED |
| P3 Implementation | Requirements delivered with acceptance tests | NOT ASSESSED |
| P4 Assurance | Security, SCA, static, integration, resilience and recovery tests | NOT ASSESSED |
| P5 Release | Version, notes, SBOM, provenance/signing where feasible, deploy/rollback | NOT ASSESSED |
| P6 Operations | Monitoring, backups/restore, support and vulnerability response | NOT ASSESSED |

## Security and privacy

- [ ] Threat model assets, entry points, trust boundaries and abuse cases.
- [ ] Verify identity/authentication, authorization, least privilege and device/site isolation.
- [ ] Validate inputs, file formats, injection defenses, rate limits and abuse controls.
- [ ] Scan secrets; protect credentials in source, logs, images, CI and artifacts.
- [ ] Review transport/storage encryption, key lifecycle, data minimization, retention, deletion and audit.
- [ ] Review dependencies, licenses, provenance, patching, CI permissions, branch protection and pinned workflows.
- [ ] Review container/host/network exposure, service accounts, filesystem permissions and backups.
- [ ] For mobile/device/firmware: device identity, TLS, update signing, anti-rollback and local data protection.
- [ ] Findings require ID, severity, confidence, exact path/line, evidence, impact, standard mapping, remediation, verification and residual risk.

## Quality and release gates

- [ ] Unit, integration, end-to-end and negative/authorization tests.
- [ ] Static analysis, lint/type checks, SCA, license and secret scanning.
- [ ] IaC/container/device/configuration scanning where applicable.
- [ ] SBOM, artifact integrity/provenance and signing where supported.
- [ ] Compatibility, performance, accessibility and resilience tests as relevant.
- [ ] Migration, backup/restore, rollback and DR rehearsal for stateful deployments.
- [ ] CI evidence and no unresolved release-blocking findings before production.

## Operations and documentation

Document installation, prerequisites, ports/network flows, secrets, persistent data, migrations, health checks, monitoring, backups/restore, updates, rollback, support and EOL. Maintain authoritative PRD, architecture/ADR, SECURITY, testing, deployment, operations and troubleshooting docs as applicable. Cross-link, avoid conflicting copies and never store credentials here.

## Task register

Statuses: **NOT ASSESSED, OPEN, PLANNED, IN PROGRESS, BLOCKED, FIXED—UNVERIFIED, VERIFIED, ACCEPTED RISK**. VERIFIED requires implemented fix plus test/evidence, reviewer and date. Accepted risk requires rationale, approver and review date.

| ID | Task | Priority | Status | Evidence |
|---|---|---|---|---|
| ENG-001 | Repository and requirements baseline | High | NOT ASSESSED | Inventory and traceability |
| SEC-001 | Threat model and security assessment | High | NOT ASSESSED | Threat model and mapped tests |
| QA-001 | Automated quality/security gates | High | NOT ASSESSED | Passing CI reports |
| OPS-001 | Deployment, rollback and recovery validation | High | NOT ASSESSED | Rehearsal or justified N/A |
| US-UPD-001 | Adopt PDS-11 Android in-app updater: establish an owner-approved signed, versioned GitHub Release channel; then add update check, progress, verification and Android installer consent in separately approved blocks. Preserve current v1.0.2 history and data. | High | PLANNED | UPDATE.md and README confirm unsigned build artifacts only; require increasing versionCode, package/signature and trusted SHA-256/provenance checks, interrupted/invalid APK rejection and successful data-preserving upgrade on a test device before distribution. |

Record every finding with severity, confidence, path/line, evidence, impact, standard mapping, remediation, verification, dependencies, known owner and residual risk.

## Change control

Documentation-only improvements may proceed. Production, credentials, personal data, network exposure, firmware, destructive migrations and persistent storage changes require explicit approval, backup, change plan and rollback. Never claim fixes without implementation and verification. Review every audit cycle and preserve history.

## Review log

| Date | Result |
|---|---|
| 2026-12-14 | Standard roadmap baseline created; project-specific status NOT ASSESSED pending evidence-based review |

### 25 Dec 2026 — deployment lifecycle review: US-DEP-001

- Severity / confidence: Medium / High; control: NIST SSDF PO.3, PW.7, PS.2; owner unassigned.
- Evidence and impact: UPDATE.md omitted CI toolchain prerequisites and recommended git reset --hard for local source rollback. Installation/update or reproducibility may fail.
- Remediation and verification evidence: UPDATE.md cf29988 now uses JDK17/Gradle9.6.0 matching exact prior successful CI #60 49332737480, lint/build and detached rollback. Byte-verified docs; no app change.
- Status: VERIFIED (documentation only)
- Acceptance/dependencies: Prior exact CI successful; no physical install claimed. Preserve signed release gate.
- Reviewer: automated repository maintenance, 2026-12-25. Residual risk: no live device, production deployment or release qualification performed in this review.


### US-UPD-008 — disposable same-signer increasing-version metadata rehearsal (2026-12-31)

Existing US-UPD-001 / PDS-11 updater-first and approved US-UPD-002–007 signing qualification. Owner's 18:08–18:09 IST direction permits routine safe PRD implementation without repeat approval. Base `7040dee5fa5e2fb24d7926bdd54822b714973306`. Extend the existing disposable-key CI step to build two increasing versionCodes with the same ephemeral certificate and canonical package identity, verify both via the strict APK verifier, reject stale version and wrong expected signer, then restore the temporary CI checkout's version file. Neither signed APK is uploaded or published; no owner keys, installed device, production release, signing-policy change, or data-preservation claim. This is the package/version/signer metadata portion of the next rehearsal; actual same-signer installation, seeded data retention, wrong-key/downgrade/cancellation and signed update manifest remain outstanding. Verify exact workflow outcome.

Verification: exact commit `d05755b057e306d127027f4389cfaf1e5844c50a`, [Build Android APK 52969612412](https://github.com/binesheb/universal-scanner/actions/runs/52969612412) passed lint, build and actual disposable signed APK verification. VersionCodes 2 → 3 signed by the same SHA-256 certificate `f3ebd7437dfdc769ec875fb2fe360610fa6bb7ca9a499f86d62249cb4e1728fb`; both package/signature/version checks passed, stale version and wrong expected signer were rejected. Only unsigned baseline artifact was uploaded by existing workflow. US-UPD-008 VERIFIED metadata rehearsal, not physical installation. No production signers, signed release, distribution, or data preservation proof. Next gate: isolated Android device/emulator same-signer install/upgrade and seeded data retention, with wrong signer/lower version and cancellation rejection; then signed manifest/channel qualification.

### US-UPD-008A — gate unsigned artifact on disposable signing qualification (2027-01-02)

Existing US-UPD-001/008 and QA-001; routine compatible release reliability under the owner's 31 Dec 18:08–18:09 IST direction. Base `75b600ae6290432113ece306e0758a8856347d5f`. Prior workflow uploaded the unsigned APK before disposable signer/version checks (run 52970584393). Stage only the canonical unsigned APK and checksum outside the Gradle output directory, so the subsequent disposable signed builds cannot overwrite the staged artifact. Reverify the staged checksum and upload only after all earlier signing/version gates succeed. Preserve artifact name, filenames, 14-day retention, strict verifier, release identity and workflow permissions. Exact CI must confirm staging, two same-signer increasing APKs, negative checks, final checksum and upload in that order. No signed APK distribution, runtime updater, production signer, physical installation or data retention claim.

Verification: source `8c7f062db9fd3b2796c4fd12f0d47a878e788525`, [Build Android APK 53314845055](https://github.com/binesheb/universal-scanner/actions/runs/53314845055) succeeded on 2027-01-02. Android lint and release assembly passed; staged unsigned APK checksum verified before and after disposable signing; strict package/signer/version checks passed for codes 2 and 3, with wrong signer and stale version denied. Only after these checks did the unsigned artifact upload complete (artifact 18472122767, 17,526,028 bytes, archive SHA-256 `edab1dce9ecb83b322893e562486d2a218b29494280dd10a538f1c81ae18772c`). US-UPD-008A VERIFIED CI artifact gating, not installation or distribution. Emulator/device acceptance, signed channel and permanent signer custody remain separate.
