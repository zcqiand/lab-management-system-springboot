# 建築エンジニアリング実験室管理システム · Spring Boot バックエンド

[English](README.md) | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-TW.md) | 日本語

建築エンジニアリング実験室管理システムの Java バックエンド —— codegen Controller + 手書き Service、lab_prod PostgreSQL に接続します。

本リポジトリは『Spring Boot 基礎から実プロジェクトまで』（Amazon 電子書籍）のケース 1「建築エンジニアリング実験室管理システム」（第 37〜46 章）の実行可能な配套プロジェクトであり、書籍コードブロックの **source of truth** です。

## クイックスタート

```bash
mvn verify                    # 全量テスト（Spotless / SpotBugs を含む）
bash scripts/gen-shared.sh    # shared API 契約を変更した後に codegen 成果物を同期
bash scripts/scaffold-entities.sh  # shared DB スキーマ（db:migrate 済み）を変更した後に entity ミラーを同期
mvn spring-boot:run           # サービスをローカル起動
```

## 機能特性

- Controller と DTO は shared リポジトリの TypeSpec codegen で完全カバー（openapi-generator）
- Service と Repository は手書き。DB-First（ADR-0025/0033）：スキーマの真の情報源 = shared の `src/db/schema.ts`、entity ミラー = `bash scripts/scaffold-entities.sh`
- OAuth2 resource server（JWT）。HS256 実署名（ADR-0008）

## 技術スタック

| 技術 | バージョン |
| :--- | :--- |
| Java | 21 |
| Spring Boot | 3.4.1 |
| PostgreSQL driver | spring-boot-starter-parent に依存 |
| JUnit 5 | starter-test に依存 |
| Maven | 3.9+ |

> 依存バージョンは `version-lock.json` の `version_lock` と一致しており、lock 外のライブラリは導入しません。

## 配套書籍および章マッピング

> 同一ケースリポジトリが今後他の書籍に接続される場合は、本セクションの下に書籍サブセクションを追加します。

### 書籍 1『Spring Boot 基礎から実プロジェクトまで』（Amazon 電子書籍）

- 書籍ベースライン：タグ `v0.1.47-20260926`（フリーズ済み。本文のコードリストはこれを基準とする）
- 書籍での位置づけ：ケース 1「建築エンジニアリング実験室管理システム」、第 37〜46 章をカバー

| 章 | テーマ | 対応ソースファイル |
| :--- | :--- | :--- |
| 37 | プロジェクト立ち上げと要件分析：検査業務から機能リストまで | `src/main/java/io/xr/lab/platform/entity/ContractEntity.java`、`src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java` |
| 38 | アーキテクチャ設計：レイヤードアーキテクチャとデータモデルの骨格 | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java`、`src/main/java/io/xr/lab/platform/repository/SampleRepository.java`、`src/main/resources/application.yml` |
| 39 | 検査辞書管理：専門・検査項目・パラメータのエンティティ設計 | `src/main/java/io/xr/lab/platform/entity/InspectionSpecialtyEntity.java`、`src/main/java/io/xr/lab/platform/entity/InspectionObjectEntity.java`、`src/main/java/io/xr/lab/platform/entity/InspectionParameterEntity.java` |
| 40 | 受領登録とプロセスステートマシン：提出・差戻し・フロー履歴 | `src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java`、`src/main/java/io/xr/lab/platform/entity/enums/FlowStatusConverter.java`、`src/main/java/io/xr/lab/platform/service/SampleReceiptService.java` |
| 41 | 検査記録管理：データ入力・更新・結果の判定変更 | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java`、`src/main/java/io/xr/lab/platform/repository/TestRecordRepository.java`、`src/main/java/io/xr/lab/platform/service/TestRecordService.java` |
| 42 | 報告書審査プロセス：審査提出とプロセスサービス設計 | `src/main/java/io/xr/lab/platform/service/ReportFlowService.java` |
| 43 | 統計集計 API：報告書集計とステータス集計クエリ | `src/main/java/io/xr/lab/platform/service/SummaryService.java` |
| 44 | 検査規格カタログ：規格・パラメータ画面とリンクテーブル設計 | `src/main/java/io/xr/lab/platform/entity/InspectionStandardEntity.java`、`src/main/java/io/xr/lab/platform/entity/ParamInterfaceEntity.java`、`src/main/java/io/xr/lab/platform/entity/InspectionObjectParameterEntity.java` |
| 45 | Docker デプロイ実践：イメージビルドと VPS 納品スクリプト | `Dockerfile`、`deploy/setup-vps.sh`、`deploy/nginx-vps.conf.example` |
| 46 | プロジェクト総括：要件から納品までの全チェーン振り返り | — |

### 書籍 2『PostgreSQL DBA 実戦：開発からデータベースエキスパートへの転身ガイド』（第二部）

- 書籍での位置づけ：xr-know-007、第 33・34・35・36 章本文コードブロックは本リポジトリの `source=` アンカーに紐付け
- 配套バージョン：`v0.1.47-20260926`（registry フリーズタグ。コードはこれを基準とする）

| 章 | 章題 | 対応ソースファイル |
| :--- | :--- | :--- |
| 33 | 実戦 1 立ち上げ：検査業務システムのデータベースアーキテクチャ設計 | `src/main/java/io/xr/lab/platform/entity/ContractEntity.java` + `src/main/java/io/xr/lab/platform/repository/ContractRepository.java` + `src/main/java/io/xr/lab/platform/entity/SampleReceiptEntity.java` + `src/main/java/io/xr/lab/platform/controller/TestRecordController.java` + `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/repository/SampleRepository.java` + `src/main/java/io/xr/lab/platform/entity/InspectionSpecialtyEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionObjectEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionObjectParameterEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionParameterEntity.java` + `src/main/java/io/xr/lab/platform/entity/InspectionStandardEntity.java` |
| 34 | 実戦 1：検査データの JSONB 拡張フィールドとパーティション設計 | `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/service/SampleService.java` + `src/main/java/io/xr/lab/platform/entity/ParamInterfaceEntity.java` |
| 35 | ステータス遷移とトランザクション整合性：報告書フローステートマシン設計 | `src/main/java/io/xr/lab/platform/entity/enums/FlowStatusConverter.java` + `src/main/java/io/xr/lab/platform/service/SampleReceiptService.java` + `src/main/java/io/xr/lab/platform/service/TestRecordService.java` + `src/main/java/io/xr/lab/platform/service/ReportFlowService.java` |
| 36 | 実戦 1 収官：検査業務システムの納品デプロイと受入 | `src/main/java/io/xr/lab/platform/controller/TestRecordController.java` + `src/main/java/io/xr/lab/platform/entity/SampleEntity.java` + `src/main/java/io/xr/lab/platform/repository/SampleRepository.java` + `src/main/java/io/xr/lab/platform/repository/TestRecordRepository.java` + `src/main/java/io/xr/lab/platform/service/SummaryService.java` |
## クイックリンク

- [CLAUDE.md](CLAUDE.md) —— 開発規約とコーディング規範
- [システムアーキテクチャ](docs/ARCHITECTURE.md) —— 構造 / 境界 / データフロー / 意思決定
- [機能仕様](docs/functions/function-tree.md) —— 機能名・説明・受入基準
- [今後の開発計画](PLAN.md) —— TODO とイテレーション方針
- [更新履歴](CHANGELOG.md) —— バージョン変更記録
