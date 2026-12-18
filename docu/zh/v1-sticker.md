# 用贴纸 ID 补充 TikTok 视频效果信息：Bodapi `GET /v1/sticker`

如果内容运营团队已经从视频数据中取得贴纸 ID，可以用 Bodapi 的 `GET /v1/sticker` 按 ID 查询效果信息。官方文档将其描述为按 ID 获取效果信息，并提示 ID 可查看视频响应中的 `stickers` 字段。一个实际场景是把这些 ID 交给内部内容分析流程，尝试为使用效果的公开视频补充效果相关资料。

## 端点做什么

- **方法与路径：** `GET /v1/sticker`
- **官方描述：** 按贴纸 ID 查询效果信息；官方页面提示可从视频响应的 `stickers` 字段查看这些 ID。
- **分页：** 端点页面没有展示分页参数或分页说明。

官方页面没有进一步列明查询结果包含哪些业务字段。因此，应用在接入时应以实际响应和官方 Playground 为准，不要预设效果名称、作者、热度或其他属性一定会返回。

## 请求参数与认证

| 位置 | 参数 | 必填 | 类型与说明 |
|---|---|---:|---|
| 查询参数 | `sticker_ids` | 是 | 字符串；以逗号分隔的 ID。页面示例和默认值为 `1108584,1108584`。 |
| 请求头 | `X-Bodapi-Key` | 是 | Bodapi API 密钥；官方页面指引用户在控制台的 API keys 区域创建或查看。 |

端点没有展示路径参数。官方页面的请求代码使用相对路径 `/api/tiktok-mobile-video-api/v1/v1-sticker`，但代码中没有包含主机名或完整 API base URL。请在端点 Playground 确认服务地址后，再设置下方的 `BODAPI_BASE_URL`。不要将密钥写入源代码或公开仓库。

```bash
# 将 BODAPI_BASE_URL 设为官方 Playground 显示的 API base URL。
# BODAPI_KEY 应来自你自己的 Bodapi 控制台。
curl -G "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-sticker" \
  --data-urlencode 'sticker_ids=1108584,1108584' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

此示例使用官方页面展示的查询字段、请求头和相对路径，并以环境变量作为主机及密钥占位符；未执行带密钥请求。端点页面列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码，并将 `200` 描述为请求成功且返回端点响应负载。

## 响应信息与字段限制

该端点的公开页面没有展示响应 schema，也没有提供业务响应样例。页面只说明 `200 OK` 会返回端点响应负载，没有公开负载中具体的业务字段。集成方可先在 Playground 查看可用参数及响应，再决定如何解析结果。

端点页面标示每次调用消耗 **1 个 credit**。额度和方案以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 查看文档或联系 Bodapi

- [查看 `GET /v1/sticker` 官方端点文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker)
- [查看 TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [查看方案与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi，咨询 API 使用问题](https://bodapi.com/contact)

本文介绍 Bodapi 提供的第三方 API。TikTok 是其权利人的商标；Bodapi 与 TikTok 无关联，也未声称获得 TikTok 背书。
