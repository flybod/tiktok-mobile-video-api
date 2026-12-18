# 用 Hashtag ID 开启 TikTok 话题视频检索：Bodapi 端点说明

当运营或研究团队已经拿到一个 hashtag ID，并希望把它纳入话题探索流程时，可以评估 Bodapi TikTok Mobile Video & Social Data API 的 `GET /v1/hashtag/{hashtag_id}`。官方端点页将其描述为“Search videos by hashtag ID”。下文只说明该端点页面明确公开的内容，不推测未展示的数据字段或检索范围。

## 适用场景

例如，内容分析团队在整理某次活动的 hashtag ID 后，可以将该端点作为一个待验证的接口调用步骤，观察它返回的端点载荷是否适合后续工作流。官方页面没有公开业务响应 schema 或字段列表，因此在实际确认响应前，不应假设会返回视频标题、作者、播放量、时间戳、热度指标或分页记录。若需要以返回结果设计报表，应先查看端点 Playground 的实际参数与响应展示。

## 已公开的端点与请求项

- **HTTP 方法与路径：** `GET /v1/hashtag/{hashtag_id}`
- **路径参数：** `hashtag_id`，字符串，必填。页面展示的默认值和示例值均为 `2878999`。页面还说明路径参数按顺序追加至请求路径，并按单个路径段进行 URL 编码。
- **查询参数：** 端点页未展示查询参数。
- **请求头／认证：** 必填 `X-Bodapi-Key` 请求头，值为 Bodapi API key。官方说明可在控制台的 API keys 下创建或查看密钥；产品页也说明请求需要与有效订阅计划关联的有效 API key。文档没有说明 Bearer token 等其他认证方式。
- **分页：** 端点页没有展示分页参数或分页响应约定；分页是否适用未公开。
- **计费提示：** 端点页标示每次调用 1 credit。具体计划与价格请以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 调用示例骨架

官方文档示例展示的请求目标为相对路径 `/api/tiktok-mobile-video-api/v1/v1-hashtag-hashtag-id/2878999`，并使用 `X-Bodapi-Key`。该页面没有给出可直接复制使用的 API 主机名。单独把官方相对路径交给 cURL 会因缺少主机名而失败；下面保留文档展示的路由，用环境变量占位 API 主机，并使用 API key 环境变量占位符。请先从官方 Playground 核对 API 主机及完整调用格式。此示例仅为骨架，不会执行请求。

```bash
: "${BODAPI_BASE_URL:?请设置为 Playground 展示的 API 主机／基础 URL}"
: "${BODAPI_KEY:?请在本地环境中设置 Bodapi API key}"

curl --request GET \
  "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-hashtag-hashtag-id/2878999" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

若替换示例值，请将 `2878999` 换成目标 `hashtag_id`。不要把真实密钥提交到代码仓库或写入公开文档。上例的路由和密钥请求头来自该端点页；`BODAPI_BASE_URL` 是为补齐文档未展示的主机名而设置的本地占位变量，并非官方公布的主机值。

## 响应：公开内容与限制

官方端点页列出的响应状态码为 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`。页面对 `200 OK` 的说明仅为请求成功并返回端点响应载荷；没有展示响应 JSON 示例、通用 envelope、业务字段列表或字段类型。因此，**业务响应字段未公开**，不能据此宣称响应含有某类视频信息、统计指标或分页游标。集成前请在端点 Playground 查看可用的响应展示，并针对实际取得的响应实现解析。

## 官方链接

- [此端点的官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-hashtag-hashtag-id)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [官方计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：可联系团队咨询产品问题。

*非关联说明：TikTok 是其权利人的商标。本页仅介绍 Bodapi 的第三方 API 端点，不表示 TikTok 对 Bodapi 或本文作出背书。*
