# 用 TikTok 用户名查找用户标识：Bodapi 端点指南

Bodapi 的 `GET /v1/user/username/{username}` 端点按用户名获取用户标识。它适合用作账号数据工作流的起点，例如运营团队把合作候选人的用户名转换为后续内部流程可用的标识，再由团队自己的系统管理候选记录。

该端点页面将功能描述为“Get user identifiers by username”。公开说明没有列出返回标识的具体字段，因此在设计集成前，应先查看官方 Playground 中可见的参数和响应详情。

## 官方公开的请求信息

| 项目 | 位置 | 必填 | 页面明确展示的信息 |
| --- | --- | --- | --- |
| `username` | 路径参数 | 是 | 类型为字符串；页面显示默认值和示例均为 `nike`。即使展示默认值，该参数仍标为必填。 |
| `X-Bodapi-Key` | 请求头 | 是 | Bodapi API key；产品页说明请求须使用关联有效订阅计划的 key。 |

官方页面没有列出查询参数、请求体参数或分页参数。Playground 说明路径参数按顺序追加到路径，并按单个路径段进行 URL 编码。

## 调用示例

下例沿用官方页面展示的网关主机、路由结构和 `nike` 示例值。将 API key 保存在本地环境变量 `BODAPI_KEY` 中；示例使用占位环境变量，不含真实密钥。命令格式与官方 cURL 示例一致，但本文未发送请求。

```bash
curl -X GET 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-user-username-username/nike' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

页面要求通过 `X-Bodapi-Key` 传递 key。端点页面标注每次调用消耗 1 credit；请在[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)查看当前计划和额度信息。

## 响应说明与字段边界

端点文档列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。对 `200 OK` 的解释仅为请求成功并返回端点响应载荷。

该页面没有提供成功响应样例或响应 schema，也没有公开业务字段清单。端点名称和说明提到用户标识，但具体字段名、结构及其他业务数据均未公开；本文不推断任何 JSON 字段或 envelope。需要确认实际返回内容时，请登录后查看端点 [Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-username-username)。

## 产品与联系

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [该产品的官方计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询产品适用性或数据需求。

TikTok 是其权利人的商标。本页介绍的 Bodapi 服务与 TikTok 无关联，也未获 TikTok 背书。
