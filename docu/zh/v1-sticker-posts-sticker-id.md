# 按特效 ID 查找相关视频：TikTok Sticker Posts API

需要围绕某个 TikTok 特效整理相关视频时，Bodapi 的 `GET /v1/sticker/posts/{sticker_id}` 可按特效 ID 查询视频。营销分析团队可以把它接入特效研究流程：先从视频响应中的 `stickers` 字段识别特效 ID，再请求此端点，查看该特效关联的视频数据。官方页面将此功能描述为“Video by effect ID”。

## 端点与认证

- **方法和路径：** `GET /v1/sticker/posts/{sticker_id}`
- **认证：** 必须通过 `X-Bodapi-Key` 请求头提供 Bodapi API key。产品页说明，所有请求都需要与有效订阅计划关联的有效 API key。密钥可在控制台的 API keys 页面创建或查看。
- **分页参数：** 可选 `count`（默认 `10`）和 `offset`（默认 `0`）。`region` 也是可选查询参数，页面将其描述为 Alpha-2 国家/地区代码，示例为 `GB`。
- **计费标注：** 端点页面当前标注 `1 credit/call`。请在调用前查看[最新价格与套餐](https://bodapi.com/apis/tiktok-mobile-video-api/plans)。

| 位置 | 参数 | 必填 | 页面公开的类型、默认值或说明 |
|---|---|---:|---|
| Path | `sticker_id` | 是 | `string`；页面显示默认值和示例均为 `1108584`。 |
| Query | `count` | 否 | `integer`；默认值 `10`。 |
| Query | `offset` | 否 | `integer`；默认值 `0`。页面提示：若响应中的 `hasMore` 等于 `1`，还会有下一组数据的 `cursor` 值。 |
| Query | `region` | 否 | `string`；Alpha-2 国家/地区代码；示例 `GB`。页面未列出默认值。 |
| Header | `X-Bodapi-Key` | 是 | `string`；使用控制台 API keys 中的密钥。 |

## 调用示例

文档展示的 cURL 使用相对路径 `/api/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id/1108584`，并通过 `X-Bodapi-Key` 传入密钥。该端点页未公开可独立调用的 API 主机地址；以下示例保留官方路径，并用主机占位符标出需要从 Playground 或账户配置确认的部分。它是请求格式骨架，不会发起请求：

```bash
curl -G "https://<API_HOST>/api/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id/1108584" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

将 `<API_HOST>` 替换为 Bodapi Playground 或账户配置提供的 API 主机。示例中的 `1108584`、`10`、`0` 和 `GB` 是官方页面给出的参数示例。此处只展示占位 API key，没有使用真实密钥或执行付费请求。若需确认可直接运行的 URL 和参数，可在[端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id) 查看。

端点文档把 `offset` 列为查询参数，但关于下一页的文字还提到 `cursor`。页面没有把 `cursor` 列为请求参数，也没有说明如何提交它；请以 Playground 展示的实际参数为准，不要自行假设 `cursor` 的请求格式。

## 响应信息与字段限制

官方页面列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码；其中仅对 `200 OK` 说明请求成功并返回该端点的响应内容。页面没有展示响应样例、业务字段列表或响应结构。因此，视频对象字段、数据包装结构、记录数量，以及 `hasMore` 和 `cursor` 的正式类型和位置都没有在该页完整公开。

页面仅在 `offset` 的说明中提及：若响应里的 `hasMore` 为 `1`，还会有用于下一组数据的 `cursor` 值。这是分页提示，不是公开的完整响应 schema。集成时应先在 Playground 检查实际响应，再按确认过的字段编写解析逻辑。

## 官方链接

- [产品页：TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id)
- [价格与套餐](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)

需要讨论接入方式或数据需求，可通过[联系页面](https://bodapi.com/contact)联系 Bodapi。

*说明：TikTok 是其权利人的商标。本页介绍 Bodapi 提供的 API，不表示 Bodapi 与 TikTok 存在官方关联或背书关系。*
