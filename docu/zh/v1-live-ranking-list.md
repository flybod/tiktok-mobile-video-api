# 获取 TikTok 直播排行列表：按直播间与用户标识查询

Bodapi 的 `GET /v1/live/ranking/list` 用于获取可用的直播排行列表。团队可将它作为直播数据调研流程的一个查询步骤，再结合实际返回内容决定后续分析；官方文档没有公布排行条目的字段，因此不应预设响应包含名次、主播资料或统计指标。

## 端点与请求参数

- 方法与路径：`GET /v1/live/ranking/list`
- `room_id`：必填查询参数，字符串类型。文档说明这是用户直播间 ID，可从用户信息响应中获取。页面示例值为 `7300624451387869995`。
- `user_id`：必填查询参数，字符串类型。文档说明这是用户数字 ID，可从用户信息响应中获取。页面示例值为 `7283609883211334699`。
- `X-Bodapi-Key`：必填请求头。使用 Bodapi API key；产品页说明请求需要与有效订阅计划关联的密钥。
- 路径参数：无。
- 可选参数或默认值：页面未列出。
- 分页：页面未公布分页参数或分页行为。

官方端点页标注每次调用消耗 1 credit。credit 额度和计划信息请以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 请求示例

官方示例给出相对请求路径 `/api/tiktok-mobile-video-api/v1/v1-live-ranking-list`，没有在代码块中提供完整主机名。下面保留官方示例中的请求路径，并将主机设为占位环境变量。先从[官方 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking-list)确认完整请求地址，再设置 `BODAPI_BASE_URL`。此示例仅检查了 shell 语法，没有发起请求。

```bash
curl --get "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-live-ranking-list" \
  --data-urlencode "room_id=7300624451387869995" \
  --data-urlencode "user_id=7283609883211334699" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

密钥通过环境变量 `BODAPI_KEY` 提供。官方示例使用单引号包住 `$BODAPI_API_KEY`，在 shell 中会将它作为字面文本；上面的双引号写法可让 shell 展开环境变量。不要将真实密钥写进代码仓库。

## 响应信息与字段限制

端点页列出了 `200` 成功状态，并解释为请求成功且返回端点响应 payload。公开页面没有响应样例或字段 schema，也没有说明通用 envelope。因此，排行列表的业务字段、字段类型、排序规则和空结果格式均未公开。应先在 Playground 查看当前请求详情和响应，再据实际响应设计解析逻辑。

页面还列出 `401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码，但未在该端点页面逐项说明其响应体结构。

## 页面与联系

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking-list)
- [官方计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询产品或接入问题。

Bodapi 是第三方 API 服务。本页不表示 Bodapi 与 TikTok 存在官方关联或背书关系。