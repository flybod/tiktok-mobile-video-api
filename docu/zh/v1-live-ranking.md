# 用直播排名信息完善你的直播运营观察

Bodapi TikTok Mobile Video & Social Data API 的 `GET /v1/live/ranking` 端点用于获取直播排名信息。运营团队可以围绕目标直播间安排定期查询，并把实际返回内容接入内部观察流程。官方页面没有公开排名响应的业务字段，因此应先在 Playground 查看真实响应，再确定要记录的指标。

## 端点与请求参数

- **方法与路径：** `GET /v1/live/ranking`
- **查询参数：** `room_id`、`user_id`、`rank_type`，三项均为必填字符串。页面没有标出可选参数或默认值。
- `room_id` 是用户直播间 ID；官方说明可从用户信息响应中获取。
- `user_id` 是用户数字 ID；官方说明可从用户信息响应中获取。
- `rank_type` 是排名类型；官方说明可从 [`/v1/live/ranking/list` 文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking-list) 的响应中获取。
- **认证请求头：** `X-Bodapi-Key`，必填；在 Bodapi 控制台创建或查看 API key。
- **分页：** 此端点页面没有列出分页参数或分页规则。

## 调用示例

官方端点页的示例将请求发送至相对路径 `/api/tiktok-mobile-video-api/v1/v1-live-ranking`，并使用 `X-Bodapi-Key` 请求头。页面未在示例中给出可直接复制的主机名；以下保留主机占位符，实际调用前请从官方 Playground 确认 API 主机与完整请求地址。示例沿用文档所列参数值，不会在此处发起请求。

```bash
export BODAPI_BASE_URL="<Playground 显示的 API 主机>"
export BODAPI_KEY="<你的 API key>"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-live-ranking" \
  --data-urlencode "room_id=7300624451387869995" \
  --data-urlencode "user_id=7283609883211334699" \
  --data-urlencode "rank_type=8" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

这段命令对应官方示例的查询项和认证头。请在 [端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking) 中确认主机地址及当前参数详情。该端点页标示每次调用消耗 1 credit；套餐及额度请以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 已公开的响应信息

端点页列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。对 `200` 的说明只有请求成功并返回端点响应载荷。页面没有展示响应样例或业务响应 schema，排名结果中的字段未公开；不要预设名次、积分、用户信息或其他属性一定存在。可先用 Playground 检查实际载荷，再设计解析和存储逻辑。

## 官方链接

- [产品页：TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点文档与 Playground：GET /v1/live/ranking](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking)
- [套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询数据需求或集成问题。

本 API 由 Bodapi 提供，与 TikTok 无关联，也不表示获得 TikTok 背书。TikTok 名称及相关商标归其各自权利人所有。
