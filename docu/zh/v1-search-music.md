# 用文本线索检索音乐：Bodapi TikTok 音乐搜索端点

当内容策划或市场研究团队需要按关键词发现音乐条目时，可以评估 Bodapi TikTok Mobile Video & Social Data API 的音乐搜索端点。官方说明其用途是按文本查询音乐；具体返回字段应以文档 Playground 中实际显示的结果为准。

- [产品页：TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点文档：GET /v1/search/music](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-music)
- [方案与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)

## 适合的业务场景

团队可以用品牌词、活动词或其他文本线索发起音乐检索，为内容选曲调研建立一个可重复的查询入口。`filter_by` 可选择全部、标题或创作者维度；`sort_type` 可选择相关性、使用量、最近、时长较短或时长较长等排序方式。实际结果是否符合具体策划需求，需在 Playground 中检查。

## 端点与请求参数

- **方法与路径：** `GET /v1/search/music`
- **功能：** 按文本查询音乐。
- **Path 参数：** 官方页面未列出。
- **Query 参数：**

| 参数 | 必填 | 类型 | 官方默认值 | 说明 |
| --- | --- | --- | --- | --- |
| `keyword` | 是 | string | `nike`（页面同时标为必填） | 查询文本。 |
| `count` | 否 | integer | `10` | 页面示例值为 `10`。 |
| `offset` | 否 | integer | `0` | 页面提示：响应中的 `hasMore` 等于 `1` 时，还会有供下一组使用的 `cursor` 值；文档未列出 `cursor` 请求参数或明确续页传参方法。 |
| `region` | 否 | string | `GB` | Alpha-2 国家代码。 |
| `filter_by` | 否 | string | 未展示 | 可为空，或取 `0`（全部）、`1`（标题）、`2`（创作者）。 |
| `sort_type` | 否 | string | 未展示 | 可为空，或取 `0`（相关性）、`1`（使用量最多）、`2`（最近）、`3`（时长最短）、`4`（时长最长）。 |

- **Header：** `X-Bodapi-Key`，必填。官方说明从控制台的 API keys 页面创建或查看密钥。
- **认证方式：** 在请求头中传入 Bodapi API key。
- **计费提示：** 端点页标注为每次调用 1 credit；方案与可用额度见[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)。

## cURL 调用示例

示例使用官方文档展示的网关主机和请求路由。将密钥预先放入 `BODAPI_KEY` 环境变量；命令不会把密钥写入文章或 URL。

```bash
curl -G 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-search-music' \
  --data-urlencode 'keyword=nike' \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'region=GB' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

`keyword=nike`、`count=10`、`offset=0` 和 `region=GB` 均取自端点页所示示例值。按需添加可选的 `filter_by` 或 `sort_type`。端点页的 Playground 需要登录后才能发送实时请求并查看响应；本文没有发送请求。

## 响应信息与字段边界

端点页列出 `200 OK`，并将其描述为请求成功且返回端点响应载荷。页面没有提供音乐结果的响应 schema，也没有展示响应 JSON 样例，因此音乐条目的业务字段尚未公开。不要据此假定返回歌曲名、作者、音乐 ID、使用量或其他字段。

分页说明只提及：当响应中的 `hasMore` 为 `1` 时，还会有下一组所用的 `cursor` 值。页面没有公开响应结构，也没有说明如何把这个值用于下一次请求；请求参数表只列出 `offset`，未列出 `cursor`。

文档列出的响应状态码为 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`；页面仅对 `200` 提供了文字说明。

## 查看方案并联系 Bodapi

可在[产品页](https://bodapi.com/apis/tiktok-mobile-video-api)查看 API 概览，在[方案与定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)核对当前计划信息。关于接入或数据需求，请通过[联系页](https://bodapi.com/contact)联系 Bodapi。

**非关联声明：** TikTok 名称仅用于说明数据服务所涉及的平台。本产品由 Bodapi 提供，本文不表示其获得 TikTok 的认可或与 TikTok 存在关联。
