# 按话题标签 ID 获取 TikTok 视频：把热门话题纳入内容研究流程

当运营团队需要观察某个话题标签下的视频内容时，Bodapi TikTok Mobile Video & Social Data API 的 `GET /v1/hashtag/posts/{hashtag_id}` 可按标签 ID 搜索视频。团队可以将该端点接入自有的研究或监测流程；具体返回字段以端点实际响应为准。

## 端点用途与适用场景

该端点页面将功能描述为“按 hashtag ID 搜索视频”。例如，内容策略团队可以围绕一个已知标签 ID 发起查询，并在自己的系统中评估响应数据是否适合后续分析。端点文档没有公开视频对象的字段结构，因此不要预设它会返回某个具体视频属性。

- **方法与路径：** `GET /v1/hashtag/posts/{hashtag_id}`
- **必填路径参数：** `hashtag_id`，字符串。页面示例及默认展示值为 `2878999`。
- **查询参数：** `count`，整数，可选，默认 `10`；`offset`，整数，可选，默认 `0`；`region`，字符串，可选，示例为 `GB`，说明为 Alpha-2 国家/地区代码，页面未显示默认值。
- **认证请求头：** `X-Bodapi-Key`，必填。产品页说明请求需使用与有效订阅计划关联的 Bodapi API key。

官方页面另标注该端点为每次调用 1 credit。请查看[当前方案与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)了解页面公布的计划信息。

## 请求示例

官方端点页给出的请求示例使用相对路径 `/api/tiktok-mobile-video-api/v1/v1-hashtag-posts-hashtag-id/2878999`，没有在该片段中提供主机地址；示例里的密钥也采用单引号包裹的占位写法，直接复制到 shell 时不会展开环境变量。下面保留文档中的相对路由，并改成双引号形式以便 shell 展开密钥变量。请将 `BODAPI_BASE_URL` 设置为提供该路由的 Bodapi 主机地址；页面没有在示例中公布该地址。正式试调时也可在端点页 Playground 查看其生成的调用详情。

```bash
export BODAPI_BASE_URL="<Bodapi 主机地址>"
export BODAPI_KEY="<你的 API key>"

curl -G "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-hashtag-posts-hashtag-id/2878999" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

此处使用文档给出的样例 ID、默认参数值和地区代码作为示例。请求主机需与官方 Playground 或 Bodapi 提供的实际调用入口匹配；上例不会在本文中执行，也不包含真实密钥。端点页同时列出规范端点路径 `/v1/hashtag/posts/{hashtag_id}` 与 Playground 路由。完整主机和生产调用地址应以 Playground 展示为准。

分页说明提到：若响应中的 `hasMore` 等于 `1`，还会有用于下一组结果的 `cursor` 值。但页面也将 `offset` 列为可选整数查询参数，未说明如何将 `cursor` 用作下一次请求参数，也未展示这两个值的类型、位置或响应结构。请在 Playground 查看可用参数与实时返回格式。

## 已公开的响应信息与字段边界

端点页列出 `200 OK`，说明请求成功并返回该端点的响应载荷。页面没有给出响应示例或业务响应 schema，因此视频列表及其内部业务字段均未公开。`hasMore` 和 `cursor` 只在分页说明文字中被提及；页面未展示其所在对象、完整类型或其他响应字段。不要据此推断视频字段、排序方式或分页行为的更多细节。

页面还列出 `401`、`402`、`403`、`422`、`423`、`429` 和 `502` 响应代码。各状态码的详细响应体未在该端点页面中展开。

## 官方链接与联系

- [查看此端点的官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-hashtag-posts-hashtag-id)
- [查看 TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [查看当前方案与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- 如需咨询，请访问 [Bodapi 联系页面](https://bodapi.com/contact)。

Bodapi 是第三方 API 服务，与 TikTok 无关联，也不代表 TikTok 的认可或背书。