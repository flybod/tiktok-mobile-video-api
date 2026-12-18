# 按用户查看 TikTok 视频发布列表：用创作者动态支持内容研究

对于内容研究或社媒分析团队，按用户查看发布列表可以作为创作者动态跟踪流程的一个数据入口。团队可围绕目标用户发起请求，再将实际返回内容接入自己的检索或分析流程。官方文档将此端点描述为“User video feed”。

## 端点做什么

此端点读取指定 TikTok 用户的帖子列表。用户标识可使用 `uid` 或 `sec_uid`。官方端点页列出 `GET /v1/post/user/{user_id}/posts`，并要求通过 `X-Bodapi-Key` 请求头传入 Bodapi API key。

适合的场景包括为内部内容分析工具定期请求某个创作者的帖子列表，或为研究人员提供按用户查看动态的入口。具体可分析哪些属性，取决于 API 实际返回内容；端点页没有公布帖子对象的业务字段 schema。

## 官方公开的请求参数

| 位置 | 参数 | 必填 | 类型 | 默认值或说明 |
|---|---|---:|---|---|
| Path | `user_id` | 是 | string | 用户 ID，可为 `uid` 或 `sec_uid`。页面同时显示 `208464585232822272` 为 Default 和 Example；由于该参数标为必填，调用时仍应传入目标 ID。 |
| Query | `count` | 否 | integer | Default：`10`；Example：`10`。 |
| Query | `offset` | 否 | integer | Default：`0`；Example：`0`。分页说明见下文。 |
| Query | `region` | 否 | string | Alpha-2 国家代码；Example：`GB`。未列出默认值。 |
| Query | `with_pinned_posts` | 否 | string | Example：`1`。未列出默认值。 |
| Header | `X-Bodapi-Key` | 是 | string | Bodapi API key；页面指向控制台 API keys 管理处创建或查看。 |

产品页说明请求需使用与有效订阅方案关联的 API key。此端点页显示每次调用计 1 credit；套餐和计费信息以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 分页提示

`count` 和 `offset` 分别显示默认值 `10` 和 `0`。端点页的 `offset` 说明称：如果响应中的 `hasMore` 等于 `1`，还会有 `max_cursor` 用于下一组结果。页面没有说明 `max_cursor` 如何映射到下一次请求的 `offset`，也没有公开这些响应值的类型或完整分页 schema。请在[官方 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-user-id-posts)查看参数详情；运行 Playground 需要登录。

## cURL 请求骨架

下例沿用官方端点页公开的 Gateway 地址、请求路径结构和参数示例。它只展示请求形状，不会在此执行；将 `YOUR_TIKTOK_USER_ID_OR_SEC_UID` 替换为目标 ID，并在本机设置自己的 API key 环境变量。

```bash
export BODAPI_KEY='YOUR_API_KEY'
USER_ID='YOUR_TIKTOK_USER_ID_OR_SEC_UID'

curl -X GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-user-id-posts/${USER_ID}?count=10&offset=0&region=GB&with_pinned_posts=1" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

端点的人类可读路径为 `/v1/post/user/{user_id}/posts`。示例中的 Gateway 请求 URL 则按官方文档给出的集成路径书写。示例参数沿用文档中显示的值，不代表页面列出了 `region` 或 `with_pinned_posts` 的默认值。

## 响应信息与字段边界

官方端点页列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。对 `200 OK` 的说明只有“请求成功并返回端点响应 payload”。页面没有提供 JSON 响应样例，也没有列出帖子对象或通用 envelope 的字段 schema。

分页说明中提到响应里的 `hasMore` 和 `max_cursor`，但没有提供这两个值的类型或完整字段定义。因此，除这条分页提示外，帖子业务字段未公开；本页不据此推断作者、文案、链接、时间或互动数等字段。

## 官方链接

- [端点文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-user-id-posts)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询产品或数据需求。

Bodapi 是第三方 API 服务；本文不表示 TikTok 对 Bodapi 或此 API 的认可或背书。
