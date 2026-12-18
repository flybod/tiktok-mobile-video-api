# 按音乐 ID 查找相关短视频：TikTok Mobile Video API

如果内容团队已经拿到一段 TikTok 音乐的 ID，这个端点可按该 ID 查询相关视频。它适合用于整理围绕同一音乐的公开内容样本，支持创意研究或活动复盘；具体可用来分析的字段，取决于接口实际返回内容。

## 端点做什么

Bodapi 官方端点文档将此功能描述为“按音乐 ID 搜索视频”。请求方式是 `GET`，路径为 `/v1/music/posts/{music_id}`。`music_id` 是路径中的必填字符串。

- [官方端点文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-music-posts-music-id)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)

## 请求参数与认证

| 位置 | 参数 | 必填 | 页面记录 |
| --- | --- | --- | --- |
| 路径 | `music_id` | 是 | 字符串；页面示例为 `6928004115846924290`，并将其列为默认示例值。 |
| 查询 | `count` | 否 | 整数；默认值 `20`，页面示例为 `20`。 |
| 查询 | `offset` | 否 | 整数；默认值 `0`。 |
| 查询 | `region` | 否 | 字符串；Alpha-2 国家代码，页面示例为 `GB`，未列默认值。 |
| 请求头 | `X-Bodapi-Key` | 是 | 使用 Bodapi API key。 |

端点页面提到：如果响应中的 `hasMore` 值为 `1`，还会有 `cursor` 值用于下一组结果。公开页面没有说明如何将该 `cursor` 放入后续请求；页面列出的查询参数中只有 `offset`，因此请在官方 Playground 中确认实际翻页格式。

## cURL 请求骨架

官方文档提供了请求路径片段和请求头示例，但没有给出完整 API 主机名。下面保留官方文档的路由形式；将 `<API_BASE_URL>` 替换为 Bodapi 控制台或 Playground 展示的主机名，将 `<MUSIC_ID>` 替换为目标音乐 ID。示例密钥仅从环境变量读取。

```bash
curl -X GET '<API_BASE_URL>/api/tiktok-mobile-video-api/v1/v1-music-posts-music-id/<MUSIC_ID>?count=20&offset=0&region=GB' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

文档页面还展示了 `music_id` 的示例值 `6928004115846924290`。此处使用占位符，避免把示例 ID 当作实际查询目标。发送请求前，可在 [官方 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-music-posts-music-id) 查看请求主机及可运行参数；不要把 API key 写入源码或公开日志。

## 响应公开信息与限制

端点页仅说明 `200 OK` 表示请求成功并返回端点响应载荷。该页面没有展示响应样例或响应 schema，也没有公布视频对象的业务字段。因此，视频条数、作品 ID、作者信息、发布时间或互动指标等都不能据此认定为本端点保证返回的字段。文档对分页只提及 `hasMore` 和 `cursor`，未提供其完整响应结构。

页面列出 `401`、`402`、`403`、`422`、`423`、`429` 和 `502` 等其他响应码，但没有在此处进一步说明各码的响应体结构。

## 价格与咨询

此端点页面标示每次调用消耗 `1 credit`。套餐和计费信息以 [官方价格页](https://bodapi.com/apis/tiktok-mobile-video-api/plans) 为准。需要了解产品或咨询数据需求，请通过 [Bodapi 联系页](https://bodapi.com/contact) 联系服务方。

本项目介绍由第三方独立整理，与 TikTok 没有隶属或背书关系。TikTok 名称仅用于说明所涉平台数据产品。
