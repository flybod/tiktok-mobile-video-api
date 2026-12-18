# 按播放列表查看 TikTok 视频：用 playlist ID 发起定向查询

如果你的产品或研究流程需要围绕一个已知播放列表整理视频，可将用户 ID 与播放列表 ID 传给 Bodapi 的 `GET /v1/user/{user_id}/playlist/{playlist_id}/videos`。官方端点页将它描述为按播放列表 ID 获取视频的接口。具体返回哪些视频业务字段，页面没有公开说明。

## 适合哪些工作流程

例如，内容研究团队可以把已知播放列表作为一次查询的对象，再将 API 响应用于自己的分析或归档流程。这个端点的公开用途是根据用户和播放列表标识请求视频；它不承诺返回某种特定的视频元数据，也不说明播放列表内容的覆盖范围。

## 官方公开的请求信息

| 类型 | 参数 | 页面公开信息 |
|---|---|---|
| 方法与路径 | `GET /v1/user/{user_id}/playlist/{playlist_id}/videos` | 按播放列表 ID 查询视频 |
| 路径参数 | `user_id` | 必填，字符串；说明可使用 `uid` 或 `sec_uid`。字段区域显示默认值 `6784563164518679557`，并另列示例值 `6896921279983977474`。 |
| 路径参数 | `playlist_id` | 必填，字符串；示例值 `6974449062670027522`。页面未标明默认值。 |
| 查询参数 | `offset` | 数字，可选；示例值为 `0`。页面没有明确标注默认值。 |
| 请求头 | `X-Bodapi-Key` | 必填；从 Bodapi 控制台创建或查看 API key。 |

页面只公布 `offset` 这一项分页相关参数，没有列出页大小、总数、下一页标记或游标。因此，不能仅凭公开文档确定完整翻页策略。路径字段中 `user_id` 同时显示为必填和带有默认值；集成时应按目标用户明确提供 ID，并可在官方 Playground 查看当前参数定义。

## 请求示例

官方请求示例公布了以 `/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id-videos/` 开头的相对请求路径，并将两个路径参数依次附加。页面没有在该示例中给出 API 主机地址。下面是沿用官方相对路径的可验证请求骨架；先从官方 Playground 取得对应的 API 基址，再设置环境变量。它不会发出请求，也不包含真实密钥。

```bash
# 先按官方 Playground 提供的环境设置这三个变量。
# BODAPI_BASE_URL 应为该请求路径所需的 Bodapi API 基址。
export BODAPI_BASE_URL="<从官方 Playground 取得的 API 基址>"
export USER_ID="<uid 或 sec_uid>"
export PLAYLIST_ID="<playlist_id>"
export BODAPI_KEY="<你的 API key>"

curl -G "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id-videos/${USER_ID}/${PLAYLIST_ID}" \
  --data-urlencode "offset=0" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

`offset` 是可选项；如不需要在请求中指定它，可以移除 `--data-urlencode` 这一行。路径由官方文档展示，主机基址则应以 Playground 为准。不要把占位符密钥用于实际调用。

## 响应内容与未公开字段

端点页列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 响应状态，并将 `200 OK` 描述为请求成功并返回端点响应载荷。该页面没有提供响应 JSON 样例或业务字段 schema。因此，视频对象字段、列表包装方式、分页元数据和错误响应体均未在该端点页公开；本文不推断这些字段。

## 官方资料与联系

- [端点文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id-videos)
- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)

需要确认 Playground 中的参数或讨论你的 API 接入问题，可通过[联系页面](https://bodapi.com/contact)联系 Bodapi。

*商标说明：TikTok 为其权利人的商标。Bodapi 是第三方服务；本文不表示 TikTok 对 Bodapi 或该接口的认可或背书。*