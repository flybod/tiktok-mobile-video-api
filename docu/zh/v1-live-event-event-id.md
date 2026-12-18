# 用活动 ID 查询 TikTok 直播活动信息：Bodapi 端点指南

当运营或分析流程已经拿到直播活动 ID 时，可以用 Bodapi 的 `GET /v1/live/event/{event_id}` 请求该活动的信息。官方文档将此端点描述为“Get live event info by ID”。

## 适合什么场景

例如，团队在自己的工作台记录了一个直播活动 ID，希望把按 ID 查询活动信息这一步接入内部工作流。此端点可作为查询入口；实际能展示哪些业务内容，取决于返回数据。官方端点页没有公开业务响应字段，因此不应预设它会返回标题、主播信息、观众数或其他具体项目。

文档说明 `event_id` 可从用户信息中取得。若你的流程尚未保存活动 ID，可先查看用户信息相关端点，再将得到的 ID 传入此查询。

## 官方公开的请求信息

| 类型 | 名称 | 要求 | 说明 |
| --- | --- | --- | --- |
| 方法与路径 | `GET /v1/live/event/{event_id}` | — | 查询指定直播活动信息 |
| 路径参数 | `event_id`（字符串） | 必填 | 直播活动 ID；页面示例为 `7295967245652459563`，并说明可从用户信息取得 |
| 请求头 | `X-Bodapi-Key`（字符串） | 必填 | Bodapi API 密钥；需在账户控制台创建或查看 |
| 查询参数 | 未列出 | — | 官方端点页没有展示查询参数 |
| 请求体 | 未列出 | — | 官方端点页没有展示请求体 |
| 分页 | 未列出 | — | 官方端点页没有说明分页参数或分页行为 |

产品页说明请求使用与有效订阅计划关联的 Bodapi API 密钥。端点页列出认证头 `X-Bodapi-Key`。本端点页面当前标注每次调用消耗 1 个额度；方案与计费详情请以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 调用示例

官方文档提供的网关请求路径为 `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-event-event-id/{event_id}`。下面保留 `BODAPI_KEY` 环境变量占位符，并使用双引号让类 Unix Shell 展开变量。将 `YOUR_EVENT_ID` 替换为实际活动 ID 后即可按文档路由结构发起调用。

```bash
EVENT_ID="YOUR_EVENT_ID"
curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-event-event-id/${EVENT_ID}" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

请先在当前 Shell 环境中配置 `BODAPI_KEY`，不要把密钥写入脚本或提交到代码仓库。此处仅核对了文档中的网关路径、必需请求头和 Shell 变量展开写法；没有执行 API 请求，也没有使用密钥。若需交互式核对参数，可在[官方端点页的 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-event-event-id)查看。

## 响应说明与字段限制

官方页面列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。对 `200` 的说明只有“请求成功并返回端点响应载荷”。页面没有展示响应示例或响应字段 schema，也没有公开 `data` 内部的业务字段。因此，本文不推断具体字段名称、类型或可用内容。

## 官方链接

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-event-event-id)
- [产品定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：可通过官方联系页咨询产品问题。

*非关联说明：Bodapi 是第三方服务；本文不表示其与 TikTok 存在官方背书或关联关系。*
