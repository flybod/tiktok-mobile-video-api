# TikTok Mobile Video & Social Data API

Search and integrate TikTok mobile video and social data with Bodapi’s REST API. This repository is a bilingual guide to the API’s 39 documented endpoints, with separate Chinese and English articles for videos, users, music, hashtags, locations, trending feeds, live streams, and search.

- Product: [TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- Plans: [Current plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- Endpoint guides: [Documentation index](docu/README.md)
- Code samples: [Python, Java, and PHP API examples](examples/README.md)
- Contact: [Bodapi](https://bodapi.com/contact)

## What it covers

Use the endpoint guides to assess integration options for content research, creator and account discovery, hashtag or music research, location-based content exploration, and live-stream workflows. The exact data available depends on each endpoint’s documented request and the response returned by the API.

The product page groups the documented API surface into:

- **Videos and comments:** video details, user posts, liked posts, comments, and comment replies.
- **Users and playlists:** user lookups, followers, followings, QR codes, and playlists.
- **Trending, music, and hashtags:** recommended feeds, categories, music, hashtag challenges, stickers, and locations.
- **Search and live:** searches for posts, users, hashtags, music, locations, and live streams, plus live feeds and rankings.

## Practical example: request a live feed

The official [`GET /v1/live/feed` guide](docu/en/v1-live-feed.md) documents an optional `region` query parameter and continuation parameters `max_time` and `draw_room_id`. It shows this gateway route:

```bash
export BODAPI_KEY="YOUR_API_KEY"

curl -G "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

For a later request, the endpoint page says to use `extra.max_time` from a prior response as `max_time`, and the initial feed’s `data[0].id_str` as `draw_room_id`. The public page does not provide a complete response schema, so inspect the Playground response before building a parser. The example uses a placeholder key and makes no API call.

## Authentication and plans

Requests require a Bodapi API key in the `X-Bodapi-Key` header. The key is managed in the Bodapi dashboard and must be associated with an active plan. The official plans page currently lists a 31-day, 100-credit Basic plan and monthly Pro, Ultra, and Mega plans. Check the [plans page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for current prices, credits, and terms before use.

Keep API keys in environment variables or a secrets manager. Do not commit credentials to this repository.

## Browse in either language

- [中文端点文章索引](docu/README.md#中文端点文章)
- [English endpoint guides](docu/README.md#english-endpoint-guides)
- [All Chinese articles](docu/zh/)
- [All English articles](docu/en/)

## Documentation limits

Each article links to its official Bodapi endpoint page. Where a public page does not provide a response schema, the article says so instead of guessing business fields. Some endpoint pages show only a relative route; use that endpoint’s official Playground to confirm the complete host and request format before making a call.

TikTok is a trademark of its respective owner. This repository describes a third-party Bodapi API and does not imply sponsorship, endorsement, or affiliation with TikTok.

---

# TikTok 移动视频与社交数据 API

使用 Bodapi 的 REST API 查询和集成 TikTok 移动端视频与社交数据。本仓库提供 39 个已公开端点的中英双语指南，分别介绍视频、用户、音乐、话题标签、地点、趋势内容、直播和搜索功能。

- 产品页：[TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- 计划与价格：[查看官方计划](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- 端点指南：[双语文档索引](docu/README.md)
- 调用示例：[Python、Java 和 PHP API 示例](examples/README.md)
- 联系方式：[联系 Bodapi](https://bodapi.com/contact)

## 适用场景

你可以依据各端点文档，评估内容研究、创作者与账号发现、话题或音乐研究、地点内容探索以及直播工作流的集成方式。具体可用数据取决于端点文档和 API 实际返回内容。

产品页将接口分为以下几类：

- **视频与评论：** 视频详情、用户发布内容、喜欢的视频、评论和评论回复。
- **用户与播放列表：** 用户查询、关注者、关注列表、二维码和播放列表。
- **趋势、音乐与话题：** 推荐 Feed、分类、音乐、话题挑战、贴纸特效和地点。
- **搜索与直播：** 搜索视频、用户、话题、音乐、地点和直播，并读取直播 Feed 与排行榜。

## 实用示例：请求直播 Feed

官方 [`GET /v1/live/feed` 指南](docu/zh/v1-live-feed.md)记录了可选的 `region` 查询参数，以及用于继续查询的 `max_time` 和 `draw_room_id`。页面展示的网关地址如下：

```bash
export BODAPI_KEY="YOUR_API_KEY"

curl -G "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

后续请求可按端点页说明，将上次响应中的 `extra.max_time` 作为 `max_time`，并将初次 Feed 中的 `data[0].id_str` 作为 `draw_room_id`。公开页面没有完整响应 schema，因此在编写解析逻辑前，请先查看 Playground 的响应。示例使用占位密钥，不会发起 API 请求。

## 认证与计划

请求需在 `X-Bodapi-Key` 请求头中提供 Bodapi API 密钥。密钥在 Bodapi 控制台管理，并须关联有效计划。官方计划页当前列出有效期 31 天、含 100 credits 的 Basic 计划，以及按月计费的 Pro、Ultra 和 Mega 计划。使用前请在[官方计划页面](https://bodapi.com/apis/tiktok-mobile-video-api/plans)确认最新价格、额度和条款。

请将 API 密钥保存在环境变量或密钥管理器中，不要提交到此仓库。

## 按语言浏览

- [中文端点文章索引](docu/README.md#中文端点文章)
- [English endpoint guides](docu/README.md#english-endpoint-guides)
- [全部中文文章](docu/zh/)
- [全部英文文章](docu/en/)

## 文档说明

每篇文章均链接到对应的 Bodapi 官方端点页。若公开页面没有提供响应 schema，文章会明确说明，不会猜测业务字段。部分端点页面只展示相对路径；调用前请在对应官方 Playground 确认完整主机名和请求格式。

TikTok 为其所有者的商标。本仓库介绍的是 Bodapi 提供的第三方 API，不表示与 TikTok 存在赞助、背书或隶属关系。
