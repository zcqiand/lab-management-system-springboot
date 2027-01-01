# CHANGELOG — lab-management-system-springboot

格式参照 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.1.0/)。


## [Unreleased]

- **shared 5.147 分页 @doc 校准镜像（2027-01-01，shared 0888649）**：gen-shared regen
  生成物（op/model 描述注释面漂移，纯描述零线格式）；shared 侧通用 `Page<T>` 中性化 +
  切片域 8 op 语义落定见 shared CHANGELOG 正典条。

- fix(menus): **菜单五语映射补全——ja/tw/de/es 空菜单修复（2026-12-31，alice-ja 空菜单实付）**——saas 侧 2026-12-28 起 per-locale oauth client 六语齐全（`lab-management-tw/en/ja/de/es`），但本仓 B 案镜像只接了 en 腿：`appCodeForLocale` 只映射 en→`lab-management-en` 其余回 base，ja/tw/de/es 用户菜单全空（zh 幸存=base 键、en 幸存=en 腿，与「目前就中文和en可以」吻合）。修复三处（正典=lab-nextjs menu-snapshot.ts 逐字镜像，aspnetcore 45936b5 同形状）：①`appCodeForLocale` 吃全标签——zh-tw/zh-tw- 前缀→`-tw`，en/ja/de/es 精确或 `-` 前缀→对应孪生键，其余→base；②`cacheMenus` 双键扩六键（base+`PER_LOCALE_APP_CODES`，saas 缺键如实存空树）；③controller `menusAppCode` 删 `split("-")[0]` 截断——AL 头首段全标签透传（zh-TW 被截成 zh 则 tw 键永远选不中，第二处伤）。TDD：红证 gate L4 FAIL 2026-12-31T21:02（映射 fnTest 双红+controller 头透传红）；控制器测试自身 addHeader 追加语义 bug 修正后按「旧实现×修正测试」重取真红 21:04 出红。新测 4 例（MenuSnapshotCache ja/de/es 族+zh-TW 族、controller zh-TW/ja 头、AuthService 六键落存）。L0-L5 全绿。兄弟仓同步清单：nextjs（已改待 commit）/kotlin/laravel/django 镜像 + rails/fastapi/go 核实无菜单链。
- fix(mapper): **\*I18n 孪生出参行映射接线——`{}` 兜底透出修复（2026-12-29，refdata-i18n ①数据孪生 Task 7 满档收敛 CT live 实付）**——shared 契约 *I18n 孪生出参进 openapi-generator DTO 后，DTO 字段初始化 `new HashMap<>()` 且 mapper 未接线 ⇒ 无值行透出 `"buildingUnitI18n": {}` ⇒ CT 四方比对 body 分叉（M96.F02.I02，nextjs oracle 缺省省键 vs springboot `{}`）。修复=passthrough 语义对齐 nextjs：四实体 +36 `@JdbcTypeCode(SqlTypes.JSON) columnDefinition="jsonb"` String 字段（shared drizzle/0002 列 nullable 无默认）+ 新 helper `RefdataI18n.parseStringMap`（null/blank→null，禁空 map 兜底，ADR-0019 同族）+ 四 mapper toDto 接线。TDD：红证 RefdataI18nMapperTest 编译红（gate L4 FAIL 2026-12-29T20:21）→ 出红区 → 实现 → 6/6 绿 + 整门 L4 全绿。
- chore(gen-shared): **参考数据五语孪生契约扩面 regen（2026-12-29，refdata-i18n ①数据孪生 Task 7）**——shared 契约 66 处 `*I18n?: Record<string,string>` 孪生出参（十域：dictionary/catalog/report-name/param-interface/calculation-method/technical-requirement/contract/sample/sample-receipt/test-record），gen-shared regen DTO 生成区 5 文件 +1429（openapi-generator 含 I18n 孪生），drift self-check build 过，marker 刷至 shared 0776e35。兄弟仓同步清单：aspnetcore（同批同形状 NSwag）/kotlin/android/harmonyos/swift/flutter codegen 先行同批/react/vue/angular/react-native/nextjs 前端同批。
- feat(menus): 菜单 i18n B 案镜像波——快照双树 + appCodeForLocale + Accept-Language 选键（2026-12-29，承
  2026-12-28 收尾批 Task 3 挂账，正典=lab-nextjs menu-snapshot.ts/menus route）。MenuSnapshotCache 存
  Record<appCode, 树>（put(Map)/get(userId, appCode)）+ 静态 appCodeForLocale（en/en- 前缀大小写不敏感
  → lab-management-en，其余含 null/空串/乱值 → lab-management）；SaasMeClient 新增 listMyMenusMap 整
  Map 通道（listMyMenus 委派，行为不变）；AuthService.cacheMenus 一次拉整 Map 双键落存（saas 缺键如实
  存空树，不跨键 fallback——键缺失才是 miss 503）；AuthController menus 端点读 Accept-Language 首主子
  标签（逗号切首段→分号截→trim→按 - 截）→ appCodeForLocale，响应形状不变。TDD：红证 L3 编译红
  2026-12-29T00:28（找不到符号）→ phase 出红 → 实现。新测 7 例（MenuSnapshotCacheTest 5 + AuthService
  双树/缺键 503/双键落存 3 + controller 头解析 2，既有 menus 钉值随签名镜像更新）。L0-L5 全绿。
  同步清单：aspnetcore/rails/fastapi/laravel/django/kotlin/go 七后端镜像（本波 Task 2-8）+ lab 三前端
  Accept-Language 透传。
- chore(gen-shared): marker 刷至 shared 16d9ee3（2026-12-28 CT SSOT §3 staleness 收账）——本批 shared i18n 种子 B 案推进的机械连带，gen 复跑生成物零 diff，仅补 marker 同步账。
- chore(gen-shared): marker 刷至 shared ec07ab2（2026-12-22 CT SSOT §3 staleness 零 diff 收账批）——落后 1 commit（ec07ab2=门禁状态落账非契约），gen 复跑生成物零 diff（openapi-generator 全链复跑），仅补 marker 同步账。本仓门 2026-12-22 收工 --all run3 轮 rc=0（树字节不变）。

- chore(env): **LAB_CORS_ALLOWED_ORIGINS dev 白名单补 `http://localhost:5212`（lab-angular dev origin）**——截图审核批① CORS 家族同步波：lab-nextjs 3fb29d2 前置件先行，本笔按 L0.5 家族 synced key 同值契约回放六后端仓（example+local）；production 侧 `https://lab-angular.xiangru.uk` 早已在列，本笔仅 dev 面。兄弟仓同步清单：fastapi/go/kotlin/rails/springboot 同批（nextjs 已先行）。
- ci(contract-baseline): 新增 contract-baseline job——本仓 vs lab-nextjs 基准一致性比对前置（REQ-2026-046 双闸之二，2026-12-15 人裁）——形状照 lab-laravel 正典（64e6822）机械换参：七服基座（saas IdP :5101 / lab-nextjs :5201 oracle / lab-rules :5214 真服 / 本仓 :5205），CT 全量 CONTRACT_TARGETS=nextjs,springboot；deploy.needs 扩双闸 [test, contract-baseline]；本仓起服 DB 走手起三件套 DATABASE_URL(jdbc 形状)+DATABASE_USER+DATABASE_PASSWORD 起服步显式覆盖（缺一即 health 假活 DOWN 记忆指纹；job 级 URI 串留给 nextjs/rules/migrate 链）。

- fix(deploy): **JWT_SIGNING_KEY 双源 reconcile——强制跟随 nextjs lab.env 真值（2026-12-17 prod rules 401 事故扩散面收口）**——本仓是 lab-react prod 登录签发方（react .env.production VITE_API_BASE_URL=https://lab-springboot.xiangru.uk），签发密钥与家族真源（nextjs lab.env）是两个独立随机值，react 持本仓 token 浏览器直连 rules（REQ-2026-044 批②）验签必 401；rules v0.1.6 已修为跟随 nextjs lab.env 但跟漏了本仓真签发方。修法 = rules v0.1.6 同款 reconcile 块（每次 deploy 读 nextjs lab.env 改写 springboot.env JWT_SIGNING_KEY，缺失 fail-fast；改值后历史 token 失效，用户重登一次）。活体验证：修复后 springboot 新签 token 直连 rules 200。兄弟仓同步：lab-aspnetcore（vue 签发方）同形状同批；其余后端仓签发密钥与家族真源的潜在分叉为后续批次候选（现无浏览器直连消费面）。
- chore(gen-shared): M06/M04 drop 过滤接入（REQ-2026-044 批④ ADR-0062 SSOT 回归 shared，2026-12-14）——shared 6b5b6a4 全量 spec 复活 M06/M04 面，本仓 gen 源改经家族单一 filter（shared scripts/codegen/filter-openapi.py --drop-tags 8 tag）裁回批②摘面形状，gen 面零 diff 维持。gate L0-L5 全绿。兄弟仓同步：8 后端栈同形状同批，swift/android/harmonyos 不进过滤波。
- docs(tree): **树镜像 descope——M06 F01-F10 + M04 F06-F09 72 镜像行翻已废弃（REQ-2026-044 批② sibling 同步批，ADR-0061 人裁凭证，2026-12-14）**——确定性变换脚本产 candidate+patch 文摘（suite _work/descope-transform.py），模型只做转录式小步 Edit（每段提案→--approve→单次 Edit，禁整文件单发 Write），byte-equal 终验；本仓措辞：route 面摘除，前端直连 rules。
- feat(contract)!: **REQ-2026-044 批②（ADR-0061 人裁 2026-12-13）：M06/M04 接口面摘除——检测能力/基础数据全域收敛 rules 仓**——
  shared openapi 摘面随批，openapi-generator regen（shared dto 层 Inspection*/CalculationMethod*/
  ParamInterface*/TechnicalRequirement* 全消退）。本仓删除 M06/M04 全层：
  shared/api 8 件（InspectionDictionary/CalculationMethods/TechnicalRequirements/ReportNames/
  ParamInterfaces/ReportNameInterfaces/InspectionCatalog/Calc Api）+ controller 7 件（六域 +
  CalculationMethodPayloads）+ service 7 件 + mapper 6 件 + repository 19 件 +
  entity 手写 21 件 + enums 15 件（key/ converter 族）+ entity/Generated 33 件
  （Contracts/SampleReceipts/Samples/TestRecords 保留）+ service 测试 7 件。
  **B3 窄读保留**：InspectionReportNameEntity + InspectionReportNameRepository 不删
  （SummaryService 材料映射唯一残读面，RepositoryPgTest fixture seeder 同源）——
  镜像 aspnetcore ReportNameRow 窄读裁定。
  **跨域 helper 拆挂**：TenantContexts（currentTenantIdOrDefaultStatic / currentClaims
  verbatim 自 InspectionCatalogController 拆出），B3 五 controller 33 处引用同批重接线；
  EnumConvertersConfig QUERY_ENUMS 摘两枚 Inspection 枚举（随 DTO 消退）。
  门 L0-L5 exit 0。镜像废弃提案已 stage（72 行，待人工 --approve；本仓树含
  M06.F01.I07/F02.I09-10/F03.I08，与 aspnetcore 68 行差异=镜像子集差异）。
  **兄弟仓同步清单**：rails / fastapi / kotlin / laravel / go / django 六仓同批。
- chore(shared): 同步契约镜像——四码表 tenantId 摘键 + models 中文 @doc 补齐（shared 8546aa6..4d42191 随批）；
  随跳段带入 techreq decimal DTO 镜像（minValue/maxValue Integer→BigDecimal，entity 侧已先行），
  `TechnicalRequirementMapper` 拆 Integer 换算桥（toEntityDecimal/toDtoInt）改直传
- fix(auth+summary): **1.B⑯ 三缺陷批② refresh 租户保留链（2026-12-10，六仓回放第三仓，nextjs 6517279 / rails c2e263b / fastapi 03aad82 镜像）+ todayTestCount created_at 桶时区窗翻案**——
  修前 RT 不嵌 tenant_id（`LabJwtSigner.issueRefresh` 两参，claim 恒空）+ refresh 只读 RT claim：
  每次刷新静默重置回快照首租户（switch-tenant 已选租户被冲掉）。修复五面：
  ①`LabJwtSigner` `issueRefresh` 三参重载（tenantId 嵌 RT claim，两参旧签名委托 null 存量兼容）与
  ②`verify` 二参重载 `ignoreExpiration`（exp 检查包裹跳过）；
  ②`AuthService.session()` 发 RT 即嵌已选租户（login/callback/switch/refresh 全路径）+
  `refresh(RefreshTokenRequest, String authzHeader)` 二参重载 + `retainedTenant`（链 1 头链
  access claim ignoreExpiration 验签，陈旧/异签/伪造静默跳过 → 链 2 RT claim）+
  `refreshCurrent`（链 3 保留租户 ∈ 快照 membership 才生效，∉ 弃用落快照首租户；空快照 claim 仍生效）；
  ③controller `RequestContextHolder` 透传 Authorization 头（生成 AuthApi 签名不可加参，薄层 helper）；
  ④**SecurityConfig 新增 refreshLenientBearerResolver**——refresh 路由过滤器层不吃 Bearer 头
  （返回 null=匿名放行到 permitAll），由 service 自行 ignoreExpiration 验签；不设此件=过期头在
  BearerTokenAuthenticationFilter 层 401，头链不可达（nextjs 无过滤器资源服务器，springboot 特有件）；
  ⑤`SummaryService` todayTestCount 比较基准与渲染同钟：created_at 存 UTC ISO 配 UTC 今日、
  test_start_date 业务日历日配本机今日（+0800 机器 00:00-08:00 窗内 created_at 桶必漏计；
  窗内红例 `getDashboardStats_todayTestCount_createdAtUtcWindow` expected 1 but was 0 实锤；
  既有例 fixture 随修改 UTC 真串全窗口确定）。TDD：AuthServiceTest 三新例 + LabJwtSignerTest
  一合并例 + AuthControllerTest 一例编译红目击（gate --only L4 取证 phase lock 正门出红）→
  36/36 绿；SummaryServiceTest 窗内红 1F → 10/10 绿；门 L0-L5 exit 0。
  **本仓特记：Resolver 配置面（过滤器层 401→200 翻转）无仓库内测试证人**（RootRedirect
  切片形状的集成例连续四次生成损坏弃置，见 suite 会话档），由 contract-test live 刷新链
  承担——refresh with stale Bearer 头 200 即证。**兄弟仓同步清单**：aspnetcore/laravel/go
  三仓同缺陷回放（本批后续）；prod tag 部署随批尾。

- fix(deploy): **CORS 收尾批勘误——deploy 脚本三处实改 lab-angular origin（2026-12-07 追加）**
  ——前条 chore(cors)「deploy 脚本 bootstrap printf 初值/append_if_missing 缺省值已含本域」
  与实况不符：实查 master 脚本，bootstrap 初值/append 缺省值/origin 级 reconcile loop 清单
  均无 `https://lab-angular.xiangru.uk`（当时仅 .env.production 落值）。tag deploy 后 prod
  OPTIONS 实测 403 实锤——已知 origin（lab-react）对照回显正常，定性=白名单缺项非机制坏。
  本批实改三处：bootstrap printf 初值 + append_if_missing 缺省值 + reconcile loop 清单补本
  origin；CORS 生效随本仓 tag deploy（reconcile 对存量 env-file 补 origin + 容器重启）。
  **坑指纹：CHANGELOG 声称「脚本已含 origin」必须 grep 实查，勿凭叙述定性。**
  兄弟仓同步清单：lab-rails / lab-aspnetcore（同款勘误）、lab-kotlin（两处，无 loop）、
  lab-go / lab-laravel / lab-fastapi（CORS 同步债①②③，整仓 0 hit，另批）。
- fix(shared-drift): **检测参数 0013 摘列追补（2026-12-07，gate L0-L5 全绿 exit 0）**——
  RepositoryPgTest ddl-auto=validate 对 lab_test 真库红：
  `missing column [aliases] in table [inspection_parameters]`。三件套：
  ① gen-shared 重生成（marker → shared a13c54d；InspectionParameter/
  Create/UpdateInspectionParameterRequest 摘 rawName/canonicalName/methodText/
  aliases；CalcEvaluateRequest 同批带上 2026-11-25 人裁形状 judgmentStandardCode
  必填+testingStandardCode 可空——本仓无 calc evaluate controller，纯 DTO 面）；②
  InspectionParameterEntity 摘四列字段（真源=lab_test 现库扫描全实体列差分，
  唯一本仓漂移点）；③ InspectionDictionaryMapper 摘四字段映射 +
  aliases jsonb 序列化辅助退役；测试面 parameter() fixture 与 create/update
  两用例同批重写。兄弟仓同步清单：无（本仓单边欠账追补）。

- chore(cors): **.env.production LAB_CORS_ALLOWED_ORIGINS 补 lab-angular prod origin
  （2026-12-07，angular X15 槽位进 deploy 链前置件收尾，nextjs 30cdb3d 同款）**——
  家族 L0.5 synced key 值漂移收口：nextjs .env.production 已带
  `https://lab-angular.xiangru.uk`，本仓跟进同值；deploy 脚本 bootstrap printf
  初值/append_if_missing 缺省值已含本域，origin 级 reconcile 随下次本仓 tag
  deploy 对存量 env-file 生效。兄弟仓同步清单：lab-aspnetcore / lab-kotlin /
  lab-rails 同批同值（本条），lab-nextjs 30cdb3d 在册。

- feat(entity): **calculation_methods report_name_code 列退役同步（2026-11-24 人批，
  spec `xr-code-suite/docs/superpowers/specs/2026-11-24-calc-evaluate-lookup-design.md`
  裁定 5/10）**——gen-shared 刷新（marker → shared d3e9489；CalcEvaluateRequest
  新形状三键+contexts+sample、CalcTechReqRef 退役、CalcSampleContext 首入）+
  scaffold-entities 整库镜像重生成（calc-methods 实体删 reportNameCode；tech_req
  min/max Integer→BigDecimal 漂移修正）+ 手写面删行（CalculationMethodEntity
  字段/getter/setter + CalculationMethodMapper 三处映射删行）。
  **指纹**：scaffold-entities.mjs PG_TYPE_MAP 缺 `numeric` 键——min/max_value
  ADR-0055 re-baseline 起 numeric(12,4)，2026-09-13 后该脚本重跑必炸；本批补
  `numeric → BigDecimal`（对齐手写层）后整库镜像一次到位（tech_req PK 扩维
  V020 的 8 列 id-class 镜像同步补齐）。springboot 无 calc evaluate impl
  （calc 归 rules canonical，R2 定格）——DTO 生成物为契约面同步。
  **同步清单**：shared d3e9489 / rules 1e44679+2514eec / nextjs 2a7cadb / CT
  3ca26e9 / aspnetcore Task 6 / react+vue Task 7。

- chore(gen-shared): gen-shared marker 刷新——api_synced_sha 413cb67→8c95025（shared calc 契约段 REQ-2026-043），消费侧同步免批——CalcApi 接口 + 4 DTO 生成物首入仓（Implementation 属 R3+/R5；本仓无 impl 护栏故 marker 可刷）。兄弟仓刷新批 nextjs/react/vue 同批；aspnetcore 护栏拒刷挂账 R5（2026-11-23 人批）。

- fix(calc-methods): calculation-methods 域 V018 三键 PK + R6-2 语义对齐（contract-test live
  四方比对漂移收口续批——gen-shared marker 已刷但 live 暴露 calc 域落后：POST 缺
  testingStandardCode 落 DB 23502 NOT NULL → 500 实锤；参照实现 = nextjs 5201）。
  CalculationMethodEntity/CalculationMethodKey 升三键（testing_standard_code @Id 成员 +
  NOT NULL，镜像 shared schema.ts L675-690 V018）；语义镜像 nextjs
  db-queries-calc-techreq.ts：GET/PUT 2 段路径作用于 standard 升序首行（R6-1），PUT 的
  PK 三键不可被 patch 改写（Mapper.applyUpdate 摘 testingStandardCode 合并）；DELETE 删
  该 obj+param 全部 standard 行（@Modifying JPQL，未命中 404，@Transactional）；list 三参
  可选等值过滤 + ORDER BY testingStandardCode asc（第三参 testingStandardCode 契约生成面
  未声明且生成物禁改，Controller 经 RequestContextHolder 读取）；POST 缺 standard →
  400 VALIDATION_ERROR「testingStandardCode 必填（库列非空且为主键成员）」（新增
  DomainValidationException + GlobalExceptionHandler 映射，修 live 500）、dup 三键 →
  400「计算方法已存在（object+parameter+standard）」、成功 201；list/single/PUT/POST
  响应附派生 id `cr-<obj>-<param>`（生成 DTO 禁改无扩展面，CalculationMethodPayloads
  在 controller 出口折 DTO 为 JSON 节点树附 id——Jackson mix-in 实证不成立后弃用）。
  测试：CalculationRuleServiceTest.java 更名 CalculationMethodServiceTest.java（类名对齐）
  并改写 13 用例（三键 filter/findFirst/deleteByObjectAndParameter + 400 语义 + 派生 id +
  handler 映射）；red-first 走满（红灯证据两次入库 → phase --to green → 复绿）。
  gate L0-L5 exit 0。live 验证：POST/GET/PUT/DELETE 全环 + 三参过滤实探过（5205
  .env.local 重启）。挂账：404/400 envelope 带 details:{} 生成面差异（CT drop 名单已含，
  不拦比对）。
- chore(gen-shared): gen-shared marker 刷新批（shared 413cb67，141 commit 契约累积漂移
  收口，消费侧 mirror 同步按家族治理免批）。生成面 regen（shared dto/api + 新增
  report-name-interfaces 面 + `RetestMode`；ExtFieldDef 三件随契约退役）。
  实体层漂移修复：新增 `TimestamptzStringConverter`（AttributeConverter&lt;String, Instant&gt;，
  ISO-8601 ↔ Instant，null/空串直通）+ 24 实体 created_at/updated_at 挂 @Convert
  （原 String 默认推 varchar vs 库 timestamptz → RepositoryPgTest schema-validation 红，
  42704/42804 同族）；SampleReceiptEntity.issued_at 本就 OffsetDateTime 原生映射不动。
  实体 stale 列摘除（对账工具 `_work/diff_entity_schema.py` 驱动，STALE 归零）：
  ParamInterfaceEntity component_path/is_official/sort_order、CalculationMethod
  specimen_count、InspectionObject inspection_specialty_code、InspectionReportName
  ext_fields、Sample curing_condition/age、TestRecord requirement_code、
  ParamInterfaceLink config；码表实体摘 tenant_id @Id/@IdClass（CatalogEntryKey 删）。
  TechnicalRequirementEntity min/max_value Integer→BigDecimal（库 numeric(12,4)，
  换算收 mapper，DTO 面零改动）。六裁定连锁：4 码表 Repository/Service/Controller 全链
  摘 tenantId；对象专项改 junction EXISTS 派生（InspectionDictionaryService 经
  InspectionSpecialtyObjectRepository，写入走 InspectionJunctionService——nextjs 同形）。
  phase lock：红灯证据经 stash 主代码复现真红（L4 schema-validation）→ 恢复复绿 →
  凭证据出区，未用 --force。gate L0-L5 exit 0（231/231）。同步清单：vue/react/aspnetcore
  同批同节奏提交（marker 全家族统一 413cb67）。
  挂账（禁顺手做）：4 处实体 MISSING（库有列实体未映射不拦验证：ParamInterface.version、
  ParamInterfaceLink.inspection_standard_code、SampleReceipt.ext/retest_mode、
  TestRecord.ext）；DTO TenantId/InspectionSpecialtyCode 契约面摘除（shared 人批另批）。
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
