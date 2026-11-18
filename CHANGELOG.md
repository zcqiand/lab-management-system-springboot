# CHANGELOG — lab-management-system-springboot

格式参照 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.1.0/)。


## [Unreleased]

- refactor(tech-req): 技术要求全链摘除租户面（2026-11-18 账 11 收链追补，照 nextjs 624c26d
  「平台级编目，无租户列=认证但全局 R6-3」同形——2026-11-09 人裁 tech_req 归全局共享，
  DB 无 tenant_id 列，go live POST 500 42703 实证）。Key 8 列摘 tenantId（3 键便利构造子
  默认变体 ''）；Entity 摘 tenant_id 列；Repository.filter 四参；Service 五方法摘 tenant；
  Mapper toDto/fromCreate 摘 tenantId；Controller 摘 ConfigUserDirectory（JWT 认证面在
  TechnicalRequirementsApi 侧保留）。DTO 契约面 tenantId required vs DB 无列矛盾挂账人裁
  （禁消费仓单方面改 shared）。测试：TechnicalRequirementServiceTest 11/11 绿；
  RepositoryPgTest 1 error 为预存红（contracts.created_at timestamptz vs entity varchar
  列型漂移，stash 对照 HEAD 同错实证，与本批无关）。
- chore(rename): 系统显示名统一（suite 全家族批）——「实验室管理系统」→「建筑工程实验室管理系统」；「身份平台」名称位（标题/品牌/包描述/UI 标签）→「SaaS 多租户多应用身份平台」，行文短称保留。同批兄弟仓同节奏提交。

## [0.1.41] — 2026-09-04

- test(repository): 新增 `RepositoryPgTest`（lab_test 真 PG 切片，硬依赖连不上即败）
  —— 17 个 JPQL @Query 此前零 SQL 验证（service 测试全 Mockito），JPQL 翻译错
  只会在 prod 首请求爆（lab-aspnetcore v0.2.25/26 同构事故）。
  覆盖：filter/summary 双分支判空（IS NULL 踩坑回归锁）、LOWER LIKE 大小写不敏、
  enum converter wire 值、jsonb 读写 round-trip、真 FK/NOT NULL 约束
  （fixture 首跑抓出 contracts 4 个 NOT NULL + receipts 2 个 FK）。
- ci.yml：L4 `-DexcludedGroups=pg`（CI runner 够不到内网 PG；
  suite gate L4 全量跑真库，分层同 lab-aspnetcore v0.2.27）。

## [0.1.26] — 2026-08-28

- fix(sso): SaasMeClient.listMyMenus 解析 saas /api/v1/me/menus 新形状 `Map<appCode, List<EffectiveMenuNode>>`
  （v0.2.12 saas-springboot MeService.getMyMenus 真实现后）。原 `?appCode=` query + `SaasMenuNode[]`
  扁平响应已弃，saas 一次性返用户在所有 app 下的有效菜单树，lab 按 `LAB_APP_CODE` 取子树。
- test: 新增 `SaasMeClientListMyMenusTest` 3 个用例 — 解析 Map 取 appCode、appCode 空数组、appCode 缺失返 null。
- 对称 saas-springboot v0.2.12：MeService 真实现 + gen-shared 脚本兼容 saas.identity.shared.api 残留清理。

## [0.1.22] — 2026-08-27

- 初始化台账：Java 21 + Spring Boot 3.4 后端。历史变更见 git log 与 `.state/session.json`。
