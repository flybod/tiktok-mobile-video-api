# 用已知音乐编号查询音乐信息：TikTok Mobile Video API 端点指南

当内容研究或数据运营团队已经掌握一条音乐编号时，可以用此端点请求对应的音乐信息。官方将其描述为“Music information by ID”。文档没有公开音乐信息的具体字段，因此整合前应先在 Playground 查看实际返回内容。

## 适合的业务场景

例如，研究人员在内部趋势表中记录了一个音乐编号，希望进一步查阅该编号关联的信息。可以将音乐编号传给此接口，再由团队检查返回内容是否满足自己的目录或研究流程。该接口页面没有列出返回字段，不能预先假定会包含标题、作者、使用量或其他具体属性。

## 官方公开的请求信息

| 项目 | 官方文档记录 |
| --- | --- |
| 方法与路径 | `GET /v1/music/{music_id}` |
| 路径参数 | `music_id`：必填，字符串；文档记录的默认值和示例值均为 `6928004115846924290` |
| 查询参数 | 页面未列出 |
| 请求头与认证 | `X-Bodapi-Key`：必填；使用 Bodapi API key，官方说明可在控制台的 API keys 页面创建或查看 |
| 请求体 | 页面未列出 |
| 分页 | 页面未列出分页参数或分页说明 |

官方示例使用相对路径 `/api/tiktok-mobile-video-api/v1/v1-music-music-id/6928004115846924290`，没有包含可直接请求的主机名。因此下面是可核对的调用骨架，不是可原样运行的完整网址。将 `BODAPI_BASE_URL` 设置为端点 Playground 显示的 API 主机地址，并使用自己的音乐编号；密钥通过环境变量传入。

```sh
curl --request GET \
  "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-music-music-id/6928004115846924290" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

示例编号来自官方文档，实际调用应替换为目标 `music_id`。请求头名称按官方页面写为 `X-Bodapi-Key`。不要把真实密钥写入脚本或文章。

## 响应信息与字段边界

端点页面列出响应状态码 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`。其中对 `200 OK` 的说明只有“请求成功并返回端点响应负载”。页面没有给出响应 JSON 示例或业务响应 Schema，也没有公开 `data` 内部的字段名称和类型。

因此，集成时应以 Playground 的实际响应为准，再决定如何映射字段。本文不推断任何音乐元数据，也不推断分页结构。

## 官方页面与联系

- [查看此端点的官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-music-music-id)
- [查看 TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [查看官方方案与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi 咨询](https://bodapi.com/contact)：官方联系页提供表单及 `support@bodapi.com` 邮箱。

如需确认 Playground 中的完整主机名或评估此端点是否适合现有数据流程，请先通过官方页面查看请求详情，并联系 Bodapi。

*商标说明：TikTok 为其各自权利人所有。本页仅介绍 Bodapi 发布的 API 文档，不表示与 TikTok 存在官方关联或背书。*