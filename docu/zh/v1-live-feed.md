# 面向直播趋势观察的接口：TikTok Mobile Video & Social Data API `GET /v1/live/feed`

当团队需要按地区定期观察直播内容动态时，直播 Feed 接口可作为数据采集流程的入口：先请求一页，再根据文档所述的游标提示继续请求。它适合用于搭建内部监测或研究工作流；具体能分析哪些直播属性，取决于接口实际返回的数据，不能仅凭端点名称推定。

## 端点做什么

Bodapi 官方文档将此端点描述为 **Get live feed**。它通过 `GET /v1/live/feed` 请求 TikTok Mobile Video & Social Data API 的直播 Feed。文档列出一个可选地区过滤项，以及两个可选的续页参数。

这不是趋势排名接口；若需求是排名，应单独查看产品目录中的其他直播端点。本页没有承诺某个市场的覆盖范围、直播字段、更新频率或可用性。

## 请求信息

- **HTTP 方法与路径：** `GET /v1/live/feed`
- **官方示例网关地址：** `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed`
- **认证：** 必须在请求头中提供 `X-Bodapi-Key`。下方示例通过 `$BODAPI_KEY` 环境变量引用密钥；请勿把真实密钥写入源代码或提交到版本库。
- **路径参数：** 无。

| 位置 | 参数 | 类型 | 必填 | 官方页面说明 |
|---|---|---|---|---|
| Query | `region` | string | 否 | Alpha-2 国家代码；示例为 `GB`。页面未声明默认值。 |
| Query | `max_time` | string | 否 | Unix 时间戳；说明为使用先前响应中的 `extra.max_time`。示例为 `1700573843637`。 |
| Query | `draw_room_id` | string | 否 | 说明为使用首次直播 Feed 响应中的首个直播 ID，即 `data[0].id_str`。示例为 `7300624451387869995`。 |
| Header | `X-Bodapi-Key` | string | **是** | 从 Bodapi 控制台创建或查看 API key。 |

### 分页提示

端点页没有标出通用的 `page`、`limit` 或 `cursor` 名称，而是给出上述延续提示：后续请求的 `max_time` 可取前一响应的 `extra.max_time`，`draw_room_id` 可取首次响应中的 `data[0].id_str`。两者在参数表中均为可选。由于公开页面未给出响应 schema，客户端需先在 Playground 查看实际响应，确认这些值是否存在后再用于后续调用。

## cURL 调用示例

下例采用端点页中的完整网关地址和参数格式。查询值沿用官方文档的示例值；它们只是示例，不代表已验证的实时数据。示例不会执行请求，也不包含真实密钥。

```bash
export BODAPI_KEY="YOUR_API_KEY"

curl -X GET 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed?region=GB&max_time=1700573843637&draw_room_id=7300624451387869995' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

若从初始请求开始，`max_time` 与 `draw_room_id` 是可选项；可按需仅传 `region`，或不传 query 参数。完整可运行的示例和交互参数请以[官方端点页的 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-feed) 为准。我们没有使用真实 key，也没有执行付费或生产 API 请求。

## 实际公开的响应信息与限制

官方页面列出 `200 OK`，说明请求成功并返回该端点的响应 payload；同时列有 `401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。公开页面未提供响应 JSON 样例或字段 schema。Playground 响应区提示登录后才能发送实时请求并查看响应。

因此，**直播记录的业务字段、响应 envelope、数组结构、空结果表现及各状态码的具体 body 均未在当前公开页面中说明**。除参数描述中提到的 `extra.max_time` 和 `data[0].id_str` 作为分页值外，不应据此假设其他响应字段。接入前请在 Playground 检查响应并按实际 payload 编写解析与容错逻辑。

## 适用场景

例如，市场研究团队可定期按国家/地区代码请求直播 Feed，将实际返回内容保存到自己的观察流程中，并在可用时用文档提示的两个值请求后续内容。这样可为内部直播活动观察或研究提供接口入口；页面没有承诺返回观看人数、主播资料、直播标题等任一特定字段，分析设计应以实际响应为准。

## 官方链接与下一步

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-feed)
- [官方套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)（以页面当前列示内容为准；端点页标示本调用为 1 credit/call）
- [联系 Bodapi](https://bodapi.com/contact)：咨询产品、接入或需求问题。

*非关联说明：TikTok 为其权利人所有的商标。本说明介绍第三方 Bodapi API，不代表 TikTok 的赞助、认可或关联。*
