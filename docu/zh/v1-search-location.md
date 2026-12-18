# 用地点关键词开启 TikTok 地点发现：`GET /v1/search/location`

需要围绕某个城市或地点词开展社交内容研究时，可以先用 Bodapi 的地点搜索端点提交文本查询。该端点的官方说明是“按文本查询搜索地点”；它没有公开返回数据的业务字段清单，因此集成前应先在 Playground 查看实际响应。

## 端点会做什么

端点接收可选的地点关键词以及分页相关参数。比如，团队可以用 `London` 发起地点词检索，为本地内容研究或地点主题的后续分析建立查询入口。页面未公开结果中的地点名称、标识或其他业务字段，本文不对其作字段承诺。

- **方法：** `GET`
- **路径：** `/v1/search/location`
- **官方端点文档：**[查看此端点](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-location)

## 公开请求参数

| 位置 | 参数 | 类型 | 必填 | 默认值或页面示例 |
|---|---|---|---|---|
| 查询参数 | `count` | number | 否 | `10`（页面显示默认值及示例） |
| 查询参数 | `offset` | number | 否 | `0`（页面显示默认值及示例） |
| 查询参数 | `keyword` | string | 否 | 示例：`London`；未显示默认值 |
| 请求头 | `X-Bodapi-Key` | string | 是 | 在 Bodapi 控制台的 API keys 区域创建或查看 |

官方页没有路径参数，也没有请求体参数。产品页说明，请求需要与有效订阅计划关联的 Bodapi API key。

## 分页说明

`offset` 的默认值为 `0`。端点说明还写明：响应中若 `hasMore` 等于 `1`，会有用于下一组结果的 `cursor` 值。公开请求参数列表没有列出 `cursor`，页面也没有说明如何把该值传回请求；请在 Playground 核对分页流程，不要仅凭 `offset` 推断游标用法。

## 请求示例

官方示例给出的请求路径是相对路径 `/api/tiktok-mobile-video-api/v1/v1-search-location`。下面把它写成可运行的 cURL 结构，并把密钥留在环境变量中。官方页面没有单独列出 API 主机配置；这里使用文档所在的 `https://bodapi.com` 主机，调用前可在端点 Playground 确认请求地址。

```bash
: "${BODAPI_KEY:?请先在环境变量 BODAPI_KEY 中设置 Bodapi API key}"

curl --get 'https://bodapi.com/api/tiktok-mobile-video-api/v1/v1-search-location' \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'keyword=London' \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

以上仅展示公开参数与认证头的调用结构；没有执行请求，也没有使用真实密钥。若需要调整参数或查看响应，请打开[官方 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-location)。

## 响应信息与字段边界

官方端点页列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。对 `200 OK` 的说明仅为请求成功并返回该端点的响应负载。页面未提供 JSON 响应样例或响应 schema，因此 `hasMore` 和 `cursor` 之外的业务字段未公开；这两个词只在分页说明中出现，页面未给出类型或完整结构。

## 产品、价格与联系

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [官方计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询 API 使用或需求

本文描述 Bodapi 页面所列的第三方 API。Bodapi 与 TikTok 无隶属关系；TikTok 是其权利人所有的商标。
