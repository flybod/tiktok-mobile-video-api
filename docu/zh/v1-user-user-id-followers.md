# 用账号关注者数据支持 TikTok 创作者研究：Bodapi followers 端点

研究创作者受众、整理合作候选账号或搭建内部社群分析流程时，团队可能需要按用户标识请求关注者数据。Bodapi 的 `GET /v1/user/{user_id}/followers` 页面将此端点描述为“User followers”，并提供按数量、偏移量及 ID-only 模式构造请求的参数。

该说明只对应此端点的[官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followers)，不据其他接口推断响应字段。

## 端点能做什么

请求路径中的 `user_id` 可以是用户 `uid` 或 `sec_uid`。可选的 `count` 与 `offset` 用于请求参数；`ids_only` 用于选择仅返回关注者 ID，或请求完整信息。对于做创作者研究的团队，这些选项可用于设计按批次处理的工作流，或先收集标识再决定后续核验方式。具体返回字段取决于页面未公开的响应内容，不能仅凭“完整信息”一词推定字段清单。

## 官方公开的请求参数

| 位置 | 参数 | 必填 | 默认值 | 页面说明 |
|---|---|---:|---:|---|
| Path | `user_id`（string） | 是 | `6784563164518679557` | 用户 ID，可为 `uid` 或 `sec_uid`。页面同时将该值列为默认值和示例值。 |
| Query | `count`（integer） | 否 | `10` | 请求参数示例为 `10`。 |
| Query | `offset`（integer） | 否 | `0` | 页面说明：若响应中的 `has_more` 为 `1`，下一次请求还会有 `min_time` 值。 |
| Query | `ids_only`（number） | 否 | 未展示 | `1` 时仅返回关注者 ID；否则返回完整信息。页面示例值为 `0`。 |
| Header | `X-Bodapi-Key`（string） | 是 | 未展示 | Bodapi API key；页面指引在 dashboard 的 API keys 下创建或查看。 |

认证使用必填请求头 `X-Bodapi-Key`。产品页也说明请求需要与有效订阅计划关联的 Bodapi API key。此端点页面显示价格为每次调用 1 credit；计划和价格详情见[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)。

## 请求示例骨架

官方示例给出了相对路径 `/api/tiktok-mobile-video-api/v1/v1-user-user-id-followers/{user_id}`，但没有展示可直接使用的完整主机名。以下骨架保留官方路径形式；先从此端点的 Playground 确认并填写实际 API base URL，再替换用户标识。它只展示请求结构，不会发起请求。

```bash
export BODAPI_BASE_URL='https://<Playground 中显示的 API 主机名>'
export BODAPI_KEY='<你的 Bodapi API key>'
export USER_ID='<uid 或 sec_uid>'

curl -G "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-user-user-id-followers/$USER_ID" \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'ids_only=0' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

这是根据官方列出的路径、查询参数和 header 整理的可验证调用骨架，不包含真实主机或密钥。官方页面上的 cURL 片段将路径写成相对路径，且用单引号包住 `$BODAPI_API_KEY`；单独复制时既没有主机名，也不会在 shell 中展开该密钥变量。请在[官方端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followers)核对实际调用地址和参数后再自行测试。本说明未执行付费或带密钥请求。

## 分页与响应信息

`offset` 的默认值为 `0`。端点页提到，当响应中的 `has_more` 等于 `1` 时，还会有用于下一次请求的 `min_time` 值；但 `min_time` 并未列在该页面的查询参数表中。页面没有展示下一页请求的完整样例，因此应在 Playground 中核对实际参数传递方式。

官方页面列出的 HTTP 响应码为 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`。它对 `200` 的描述只有请求成功并返回端点响应 payload。该端点页没有公开 followers 的响应 schema、JSON 样例、通用 envelope 或具体业务字段。页面只公开了 `ids_only` 的输出模式说明；除“关注者 ID”这一模式提示外，关注者对象的字段未公开。

## 官方链接

- [此端点的官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followers)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询产品或集成问题。

本文章为独立的技术说明。TikTok 名称及相关商标归其各自权利人所有；本文与 TikTok 无关联，也未获其背书。
