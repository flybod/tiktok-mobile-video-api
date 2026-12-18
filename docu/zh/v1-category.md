# 从趋势分类开始探索 TikTok 内容：`GET /v1/category` 端点指南

当内容研究或商品团队需要一个趋势探索的起点时，分类列表可以帮助他们组织后续的观察流程。Bodapi 的 TikTok Mobile Video & Social Data API 将此端点描述为“Trending categories list”（趋势分类列表）。本文只介绍这个端点页面明确公开的内容，不推断分类的业务字段、覆盖范围或排序规则。

## 这个端点适合什么场景？

例如，内容策略团队可以把获取分类列表作为趋势研究流程的入口，再根据实际返回内容决定后续分析方向。公开页面确认此端点用于趋势分类列表；它没有说明每个分类会提供哪些详细属性，也没有承诺具体的地域覆盖、趋势计算方式或更新时间，因此应先在官方 Playground 查看实际请求与响应，再规划依赖字段的工作流。

## 已公开的请求信息

| 项目 | 页面明确记录 |
|---|---|
| 方法与路径 | `GET /v1/category` |
| 路径参数 | 未列出 |
| Query：`count` | 整数；可选；默认 `10`；示例 `10` |
| Query：`offset` | 整数；可选；默认 `0`；示例 `0` |
| Query：`region` | 字符串；可选；默认 `US`；示例 `US` |
| Header：`X-Bodapi-Key` | 字符串；必填。页面说明可在控制台的 API keys 中创建或查看密钥 |
| 请求体 | 页面没有列出请求体参数 |

认证方式是通过 `X-Bodapi-Key` 请求头提供 Bodapi API key。产品页也说明请求需要与有效订阅计划关联的有效 Bodapi API key。

### 分页说明

端点页对 `offset` 的说明是：若响应中的 `hasMore` 等于 `1`，则还有一个用于下一组数据的 `cursor` 值。页面没有定义可传入的 `cursor` 请求参数，也没有进一步说明如何使用该值；因此不要仅凭这句说明推断下一页请求格式。请在 Playground 核实分页细节。

## 调用示例

官方端点页给出的 cURL 示例包含相对请求路径 `/api/tiktok-mobile-video-api/v1/v1-category`、`count=10`、`offset=0`、`region=US`，以及 `X-Bodapi-Key` 请求头；示例没有包含主机名。下面保留该页面展示的请求路径，并将主机和密钥设为环境变量占位符。请先从 Bodapi 控制台或该端点的 Playground 确认实际 API 主机，再执行；不要把占位符替换成真实密钥后公开分享。

```bash
export BODAPI_BASE_URL="<从 Bodapi 文档或 Playground 确认的 API 主机>"
export BODAPI_KEY="<你的 Bodapi API key>"

curl -X GET "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-category?count=10&offset=0&region=US" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

这是按文档示例整理的调用骨架，不是已执行的线上请求；本指南未使用真实密钥，也未发起可能计费的 API 调用。若主机、路由前缀或参数需要调整，以官方 Playground 显示的可运行请求为准。

## 页面公开的响应信息与限制

官方端点页列出 HTTP 响应码 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`。对 `200 OK` 的说明仅为请求成功并返回该端点响应载荷。页面没有提供响应示例或响应 schema，因此分类对象的名称、标识符以及其他业务字段均未公开，不能据此声称响应包含这些字段。

分页说明中只提到了响应里的 `hasMore` 和用于下一组数据的 `cursor` 值；这不是完整响应结构，也没有定义 `cursor` 的请求用法。请以端点页面和 Playground 实际显示的响应为准。

## 官方链接与下一步

- [产品页：TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档：GET /v1/category](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-category)
- [计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)（端点页当前显示 `1 credit/call`；请查看官方页面确认适用计划与最新条款）
- [联系 Bodapi](https://bodapi.com/contact)：可就产品问题或数据需求联系官方团队

本文仅讨论 Bodapi 页面公开的 API 信息。TikTok 是其各自权利人的商标；本文与 TikTok 没有关联，也不代表 TikTok 背书。
