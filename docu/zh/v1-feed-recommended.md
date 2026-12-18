# 为内容研究工作流接入推荐 Feed：Bodapi `GET /v1/feed/recommended`

当内容研究或社交数据团队需要在流程中纳入推荐 Feed，可先通过 Bodapi 的 TikTok Mobile Video & Social Data API 了解并评估此端点。官方端点页将它归类为 Trending feed，并公开了地区与 Feed 加载模式两个查询项；具体返回的 Feed 业务字段则未在页面上列出。

## 适合的工作场景

例如，内容分析团队可把此端点纳入一个定期研究流程：按指定地区请求推荐 Feed，将实际返回结果交给自身系统进一步处理，并与内部记录或其他数据源进行比对。此处描述的是一种可能的集成方式，不代表端点保证返回某类内容、排序、字段或地区覆盖。

## 官方已公开的请求信息

- **方法与端点路径：** `GET /v1/feed/recommended`。
- **查询参数：**
  - `region`（字符串，可选；默认 `US`；页面示例为 `US`）。
  - `pull_type`（整数，可选；默认 `0`；`0` 表示初始加载、`2` 表示加载更多、`8` 表示重新加载；页面示例为 `0`）。
- **请求头：**
  - `X-Bodapi-Key`（必填；通过 Bodapi 控制台的 API keys 创建或查看）。产品页也说明请求需要关联有效订阅计划的 Bodapi API key。
  - `x-cookie`（字符串，可选；页面说明为 Cookie string）。
  - `x-device`（字符串，可选；页面说明为 Device configuration）。这两个可选头没有展示默认值。
- **路径参数与请求体：**该端点页面未列出路径参数；示例为 GET 查询调用，未展示请求体参数。
- **分页说明：**`pull_type` 描述 Feed 加载动作（初始、加载更多、重新加载），但页面没有公开页码、游标、下一页令牌或其他分页响应字段。不要将它误写为完整的游标分页契约。

## 请求示例骨架

官方页面的 cURL 示例使用相对 URL `/api/tiktok-mobile-video-api/v1/v1-feed-recommended`，没有在示例中给出可直接执行的完整主机名。下面保留页面示例路径及参数，把主机设为需从官方 Playground 确认的环境变量；这不是已验证的生产请求，也没有发出真实密钥或付费调用。

```bash
# 将此变量设置为官方 Playground 显示的 API 主机/基础地址；页面本身未列出完整主机名。
export BODAPI_BASE_URL="<Playground 提供的 API 主机和基础地址>"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-feed-recommended" \
  --data-urlencode "region=US" \
  --data-urlencode "pull_type=0" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

调用前请在本地安全地设置 `BODAPI_KEY`，不要把密钥写入代码仓库、文章或命令历史。官方页面还列有可选的 `x-cookie` 和 `x-device` 头；如需使用或确认完整调用地址，请查看该端点的 Playground。

## 响应与字段边界

端点页列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码；对 `200` 的说明仅为请求成功并返回端点响应负载。页面没有展示可核实的响应 JSON 样例或业务响应 schema，因此**Feed 中的业务字段未公开**。不能据此声称响应必然包含视频链接、作者、播放量、点赞量、时间戳、分页游标或任何其他字段。请以官方 Playground 中实际展示的响应和文档后续更新为准。

## 官方链接与下一步

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-feed-recommended)
- [官方计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询产品问题或适合你需求的集成方式。

*非关联说明：TikTok 是其各自权利人的商标。本页介绍第三方 Bodapi API，不代表 TikTok 官方发布、认可或背书。*
