# 按用户与合集 ID 查询 TikTok Playlist 信息

当内容运营团队已经掌握用户 ID 和 Playlist ID，并需要在内部目录或审核流程中查找某个合集时，可以使用 Bodapi 的 `GET /v1/user/{user_id}/playlist/{playlist_id}` 端点。官方将其描述为“Playlist information by ID”。

该端点负责按给定 ID 请求一个 Playlist 的信息。公开文档没有说明响应中的具体业务字段，因此集成前应先在端点 Playground 中查看当前请求和返回结果，再判断其是否满足自己的目录、核对或研究流程。

## 请求方式与参数

| 位置 | 参数 | 必填 | 类型及说明 |
| --- | --- | --- | --- |
| 路径 | `user_id` | 是 | 字符串。官方说明可使用用户的 `uid` 或 `sec_uid`。页面还显示默认值 `6784563164518679557`；该参数同时标为必填，调用时应明确提供 ID。 |
| 路径 | `playlist_id` | 是 | 字符串。官方示例值为 `6974449062670027522`，页面没有显示默认值。 |
| 请求头 | `X-Bodapi-Key` | 是 | Bodapi API 密钥。产品页说明请求需要与有效订阅计划关联的密钥。 |

该端点页面未展示查询参数，也未记录分页参数或分页响应规则。调用时按路径顺序提供 `user_id` 和 `playlist_id`。页面列出的端点价格为每次调用 1 credit；计划和价格详情以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 调用示例

以下命令按官方页面公布的 GET 方法、网关地址、路径结构和 `X-Bodapi-Key` 请求头整理。将 `USER_ID` 与 `PLAYLIST_ID` 设为自己的 ID，并通过环境变量提供密钥。示例仅校验文档格式，不会执行 API 请求。

```bash
: "${USER_ID:?请设置 USER_ID}"
: "${PLAYLIST_ID:?请设置 PLAYLIST_ID}"
: "${BODAPI_KEY:?请设置 BODAPI_KEY}"

curl -X GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id/${USER_ID}/${PLAYLIST_ID}" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

正式调用前，可打开[该端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id)，核对必填路径参数和当前生成的请求。不要把真实 API 密钥写入示例、代码仓库或日志。

## 响应说明与字段限制

官方页面记录了 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码，并说明 `200 OK` 表示请求成功且返回端点响应载荷。公开页面没有提供 JSON 响应样例或响应 schema，也没有公开通用 envelope 或 `data` 内的业务字段。

因此，不能仅凭此页面断言响应会包含 Playlist 名称、视频列表、计数、所有者信息或其他字段。应先在 Playground 检查实际可见的返回内容，再按已验证字段编写解析逻辑。

## 产品与联系

查看 [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)、[本端点官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id)及[定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)。如需咨询，可通过[Bodapi 联系页](https://bodapi.com/contact)联系服务方。

本页介绍的是 Bodapi 提供的 API。TikTok 名称仅用于识别相关平台；本文不表示 TikTok 对 Bodapi 的认可或关联。