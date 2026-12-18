# 为指定 TikTok 用户查询二维码：从明确的用户标识开始

当运营或内部工具需要按用户标识查询账号二维码时，Bodapi 的 `GET /v1/user/{user_id}/qr_code` 提供了一个对应的 API 入口。调用前可先在 Playground 核对可用参数和返回内容，再决定如何接入现有流程。

## 这个端点做什么

此端点以用户标识为路径参数，面向指定用户的二维码查询。Bodapi 产品页将用户二维码列为该产品的用户相关能力之一。

一个实际评估场景是：账号运营团队希望把“按用户标识查询二维码”作为内部账号资料流程的一步。团队可先查看 Playground 返回内容，再判断它是否适合现有的账号档案或分享界面。官方端点页没有公开二维码的具体业务字段或数据格式。

## 官方公开的请求信息

| 项目 | 官方文档所示内容 |
| --- | --- |
| 方法与路径 | `GET /v1/user/{user_id}/qr_code` |
| 路径参数 | `user_id`：必填，字符串；用户 ID 可以是 `uid` 或 `sec_uid`。页面显示的示例值和默认值均为 `6784563164518679557`。 |
| 查询参数 | 端点页未展示查询参数。 |
| 请求头 | `X-Bodapi-Key`：必填；需在控制台创建或查看 API key。产品页说明请求需使用与有效订阅计划关联的 Bodapi API key。 |
| 分页 | 端点页未展示分页参数或分页机制。 |

端点文档的请求示例采用相对路径，并未标出实际 API 主机地址。以下是依照已公开方法、路径和认证头写出的调用骨架；请在官方 Playground 中确认完整调用地址及参数后再替换 `<API_BASE_URL>` 和 `<user_id>`。此示例仅使用环境变量占位符，不会发起请求。

```bash
curl -X GET '<API_BASE_URL>/v1/user/<user_id>/qr_code' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

示例遵循官方页面显示的 `GET` 方法、用户 ID 路径参数和 `X-Bodapi-Key` 请求头。由于页面没有给出 API 主机地址，这里不能据此构造可直接执行的完整 URL。请勿把示例中的占位符当作真实主机或用户标识。

## 响应说明与字段限制

官方页面列出 `200 OK`，说明请求成功并返回该端点的响应载荷。该端点页面没有展示响应架构或 JSON 响应样例，因此二维码相关业务字段、字段类型、二维码的编码或呈现形式，以及错误响应体均未公开。不要根据其他端点推断这些内容；请以 Playground 的实际展示为准。

## 文档与后续联系

- [查看此二维码端点的官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-qr-code)
- [查看 TikTok 移动视频与社交数据 API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [查看 Bodapi 定价页面](https://bodapi.com/pricing)
- [联系 Bodapi 团队](https://bodapi.com/contact)：咨询接入或数据需求。

注：Bodapi 是第三方服务。本页仅描述 Bodapi 文档中列出的 API；不表示 TikTok 对 Bodapi 或此服务的认可或关联。
