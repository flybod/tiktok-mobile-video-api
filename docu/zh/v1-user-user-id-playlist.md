# 用一个接口查询 TikTok 用户播放列表

`GET /v1/user/{user_id}/playlist` 用于获取用户播放列表。它适合接入创作者研究工具或内容运营流程：输入一个账号标识，发起查询，再把返回内容交由下游流程处理。官方文档没有公开播放列表对象的字段，因此在确认实际响应前，不应假定返回内容包含哪些列表信息。

## 端点与请求方式

- **方法与路径：** `GET /v1/user/{user_id}/playlist`
- **路径参数：** `user_id`，必填字符串。官方说明可使用 `uid` 或 `sec_uid`。页面同时列出默认值 `6784563164518679557` 和示例值 `6896921279983977474`。
- **查询参数：** `offset`，可选整数，默认值 `0`；示例值为 `0`。
- **请求头：** `X-Bodapi-Key`，必填。页面说明在控制台的 API keys 中创建或查看密钥。
- **认证：** 使用 Bodapi API key 请求头。产品页说明请求需要关联有效订阅计划的密钥。

官方端点页的请求示例使用相对路由 `/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist/{user_id}`。下面保留这个文档展示的路由形式，并使用环境变量传入 API key。请将 `BODAPI_BASE_URL` 设置为该端点 Playground 中显示的 API 服务地址；官方页展示的是相对路由，没有在示例中写出完整服务地址。

```bash
curl -X GET "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist/6896921279983977474?offset=0" -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

此示例只展示请求格式，不会执行请求。代码使用官方页面展示的示例用户 ID 和 `offset=0`，不包含真实密钥。请先在官方文档的 Playground 核对当前服务地址和参数详情，再通过自己的环境变量运行。

## 分页说明与响应边界

端点页的 `offset` 说明提到：当响应中的 `has_more` 参数为 `1` 时，后续请求还会有 `min_time` 值。但 `min_time` 没有列在该页面的查询参数清单中；页面也没有说明它的类型、传递位置或具体分页规则。实现翻页前，请在 Playground 核对相关参数。

公开页面只说明 `200 OK` 表示请求成功并返回端点响应。页面没有展示响应样例或业务响应 schema，因此播放列表数据的字段尚未公开。页面列出的其他状态码为 `401`、`402`、`403`、`422`、`423`、`429` 和 `502`，但没有逐项提供响应体定义。端点页标示每次调用消耗 1 credit；具体计划与账单以[定价页面](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 查看文档与联系 Bodapi

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist)
- [定价与计划](https://bodapi.com/apis/tiktok-mobile-video-api/plans)

需要确认参数或咨询数据需求，可通过[Bodapi 联系页面](https://bodapi.com/contact)联系团队。

*TikTok 是其权利人的商标。本文为独立介绍，与 TikTok 无关联，也未获其背书。*
