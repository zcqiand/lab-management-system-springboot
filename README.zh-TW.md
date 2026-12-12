# 建築工程實驗室管理系統 · Spring Boot 後端

[English](README.md) | [简体中文](README.zh-CN.md) | 繁體中文 | [日本語](README.ja.md)

建築工程實驗室管理系統的 Java 後端 —— codegen Controller + 手寫 Service，對接 lab_prod PostgreSQL。

本倉為《Spring Boot 從入門到專案實踐》（亞馬遜電子書）案例一「建築工程實驗室管理系統」（第 37-46 章）的可執行配套工程，是書稿程式碼塊的 **source of truth**。

## 快速開始

```bash
mvn verify                    # 全量测试（含 Spotless / SpotBugs）
bash scripts/gen-shared.sh    # 改了 shared API 契约后同步 codegen 产物
bash scripts/scaffold-entities.sh  # 改了 shared DB schema（已 db:migrate）后同步 entity 镜像
mvn spring-boot:run           # 本地起服务
```

## 功能特性

- Controller 與 DTO 由 shared 倉 TypeSpec codegen 全覆蓋（openapi-generator）
- 手寫 Service 與 Repository；DB-First（ADR-0025/0033）：schema 真源 = shared `src/db/schema.ts`，entity 映象 = `bash scripts/scaffold-entities.sh`
- OAuth2 resource server（JWT）；HS256 真簽名（ADR-0008）

## 技術棧

| 技術 | 版本 |
| :--- | :--- |
| Java | 21 |
| Spring Boot | 3.4.1 |
| PostgreSQL driver | 隨 spring-boot-starter-parent |
| JUnit 5 | 隨 starter-test |
| Maven | 3.9+ |

> 依賴版本與 `version-lock.json` 的 `version_lock` 一致，不引入 lock 外的庫。

## 配套書籍及章節對映

> 同一案例倉後續接入其他書籍時，在此節下新增書籍小節。

### 書一《Spring Boot 從入門到專案實踐》（亞馬遜電子書）

- 書稿基線：tag `v0.1.47-20260926`（凍結，正文程式碼清單以此為準）
- 書稿定位：案例一「建築工程實驗室管理系統」，覆蓋第 37-46 章

| 章 | 主題 | 對應原始檔 |
| :--- | :--- | :--- |
| 37 | 專案立項與需求分析：從檢測業務到功能清單 | `src/main/java/io/xr/lab/platform/entity/ContractEntity.java`、`src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java` |
| 38 | 架構設計：分層架構與資料模型骨架 | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java`、`src/main/java/io/xr/lab/platform/repository/SampleRepository.java`、`src/main/resources/application.yml` |
| 39 | 檢測字典管理：專項、檢測專案與引數的實體設計 | `src/main/java/io/xr/lab/platform/entity/InspectionSpecialtyEntity.java`、`src/main/java/io/xr/lab/platform/entity/InspectionObjectEntity.java`、`src/main/java/io/xr/lab/platform/entity/InspectionParameterEntity.java` |
| 40 | 接樣登記與流程狀態機：提交、退回與流轉歷史 | `src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java`、`src/main/java/io/xr/lab/platform/entity/enums/FlowStatusConverter.java`、`src/main/java/io/xr/lab/platform/service/SampleReceiptService.java` |
| 41 | 檢測記錄管理：資料錄入、更新與結果改判 | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java`、`src/main/java/io/xr/lab/platform/repository/TestRecordRepository.java`、`src/main/java/io/xr/lab/platform/service/TestRecordService.java` |
| 42 | 報告稽核流程：稽核提交與流程服務設計 | `src/main/java/io/xr/lab/platform/service/ReportFlowService.java` |
| 43 | 統計彙總介面：報告彙總與狀態聚合查詢 | `src/main/java/io/xr/lab/platform/service/SummaryService.java` |
| 44 | 檢測標準目錄：標準、引數介面與連線表設計 | `src/main/java/io/xr/lab/platform/entity/InspectionStandardEntity.java`、`src/main/java/io/xr/lab/platform/entity/ParamInterfaceEntity.java`、`src/main/java/io/xr/lab/platform/entity/InspectionObjectParameterEntity.java` |
| 45 | Docker 部署實戰：映象構建與 VPS 交付指令碼 | `Dockerfile`、`deploy/setup-vps.sh`、`deploy/nginx-vps.conf.example` |
| 46 | 專案總結：從需求到交付的全鏈路覆盤 | — |

### 書二《PostgreSQL DBA 實戰：從開發到資料庫專家的轉型指南》（第二部分）

- 書稿定位：xr-know-007，第 33、34、35、36 章正文程式碼塊掛本倉 `source=` 錨點
- 配套版本：`v0.1.47-20260926`（registry 凍結 tag，程式碼以此為準）

| 章 | 章題 | 對應原始檔 |
| :--- | :--- | :--- |
| 33 | 實戰一啟動：檢測業務系統資料庫架構設計 | `src/main/java/io/xr/lab/platform/entity/ContractEntity.java` + `src/main/java/io/xr/lab/platform/repository/ContractRepository.java` + `src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java` + `src/main/java/io/xr/lab/platform/controller/TestRecordController.java` + `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/repository/SampleRepository.java` + `src/main/java/io/xr/lab/platform/entity/InspectionSpecialtyEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionObjectEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionObjectParameterEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionParameterEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionStandardEntity.java` |
| 34 | 實戰一：檢測資料的 JSONB 擴充套件欄位與分割槽設計 | `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/service/SampleService.java` + `src/main/java/io/xr/lab/platform/entity/ParamInterfaceEntity.java` |
| 35 | 狀態流轉與事務一致性：報告流轉狀態機設計 | `src/main/java/io/xr/lab/platform/entity/enums/FlowStatusConverter.java` + `src/main/java/io/xr/lab/platform/service/SampleReceiptService.java` + `src/main/java/io/xr/lab/platform/service/TestRecordService.java` + `src/main/java/io/xr/lab/platform/service/ReportFlowService.java` |
| 36 | 實戰一收官：檢測業務系統交付部署與驗收 | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java` + `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/repository/SampleRepository.java` + `src/main/java/io/xr/lab/platform/repository/TestRecordRepository.java` + `src/main/java/io/xr/lab/platform/service/SummaryService.java` |
## 快速連結

- [CLAUDE.md](CLAUDE.md) — 開發約定與編碼規範
- [系統架構.md](docs/ARCHITECTURE.md) — 結構 / 邊界 / 資料流 / 決策
- [功能規格.md](docs/functions/function-tree.md) — 功能名稱、描述與驗收標準
- [未來開發計劃](PLAN.md) — 待辦與迭代方向
- [更新日誌](CHANGELOG.md) — 版本變更記錄
