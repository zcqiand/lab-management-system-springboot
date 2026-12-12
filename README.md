# Construction Engineering Laboratory Management System · Spring Boot Backend

English | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-TW.md) | [日本語](README.ja.md)

The Java backend of the construction engineering laboratory management system — codegen Controllers + handwritten Services, connecting to the lab_prod PostgreSQL database.

This repo is the runnable companion project for Case 1 "Construction Engineering Laboratory Management System" (Chapters 37-46) of *Spring Boot: From Basics to Real-World Projects* (Amazon eBook), and is the **source of truth** for the book's code blocks.

## Quick Start

```bash
mvn verify                    # Full test suite (includes Spotless / SpotBugs)
bash scripts/gen-shared.sh    # Sync codegen artifacts after changing the shared API contract
bash scripts/scaffold-entities.sh  # Sync entity mirrors after changing the shared DB schema (already db:migrate)
mvn spring-boot:run           # Start the service locally
```

## Features

- Controllers and DTOs are fully covered by TypeSpec codegen from the shared repo (openapi-generator)
- Handwritten Services and Repositories; DB-First (ADR-0025/0033): schema source of truth = shared `src/db/schema.ts`, entity mirrors = `bash scripts/scaffold-entities.sh`
- OAuth2 resource server (JWT); real HS256 signing (ADR-0008)

## Tech Stack

| Technology | Version |
| :--- | :--- |
| Java | 21 |
| Spring Boot | 3.4.1 |
| PostgreSQL driver | Follows spring-boot-starter-parent |
| JUnit 5 | Follows starter-test |
| Maven | 3.9+ |

> Dependency versions match the `version_lock` in `version-lock.json`; do not introduce libraries outside the lock.

## Companion Books and Chapter Mapping

> When this case repo is later connected to other books, add a new book subsection under this section.

### Book 1: *Spring Boot: From Basics to Real-World Projects* (Amazon eBook)

- Book baseline: tag `v0.1.47-20260926` (frozen; code listings in the book are based on this)
- Book scope: Case 1 "Construction Engineering Laboratory Management System", covering Chapters 37-46

| Chapter | Topic | Corresponding Source Files |
| :--- | :--- | :--- |
| 37 | Project kickoff and requirements analysis: from inspection business to function list | `src/main/java/io/xr/lab/platform/entity/ContractEntity.java`, `src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java` |
| 38 | Architecture design: layered architecture and data model skeleton | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java`, `src/main/java/io/xr/lab/platform/repository/SampleRepository.java`, `src/main/resources/application.yml` |
| 39 | Inspection dictionary management: entity design for specialties, inspection items, and parameters | `src/main/java/io/xr/lab/platform/entity/InspectionSpecialtyEntity.java`, `src/main/java/io/xr/lab/platform/entity/InspectionObjectEntity.java`, `src/main/java/io/xr/lab/platform/entity/InspectionParameterEntity.java` |
| 40 | Sample receipt registration and process state machine: submission, rejection, and flow history | `src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java`, `src/main/java/io/xr/lab/platform/entity/enums/FlowStatusConverter.java`, `src/main/java/io/xr/lab/platform/service/SampleReceiptService.java` |
| 41 | Test record management: data entry, updates, and result reversal | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java`, `src/main/java/io/xr/lab/platform/repository/TestRecordRepository.java`, `src/main/java/io/xr/lab/platform/service/TestRecordService.java` |
| 42 | Report review process: review submission and process service design | `src/main/java/io/xr/lab/platform/service/ReportFlowService.java` |
| 43 | Statistics summary API: report summaries and status aggregation queries | `src/main/java/io/xr/lab/platform/service/SummaryService.java` |
| 44 | Inspection standards catalog: standards and parameters UI, and link table design | `src/main/java/io/xr/lab/platform/entity/InspectionStandardEntity.java`, `src/main/java/io/xr/lab/platform/entity/ParamInterfaceEntity.java`, `src/main/java/io/xr/lab/platform/entity/InspectionObjectParameterEntity.java` |
| 45 | Docker deployment in practice: image build and VPS delivery scripts | `Dockerfile`, `deploy/setup-vps.sh`, `deploy/nginx-vps.conf.example` |
| 46 | Project summary: a full-chain retrospective from requirements to delivery | — |

### Book 2: *PostgreSQL DBA in Practice: A Transition Guide from Developer to Database Expert* (Part Two)

- Book scope: xr-know-007; the Chapter 33, 34, 35, and 36 code blocks anchor to this repo via `source=`
- Companion version: `v0.1.47-20260926` (registry frozen tag; code is based on this)

| Chapter | Chapter Title | Corresponding Source Files |
| :--- | :--- | :--- |
| 33 | Practical case 1 kickoff: database architecture design for the inspection business system | `src/main/java/io/xr/lab/platform/entity/ContractEntity.java` + `src/main/java/io/xr/lab/platform/repository/ContractRepository.java` + `src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java` + `src/main/java/io/xr/lab/platform/controller/TestRecordController.java` + `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/repository/SampleRepository.java` + `src/main/java/io/xr/lab/platform/entity/InspectionSpecialtyEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionObjectEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionObjectParameterEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionParameterEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionStandardEntity.java` |
| 34 | Practical case 1: JSONB extension fields and partitioning design for inspection data | `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/service/SampleService.java` + `src/main/java/io/xr/lab/platform/entity/ParamInterfaceEntity.java` |
| 35 | State transitions and transactional consistency: report flow state machine design | `src/main/java/io/xr/lab/platform/entity/enums/FlowStatusConverter.java` + `src/main/java/io/xr/lab/platform/service/SampleReceiptService.java` + `src/main/java/io/xr/lab/platform/service/TestRecordService.java` + `src/main/java/io/xr/lab/platform/service/ReportFlowService.java` |
| 36 | Practical case 1 wrap-up: delivery deployment and acceptance of the inspection business system | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java` + `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/repository/SampleRepository.java` + `src/main/java/io/xr/lab/platform/repository/TestRecordRepository.java` + `src/main/java/io/xr/lab/platform/service/SummaryService.java` |
## Quick Links

- [CLAUDE.md](CLAUDE.md) — development conventions and coding standards
- [Architecture](docs/ARCHITECTURE.md) — structure / boundaries / data flow / decisions
- [Function spec](docs/functions/function-tree.md) — function names, descriptions, and acceptance criteria
- [Future development plan](PLAN.md) — backlog and iteration direction
- [Changelog](CHANGELOG.md) — version history
