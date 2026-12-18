# 按用户名查询 TikTok 用户信息：为创作者研究工作流提供一个 API 入口

当团队需要围绕一个已知 TikTok 用户名开展账号研究、整理候选创作者清单，或在自己的工作流中发起后续检查时，可以评估 Bodapi TikTok Mobile Video & Social Data API 的 `GET /v1/user/{username}` 端点。官方页面将其描述为“User information by username”；具体会返回哪些用户资料字段，公开文档没有列明，因此集成时应先在 Playground 查看实际响应，而不要预设字段。

## 此端点公开说明的功能

这个端点接受用户名作为路径参数，用于按用户名获取用户信息。比如，内容研究团队可以把候选创作者名单中的用户名逐个送入工作流，供后续人工审核或内部处理。此示例说明的是一种应用流程，并不代表官方承诺返回任何特定账号资料、指标或可用性。

官方路径是 `GET /v1/user/{username}`。请求参数、认证方式和文档边界如下：

| 类型 | 参数 | 是否必填 | 已公开信息 |
| --- | --- | --- | --- |
| 路径 | `username` | 必填 | 字符串；文档示例为 `@nike`。路径中的单个片段需进行 URL 编码，官方请求示例将 `@` 写为 `%40`。 |
| 请求头 | `X-Bodapi-Key` | 必填 | Bodapi API key；官方说明可在控制台的 API keys 区域创建或查看。 |
| 查询参数 | 未列出 | — | 该端点页面没有展示查询参数。 |
| 请求体 | 未列出 | — | 页面展示为 GET 请求，未列出请求体。 |
| 分页 | 未列出 | — | 页面未公布分页参数或分页响应规则。 |

## 调用骨架

官方端点页给出的示例路由为 `/api/tiktok-mobile-video-api/v1/v1-user-username/%40nike`，并使用 `X-Bodapi-Key` 请求头。页面展示的是相对网关路由，没有在该示例中给出完整的绝对主机地址。下面保留该公开路由，以环境变量占位；请将 `BODAPI_BASE_URL` 设置为控制台或 Playground 为你的调用环境提供的网关根地址，并在 Playground 核实最终请求格式。此处仅验证了命令的本地 shell 语法，没有发出 API 请求。

```bash
export BODAPI_BASE_URL="<Bodapi 网关根地址>"
export BODAPI_KEY="<你的 API key>"

curl -X GET \
  "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-user-username/%40nike" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

`%40nike` 对应文档示例用户名 `@nike`。运行示例前，请将其替换为目标用户名并按 URL 路径规则编码。示例没有真实密钥，也没有实际执行请求，因此不涉及付费调用。

## 响应信息与边界

该端点文档列出 HTTP 状态码 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`；对 `200 OK` 的文字说明仅表示请求成功并返回该端点响应负载。页面没有给出 JSON 响应样例、响应 schema 或业务字段清单，也没有展示通用响应 envelope。因此，`data`、账号资料字段、计数、简介等都不能据此认定为公开保证的响应字段。应通过官方 Playground 查看实时展示的参数详情和响应，再根据实际响应设计解析逻辑。

端点页面当前标注该调用为 `1 credit/call`。具体方案、额度和适用条款应以 [官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans) 为准。

## 官方资料与联系

- [本端点官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-username)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [方案与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：如需了解更多数据或讨论需求，可通过官方联系页咨询。

*说明：TikTok 及相关名称属于其各自权利人。本页面为第三方 API 的独立说明，不代表 TikTok 官方发布、认可或背书。*
