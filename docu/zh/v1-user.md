# 按多种账号标识查询 TikTok 用户信息：Bodapi `GET /v1/user/`

如果你的团队需要把已知的用户标识接入内容研究或账号资料整理流程，Bodapi 的 TikTok Mobile Video & Social Data API 提供了一个按不同标识查询用户信息的端点。官方端点页列出 `user_id`、`username` 和 `sec_user_id` 三种可选查询参数。

## 适用场景

例如，研究人员可以把已有的用户名或用户标识作为查询输入，尝试获取该端点提供的用户信息，再由自己的系统处理后续整理工作。官方页面没有公开返回信息的业务字段，因此不要预设响应中一定包含头像、简介、粉丝数或其他特定字段。

## 官方文档确认的请求

| 项目 | 页面记录 |
| --- | --- |
| 方法和端点 | `GET /v1/user/` |
| 路径参数 | 页面未列出 |
| 查询参数 | `user_id`（string，可选）；`username`（string，可选）；`sec_user_id`（string，可选） |
| 请求头 | `X-Bodapi-Key`（string，必填；在控制台的 API keys 中创建或查看） |
| 默认值 | 页面未展示 |
| 分页 | 页面未列出分页参数或分页说明 |
| 鉴权 | 使用 `X-Bodapi-Key` 请求头传入 Bodapi API key。产品页说明请求需要关联有效订阅计划的有效密钥。 |

三个查询字段在端点页均标为可选。页面没有说明它们能否组合使用，也没有注明至少需要提供其中一个。请在官方 Playground 中确认所需参数后再接入。

## 调用示例骨架

官方文档中的 cURL 示例使用相对路径 `/api/tiktok-mobile-video-api/v1/v1-user`，没有显示完整 API 主机名。下面保留该路径，并将主机名和用户名作为环境变量占位符。请先在 Playground 查看实际请求地址与参数要求；不要把密钥写入源码或提交到版本库。

```bash
: "${BODAPI_BASE_URL:?请设置 Playground 显示的 API 主机名}"
: "${BODAPI_KEY:?请设置 Bodapi API key}"
: "${TIKTOK_USERNAME:?请设置待查询的用户名}"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-user" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}" \
  --data-urlencode "username=${TIKTOK_USERNAME}"
```

文档还列出了 `user_id` 和 `sec_user_id` 两个可选查询项。示例只展示一种输入方式，不代表官方已说明参数组合规则。端点页展示了 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码；其中 `200` 的说明为请求成功并返回端点响应载荷。

## 响应信息与字段边界

该端点的公开页面没有提供响应 JSON 样例或业务响应 schema。页面只说明成功请求会返回该端点的响应载荷，没有列出 `data` 等 envelope 结构，也没有公布载荷中的业务字段。因此这里不推测响应字段或数据类型。请以官方 Playground 的实际展示为准。

## 官方入口

- [产品页：TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点文档：GET /v1/user/](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user)
- [套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)

可通过[联系页面](https://bodapi.com/contact)询问本端点适用的查询参数或集成事项。费用与计划规则请查看[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)。

*本页面为独立的 API 使用介绍。TikTok 名称及相关商标归其各自权利人所有；本文与 TikTok 无关联，也未获其背书。*
