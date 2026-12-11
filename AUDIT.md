# App — Static audit

Date: 2026-12-11

## Scope and evidence

Default-branch recursive file inventory (10 blobs before this audit commit) and selected evidence: [app/build.gradle.kts](app/build.gradle.kts). Prior README and roadmap context used where available. This is a preliminary static audit, not a comprehensive line-by-line review.

## Verified findings

SDK 36 and Java 17 configured; no Gradle wrapper or dedicated tests in tree.

## Prioritised recommendations

- [ ] P1 add reproducible wrapper and test subnet/support workflows; validate SDK and dependency resolution.
- [ ] P2 reconcile README feature claims with source and observed behavior.
- [ ] P2 record build/test results and dependency advisory review where applicable.

## Unverified items

Runtime behavior, full source coverage, dependency vulnerability status, deployment health and all test results remain unverified. No build or test was executed during this audit. No confirmed build failure is asserted. Placeholder and incomplete-feature findings are limited to evidence above.

## Completion criteria

Record reviewed files and actual validation outputs, resolve confirmed defects, update documentation and reassess release readiness. Use isolated authorised environments and synthetic data for educational security work.
