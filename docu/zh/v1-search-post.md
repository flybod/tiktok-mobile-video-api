# 用关键词发现 TikTok 视频：`GET /v1/search/post`

当内容研究或社交聆听流程需要按文字查询查找视频时，Bodapi 的 TikTok Mobile Video & Social Data API 提供了这个搜索端点。它的官方说明将功能描述为“按文字查询搜索视频”。团队可将其作为发现候选内容的入口，再结合自身审核和研究流程使用结果。

## 端点与认证

- **方法与路径：** `GET /v1/search/post`
- **用途：** 按查询词搜索视频。
- **认证：** 必须在请求头中传入 `X-Bodapi-Key`。API 密钥可在 Bodapi 控制台的 API 密钥页面创建或查看。
- **路径参数：** 官方页面未列出路径参数。

## 公开请求参数

| 位置 | 参数 | 必填 | 默认值或页面说明 |
|---|---|---:|---|
| 查询参数 | `keyword`（字符串） | 是 | 页面同时显示默认值和示例为 `nike`；它仍将该项标为必填。请在每次请求中明确传入查询词。 |
| 查询参数 | `count`（整数） | 否 | 默认 `10`；示例 `10`。 |
| 查询参数 | `offset`（整数） | 否 | 默认 `0`；示例 `0`。说明文字提到，当响应中的 `hasMore` 为 `1` 时会有用于下一组结果的 `cursor` 值。 |
| 查询参数 | `region`（字符串） | 否 | 示例 `GB`；页面说明其为两位国家代码，没有列出默认值。 |
| 查询参数 | `sort_type`（字符串） | 否 | 可为空；`3` 表示按发布时间，`1` 表示最受喜欢，`0` 表示相关性。没有列出默认值。 |
| 查询参数 | `publish_time`（字符串） | 否 | 可为空；`0` 表示不限时间，`1` 表示昨天，`7` 表示本周，`30` 表示本月，`90` 表示近三个月，`180` 表示近六个月。没有列出默认值。 |
| 请求头 | `X-Bodapi-Key`（字符串） | 是 | 使用控制台中的 Bodapi API 密钥。 |

页面没有把 `cursor` 列为请求参数，也没有说明它与 `offset` 如何配合。有关下一页请求的实际参数格式，请以端点 Playground 展示为准。

## 调用示例

官方页面给出了相对网关路径 `/api/tiktok-mobile-video-api/v1/v1-search-post`，但示例没有提供 API 主机名。下面保留该已公开路径，并用环境变量表示主机根地址；首次调用前，请在端点 Playground 核对主机地址和完整参数格式。此示例仅用于说明结构，不会发送请求。

```bash
curl --get "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-search-post" \
  --data-urlencode "keyword=nike" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

请将 `BODAPI_BASE_URL` 设置为 Playground 给出的主机根地址，并通过环境变量 `BODAPI_KEY` 提供自己的密钥。示例不包含密钥值，也未执行真实 API 调用。

## 响应与分页信息

端点页面列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码，并将 `200` 描述为请求成功且返回端点响应载荷。页面没有公开响应模式或响应样例，因此**视频业务字段未公开**，不能据此断言响应含有视频标题、作者、链接或互动指标等字段。

分页说明只在 `offset` 的描述中提到：若响应里的 `hasMore` 等于 `1`，会有用于下一组结果的 `cursor` 值。页面没有给出响应结构、`hasMore` 或 `cursor` 的正式字段定义，也没有列出 `cursor` 请求参数。请在 Playground 查看可用参数和实际示例。

## 页面与联系

- [查看该端点的官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-post)
- [查看 TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [查看该产品的计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi 咨询](https://bodapi.com/contact)：可就数据需求或使用问题联系团队。

TikTok 名称用于标识相关平台。本页面介绍的 API 由 Bodapi 提供，与 TikTok 不存在隶属或背书关系。
