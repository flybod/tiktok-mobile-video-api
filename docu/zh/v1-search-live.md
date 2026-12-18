# 用关键词检索 TikTok 直播：`GET /v1/search/live`

当团队需要围绕一个主题梳理 TikTok 直播内容时，可以评估 Bodapi 的直播搜索端点。官方将它描述为按文本查询搜索直播。市场研究人员可以用业务关键词发起检索，再在自己的流程中核对和整理结果。

## 端点能做什么

该端点属于 TikTok Mobile Video & Social Data API，官方文档记录的方法和路径为 `GET /v1/search/live`。它面向直播搜索，不是直播间详情或排行榜端点。官方页面没有承诺特定检索覆盖范围，也没有列出结果中一定包含哪些直播或账号信息。

例如，团队可以把候选关键词作为查询输入，用于探索某个主题的直播内容。后续分析能使用哪些具体属性，取决于实际返回内容；公开文档没有披露业务字段清单。

## 请求参数与认证

公开文档列出的请求项如下。页面没有列出路径参数。

| 位置 | 参数 | 必填 | 类型及默认值 | 说明 |
|---|---|---:|---|---|
| 查询参数 | `keyword` | 是 | 字符串；页面显示默认值 `work` | 查询文本；示例值为 `work` |
| 查询参数 | `count` | 否 | 整数；默认 `10` | 页面列出的每次请求计数参数 |
| 查询参数 | `offset` | 否 | 整数；默认 `0` | 页面提示：响应中的 `hasMore` 等于 `1` 时，还会有供下一组结果使用的 `cursor` 值；文档没有说明 `cursor` 与 `offset` 如何对应 |
| 查询参数 | `region` | 否 | 字符串；未列默认值 | Alpha-2 国家代码；示例为 `GB` |
| 请求头 | `X-Bodapi-Key` | 是 | 字符串 | 从控制台的 API keys 页面创建或查看密钥 |

认证方式是通过 `X-Bodapi-Key` 请求头传入 Bodapi API key。请将密钥保存在环境变量中，不要写入代码仓库。

## 请求示例

官方页面提供的示例使用 Playground 的相对路由 `/api/tiktok-mobile-video-api/v1/v1-search-live`，而端点标题标注的接口路径是 `/v1/search/live`。该页没有展示可用于独立 `curl` 请求的主机地址。下面保留官方示例中的路由和参数，并将主机设为占位环境变量；请先从 Playground 确认其提供的请求主机或完整调用地址，再设置 `BODAPI_BASE_URL`。不要将占位值当成真实主机。

```bash
curl -X GET "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-search-live?count=10&offset=0&region=GB&keyword=work" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

示例使用 `keyword=work`、`count=10`、`offset=0` 和 `region=GB`，并以 `$BODAPI_KEY` 作为 API key 环境变量占位符。官方示例不含主机地址，因此单凭端点页无法组成可直接执行的完整公网 `curl` URL。请在 [端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-live) 查看可运行请求及参数详情；示例不包含真实密钥，也不代替实际授权调用。

## 响应与分页信息的边界

端点页只说明请求成功时会返回该端点的响应负载，没有公开响应样例或响应 schema。因此，直播条目的业务字段尚未公开，不能仅凭端点名称推断返回字段。

文档的分页说明提到 `hasMore` 和下一组结果的 `cursor`，但没有给出它们所在的响应结构、字段类型或完整翻页示例。`offset` 的默认值记录为 `0`。集成时应以 Playground 中的实际响应和官方后续说明为准，不要预设未公开的业务字段。

## 产品、价格与联系

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [该 API 的方案与价格](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)

端点文档当前列出每次调用消耗 1 个 credit。方案、额度和价格请以价格页的当前信息为准。若需要咨询数据需求或接入问题，可通过[联系页](https://bodapi.com/contact)联系 Bodapi。

*说明：本文描述的是第三方 Bodapi API。TikTok 为其权利人所有的商标；本文不表示与 TikTok 存在官方关联或获得其背书。*