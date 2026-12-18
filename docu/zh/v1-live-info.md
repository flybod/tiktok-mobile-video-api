# 通过直播间与用户 ID 查询直播信息：TikTok Mobile Video API 的 `/v1/live/info`

当运营或数据团队需要围绕一个已知直播间和对应用户标识开展核查时，先有一个可复用的查询入口会更方便。Bodapi 的 TikTok Mobile Video & Social Data API 文档将 `GET /v1/live/info` 列为直播接口；该端点要求同时提供直播间 ID 与用户 ID。官方页面没有公开返回对象的业务字段，因此本文只描述已核实的调用契约，不推测接口会返回哪些直播属性。

## 适用场景

例如，团队在内部工作流中已掌握某直播间的 `room_id` 和关联账号的 `user_id`，希望通过一个 REST 请求查询该直播间相关信息，并在查看实际响应后决定如何接入后续记录或审核流程。此例仅说明集成方式：官方端点页没有承诺具体响应字段、数据覆盖范围或直播状态判断能力。

## 官方端点与公开请求项

- **方法与文档路由：** `GET /v1/live/info`
- **查询参数：** `room_id`（必填，字符串；用户直播间 ID；文档说明可从用户信息响应中获取）；`user_id`（必填，字符串；用户数字 ID；文档说明可从用户信息响应中获取）。
- **请求头：** `X-Bodapi-Key`（必填，字符串；在控制台的 API keys 页面创建或查看）。产品页也说明请求需使用与有效订阅计划关联的 Bodapi API 密钥。
- **路径参数、默认值、请求体：** 此端点页没有列出路径参数、默认值或请求体。
- **分页：** 页面没有列出分页参数或分页说明；不要假定存在某种游标或页码格式。

官方页面的请求示例给出相对请求路径 `/api/tiktok-mobile-video-api/v1/v1-live-info`，并包含上述两个查询参数和认证头；页面未显示该请求路径对应的主机名。以下是可执行结构的 cURL 骨架：请先从 Bodapi 控制台或该端点 Playground 确认并设置 API 主机地址，再在本地设置其余占位环境变量。示例没有使用真实凭据，也没有发送请求。

```bash
export BODAPI_API_BASE_URL="<从控制台或 Playground 确认的 API 主机地址>"
export BODAPI_KEY="<你的 API key>"
export ROOM_ID="<直播间 ID>"
export USER_ID="<用户数字 ID>"

curl --get "${BODAPI_API_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-live-info" \
  --data-urlencode "room_id=${ROOM_ID}" \
  --data-urlencode "user_id=${USER_ID}" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

此骨架按官方请求示例中的相对路径、必填参数名称和认证头组织；由于文档未给出主机名，`BODAPI_API_BASE_URL` 必须以控制台或 Playground 展示的信息为准。页面列出的可能响应状态码为 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`；其中 `200` 的说明仅为请求成功并返回端点响应载荷。这里不对其他状态码含义作额外推断。

## 响应信息与公开边界

端点页没有展示可读取的响应样例或业务字段 schema；Playground 的响应区域显示为加载状态。因而，**响应载荷中的业务字段未公开**，不能据此声称响应一定含有直播状态、标题、观看人数、主播资料或其他字段。集成时应先在官方 Playground 查看当前参数详情和实际可见的响应信息，再依据经确认的载荷编写解析逻辑。

端点页当前显示此接口费用为 **1 credit/call**。套餐、额度及当前计费信息请以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 官方链接

- [查看 `/v1/live/info` 官方端点文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-info)
- [查看 TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [查看官方套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi 咨询](https://bodapi.com/contact)

如需确认 API 主机地址、参数细节或讨论适合自身流程的集成方式，请通过[联系页面](https://bodapi.com/contact)与 Bodapi 沟通；具体可用范围以官方说明和账户计划为准。

*非关联说明：TikTok 名称仅用于识别相关数据 API 场景。本文不表示 Bodapi 与 TikTok 存在授权、合作或背书关系。*
