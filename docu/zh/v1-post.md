# 用视频链接查询 TikTok 视频：Bodapi `GET /v1/post`

当社媒分析团队需要把一条 TikTok 视频链接接入内容核验或研究流程时，Bodapi 的 `GET /v1/post` 可按视频网页链接发起查询。官方页面说明该端点接受 `vm.tiktok.com` 或 `tiktok.com` 链接。

## 端点功能与适用场景

该端点根据提供的视频链接请求对应视频数据。一个实际用法是：在内容研究流程中，将待核验的视频链接传入接口，再把接口返回内容交给后续内部流程处理。官方页面没有公开返回数据的业务字段，因此集成前应先在官方 Playground 登录测试，并确认实际返回内容是否满足所需字段。

- **方法与路径：** `GET /v1/post`
- **官方端点说明：** Video by web URL；可使用 `vm.tiktok.com` 或 `tiktok.com` 链接。
- **分页：** 该端点页面没有展示分页参数或分页说明。

## 请求参数与认证

| 位置 | 参数 | 必填 | 类型 | 页面明确显示的信息 |
| --- | --- | --- | --- | --- |
| 路径 | 无 | — | — | 页面未列出路径参数。 |
| 查询 | `video_url` | 是 | 字符串 | 视频网页链接。页面将 `https://vm.tiktok.com/ZMekDdYeX/` 同时显示为默认值和示例值；参数仍标记为必填。 |
| 请求头 | `X-Bodapi-Key` | 是 | 字符串 | Bodapi API 密钥；页面提示可在控制台的 API keys 下创建或查看。 |

产品页说明，请求需要关联有效订阅计划的 Bodapi API 密钥。请先在本地安全设置 `BODAPI_KEY` 环境变量，再运行示例。示例中的链接采用官方文档展示的样例，不会发起请求，也不包含真实密钥。

```bash
curl -X GET \
  'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post?video_url=https%3A%2F%2Fvm.tiktok.com%2FZMekDdYeX%2F' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

此示例沿用官方页面展示的 Bodapi 网关调用格式。页面中的接口标识为 `GET /v1/post`，网关示例 URL 则包含产品路由前缀。完整参数详情可在[官方端点文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post)查看；Playground 需要登录后才能发送实时请求。

## 官方公开的响应信息

页面列出以下 HTTP 状态码：`200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`。其中 `200` 的说明只有“请求成功并返回该端点响应负载”。

官方页面没有展示成功响应样例，也没有公开响应 schema、通用 envelope 或业务字段列表。因此，视频标题、作者、统计数据等具体字段均不能据该页面确认。上面的示例只展示请求格式，不表示实际响应内容。

## 产品、定价与联系

- 查看 [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)。
- 在 [官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)查看当前计划与端点计费信息。
- 需要咨询数据需求时，请通过 [Bodapi 联系页](https://bodapi.com/contact)联系团队。

Bodapi 是第三方数据 API 服务，与 TikTok 不存在隶属、授权或背书关系。TikTok 名称及相关商标归其各自权利人所有。
