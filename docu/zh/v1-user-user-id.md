# 按用户 ID 查询 TikTok 用户资料：Bodapi 接口说明

需要在创作者研究或内容运营流程中，按已知用户 ID 获取用户资料时，可以评估 Bodapi TikTok Mobile Video & Social Data API 的 `GET /v1/user/{user_id}`。官方端点页将其描述为“User information by ID”，并说明 ID 可使用 `uid` 或 `sec_uid`。页面没有公开返回资料的具体字段，因此集成前应先在官方 Playground 检查实际响应。

## 适用场景

例如，运营团队可以把待审核的账号 ID 交给内部工具，再调用此接口取得端点返回内容，供后续人工查看或纳入自己的研究流程。由于公开文档没有说明资料字段，不能仅凭此端点确定返回头像、粉丝数、简介或其他某项资料；请先核对 Playground 中的响应，再决定如何处理数据。

此端点只按用户 ID 查询用户资料。关注列表、粉丝列表和用户名查询在产品目录中是独立端点，不应将那些端点的能力视为本端点的响应内容。

## 官方公开的请求信息

- **方法与路径：** `GET /v1/user/{user_id}`
- **路径参数：** `user_id`，必填字符串；官方说明可为 `uid` 或 `sec_uid`。文档示例值是数字 ID，但生产调用应替换为目标用户的 ID。
- **查询参数：** `region`，可选的 Alpha-2 国家代码；页面展示默认值和示例值均为 `GB`。
- **请求头认证：** 必须通过 `X-Bodapi-Key` 发送 Bodapi API key。官方说明可在控制台的 API keys 区域创建或查看密钥；产品页说明请求需要与有效订阅计划关联的密钥。
- **分页：** 此端点页没有列出分页参数或分页规则。

文档展示的路径模板和参数如下：

```text
GET /api/tiktok-mobile-video-api/v1/v1-user-user-id/{user_id}?region=GB
X-Bodapi-Key: $BODAPI_KEY
```

页面所示 cURL 使用相对路径，没有提供可直接用于独立命令的公网主机名。下面保留官方示例路径，并用环境变量占位主机名；请将 `BODAPI_BASE_URL` 设置为 Bodapi 为你的账户提供的 API 主机名，并从 Playground 核对完整请求格式。示例仅校验了文档展示的请求结构，没有执行请求，也没有使用真实密钥。

```bash
export BODAPI_BASE_URL="<BODAPI 提供的 API 主机名>"
export BODAPI_KEY="<在本地安全设置的 API key>"
USER_ID="<uid 或 sec_uid>"

curl -X GET "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-user-user-id/$USER_ID?region=GB" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

若不指定 `region`，文档标出的默认值为 `GB`。`user_id` 必须替换为实际的用户 ID；不要把尖括号占位内容原样作为请求参数。

## 响应字段与公开限制

官方端点页说明 `200 OK` 表示请求成功并返回该端点的响应载荷。页面还列出 `401`、`402`、`403`、`422`、`423`、`429` 和 `502` 响应码，但没有逐项给出定义。

该页面没有发布响应样例或业务字段 schema。因此，用户资料载荷中的业务字段**未公开**；不能据此承诺特定字段、数据类型、嵌套结构或字段覆盖。文档也没有给出分页响应信息。

端点页面标示每次调用计 1 credit。套餐、额度和计费条件可能依账户计划而异，请以官方定价页为准。

## 官方链接

- [端点文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)

准备集成该端点？请先在 Playground 查看请求参数和响应，再通过[联系页面](https://bodapi.com/contact)咨询账户或接入问题。

*TikTok 是其权利人的商标。本页介绍的是 Bodapi 的第三方 API，不表示与 TikTok 存在官方关联或背书。*
