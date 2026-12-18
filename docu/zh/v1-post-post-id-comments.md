# 看懂视频评论分页：Bodapi TikTok 评论端点的接入说明

围绕一条视频开展内容研究或客户服务复盘时，团队可能需要把评论查询纳入自己的工作流。Bodapi 将 `GET /v1/post/{post_id}/comments` 描述为按视频 ID 获取评论的端点；但公开页面没有列明单条评论的业务字段，因此在规划界面、分析指标或数据契约前，应先通过官方 Playground 核实实际返回内容。

## 端点与认证

- **HTTP 方法与路径：** `GET /v1/post/{post_id}/comments`
- **必填路径参数：** `post_id`（字符串）
- **认证：** 必须在请求头中提供 `X-Bodapi-Key`；产品页说明请求需要与有效订阅计划关联的 Bodapi API key。
- **请求体：** 公开端点页面没有列出请求体参数；此处示例为 GET 查询请求，不发送请求体。

| 位置 | 参数 | 必填 | 页面列出的类型、默认值与说明 |
|---|---|---:|---|
| Path | `post_id` | 是 | `string`；页面示例值 `6977747303692078337`。 |
| Query | `count` | 否 | `integer`；默认值 `10`，示例值 `10`。 |
| Query | `offset` | 否 | `integer`；默认值 `0`。文档提示：若响应中 `hasMore` 等于 `1`，还会有供下一组结果使用的 `cursor` 值；页面没有说明如何把该值用于后续请求。 |
| Query | `region` | 否 | `string`；默认值 `GB`；说明为 Alpha-2 国家代码，示例值 `GB`。 |
| Header | `X-Bodapi-Key` | 是 | `string`；页面提示在控制台的 API keys 中创建或查看。 |

## 安全的请求骨架

端点页给出的 Shell 示例使用单引号包住含 API key 变量的请求头；在常见 POSIX Shell 中，单引号会阻止 `$BODAPI_API_KEY` 展开。下面保留官方示例的 gateway URL 与参数形式，并改用双引号让环境变量展开。这里只是语法与文档格式核对，没有执行调用，也没有使用真实密钥；请先在本地安全设置环境变量，再自行决定是否发送请求。

```bash
export BODAPI_KEY='YOUR_API_KEY'

curl --get 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-post-id-comments/6977747303692078337' \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'region=GB' \
  --header "X-Bodapi-Key: $BODAPI_KEY"
```

若官方端点页没有展示某个参数的完整取值规则或下一页调用方式，请在 [官方端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comments) 查看页面当前提供的参数详情；登录后方可运行 Playground 请求。不要把密钥提交到代码仓库或公开日志。

## 响应公开范围与分页提示

端点页列出 `200`（OK）及若干其他 HTTP 状态码；`200` 的说明仅为请求成功并返回端点响应载荷。页面没有发布该端点的完整响应 schema 或业务响应样例，**评论对象的字段、数据类型、字段含义以及其他业务数据均未公开**，因此本文不推测评论文本、用户资料、时间戳或计数等字段。

分页方面，页面仅在 `offset` 的说明中提到响应可能包含 `hasMore`，并在 `hasMore = 1` 时还会有用于下一组结果的 `cursor`。这只是文档中的分页提示，并非完整响应 schema；页面也未明确 `cursor` 是否、以及如何作为请求参数传回。公开列出的 query 参数仍只有 `count`、`offset`、`region`。集成时请以端点页和 Playground 显示的最新信息为准。

## 官方链接

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comments)
- [产品定价页面](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact) — 可前往官方联系页咨询。

*非关联说明：TikTok 是其各自权利人的商标。本说明介绍第三方 Bodapi API 文档，不代表 TikTok 官方背书或关联。*