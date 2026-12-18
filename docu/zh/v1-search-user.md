# 用关键词发现 TikTok 用户：`GET /v1/search/user` 接口指南

需要围绕某个品牌、主题或用户名称开展 TikTok 用户调研？Bodapi 的 TikTok Mobile Video & Social Data API 提供用户文本搜索端点，可按关键词搜索用户，并接受可选的用户名匹配、认证状态和粉丝量区间筛选条件。它可作为研究人员构建候选名单的一个入口；官方页面没有公开返回的用户资料字段，因此请先在 Playground 核实响应是否包含工作流程所需的信息。

## 接口能做什么

该端点用于按文本查询搜索用户。一个具体场景是：市场团队为特定主题建立待进一步核查的用户候选清单，先提交关键词，再按需要限定关键词使用位置、认证资料类型或粉丝数区间。公开文档确认了这些筛选参数，但没有说明搜索排名规则、覆盖范围，也没有公布用户结果包含哪些业务字段；不应把这些能力或字段视为保证。

## 官方公开的请求信息

- **HTTP 方法与路径：** `GET /v1/search/user`
- **查询参数：**
  - `keyword`（字符串，必填）：搜索词。文档同时显示默认值和示例为 `nike`；由于它仍标为必填，调用时请显式提供。
  - `count`（整数，可选，默认 `10`）：页面未进一步说明其含义或取值限制。
  - `offset`（整数，可选，默认 `0`）：页面提到，当响应中的 `hasMore` 参数为 `1` 时，还会有 `cursor` 值用于下一组结果；但该页没有把 `cursor` 列为请求参数，也没有解释它与 `offset` 的关系。请通过 Playground 核实后续页的实际传参方式。
  - `other_pref`（字符串，可选）：可留空或使用 `USERNAME`，表示关键词用于用户名。
  - `profile_type`（字符串，可选）：可留空或使用 `VERIFIED`，表示按认证用户资料类型筛选。
  - `follower_count`（字符串，可选）：可留空或使用以下页面列出的区间代码：`ZERO_TO_ONE_K`（0 至 1 千）、`ONE_K_TO_TEN_K`（1 千至 1 万）、`TEN_K_TO_ONE_H_K`（1 万至 10 万）、`ONE_H_K_PLUS`（10 万以上）。
- **请求头：** `X-Bodapi-Key`（字符串，必填）：Bodapi API 密钥。
- **认证方式：** 通过 `X-Bodapi-Key` 请求头发送 API 密钥。请使用环境变量保存密钥，不要将真实密钥写入代码或分享。
- **页面标示的调用计费：** 1 credit/call。套餐及其余计费规则以官方定价页为准。

## cURL 骨架

官方端点页展示了 cURL 请求及相对路径 `/api/tiktok-mobile-video-api/v1/v1-search-user`。该示例没有给出可直接运行的完整主机地址；而在 shell 中用单引号包住 `$BODAPI_API_KEY` 也不会展开环境变量。下面提供一个不发送请求的可验证调用骨架：请先在官方端点 Playground 确认实际 API 主机地址，将其作为 `BODAPI_BASE_URL`，再运行命令。示例只使用密钥占位环境变量。

```bash
: "${BODAPI_BASE_URL:?请先从官方 Playground 确认并设置 API 主机地址}"
: "${BODAPI_KEY:?请在本地环境中设置 Bodapi API 密钥}"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-search-user" \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'keyword=nike' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

这只是请求格式骨架，不会在此处执行，也不代表对 API 主机地址的确认。若需使用可选筛选条件，可按官方 Playground 展示的格式追加相应查询参数。

## 响应信息与公开限制

该端点页面列出 HTTP 响应代码 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`；其中对 `200` 的说明仅为请求成功并返回端点响应负载。页面没有展示响应样例、响应 schema，或 `data` 内的业务字段。因此，返回的用户条目结构、字段名称和类型均**未公开**，不要据此假定会返回用户名、用户 ID、粉丝数、认证标记或其他特定资料字段。

页面对分页的文字说明提及响应中的 `hasMore` 和 `cursor`，但没有给出它们的完整响应结构，也没有说明如何将 `cursor` 用于下一次请求。请通过下方官方端点页的 Playground 检查实际请求与响应格式。

## 官方链接与下一步

- [接口专属文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-user)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：如需了解数据需求，可联系官方团队。

**非关联说明：** TikTok 是其权利人的商标。本页面介绍的是 Bodapi 提供的第三方 API，不表示与 TikTok 存在合作、认可或官方关联。
