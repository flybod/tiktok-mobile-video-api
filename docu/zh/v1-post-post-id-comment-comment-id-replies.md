# 查看指定评论的回复：面向 TikTok 视频讨论分析的 Bodapi API

需要把某条视频评论下的回复接入内部讨论分析或客服复盘流程？Bodapi 的 `GET /v1/post/{post_id}/comment/{comment_id}/replies` 用于获取指定视频评论的回复。调用时需要提供视频 ID 和评论 ID；页面还公开了可选的 `count`、`offset` 参数以及 API key 请求头。

## 适用场景与功能范围

例如，运营团队可以把某条公开视频下特定评论的回复查询纳入主题跟踪流程，再由自己的系统整理讨论脉络。该端点的官方描述是“Get comment replies”。具体返回哪些回复字段，公开文档没有列出，不能据此假定会返回作者、时间、文本等字段。

此端点只针对已知的 `post_id` 和 `comment_id`。端点页面没有说明如何发现视频或评论 ID，也没有承诺结果覆盖范围。

## 官方公开的请求信息

| 位置 | 参数 | 必填 | 页面公开的信息 |
|---|---|---:|---|
| HTTP 方法与路径 | `GET /v1/post/{post_id}/comment/{comment_id}/replies` | — | 端点页面列出的路由 |
| 路径 | `post_id` | 是 | `string`；页面示例为 `7241898955607510274` |
| 路径 | `comment_id` | 是 | `string`；页面示例为 `7244985003627741978` |
| 查询 | `count` | 否 | `number`；页面示例为 `10`。页面未声明默认值 |
| 查询 | `offset` | 否 | `number`；页面示例为 `0`。页面未声明默认值 |
| 请求头 | `X-Bodapi-Key` | 是 | `string`；使用 Bodapi 控制台 API keys 中创建或查看的密钥 |

### 分页说明

`offset` 的说明文字提到：当响应中的 `has_more` 等于 `1` 时，还会有用于下一组数据的 `cursor` 值。公开页面没有将 `cursor` 列为查询参数，也没有说明如何把它用于后续请求；页面亦未标注 `count` 或 `offset` 的默认值。应以端点 Playground 当前显示的参数详情为准。

## 调用示例

官方页面的 cURL 示例使用 `https://gateway.bodapi.com`、GET、两个路径 ID、`count` 和 `offset` 查询参数，以及 `X-Bodapi-Key` 请求头。下面保留该公开路由结构，并用占位符替换 ID；`BODAPI_KEY` 应由调用环境提供，不要把真实密钥写进代码或版本库。

```bash
POST_ID="YOUR_POST_ID"
COMMENT_ID="YOUR_COMMENT_ID"
curl --request GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-post-id-comment-comment-id-replies/${POST_ID}/${COMMENT_ID}?count=10&offset=0" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

该示例与官方页面展示的 HTTP 方法、路径参数顺序、查询参数和认证头一致。示例仅做本地 Shell 语法检查；没有发送 API 请求。运行前请在环境中设置 `BODAPI_KEY`，并将两个 ID 占位符替换为实际值。若需确认 Playground 中的当前参数细节，请查看[此端点官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comment-comment-id-replies)。

## 响应信息与未公开字段

端点页面列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。对 `200 OK` 的说明只有“请求成功并返回该端点响应负载”。页面没有公开业务响应 Schema 或响应样例；评论回复对象中的字段及其类型均未公开。分页说明中的 `has_more` 和 `cursor` 只是文字提及，没有完整结构或类型定义。

互动式 Playground 显示需登录后才能发送实时请求并查看响应。因此本文不提供虚构的 JSON 响应，也不把分页说明扩写成未经文档确认的响应结构。

## 官方链接与联系

- [此端点官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comment-comment-id-replies)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [产品定价与计划](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)

如需咨询此端点或集成问题，可通过[官方联系页](https://bodapi.com/contact)联系 Bodapi。

*TikTok 是其各自权利人的商标。Bodapi 与 TikTok 没有在本文中声明任何隶属、赞助或背书关系。*