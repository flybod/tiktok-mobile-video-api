# 按地点 ID 获取 TikTok 视频：把地点维度纳入内容观察

如果团队正在比较不同地点相关的视频内容，按地点 ID 获取视频可作为地点维度的一个数据入口，例如用于构建地点主题的内容观察流程。它适用于需要从某个已知地点标识发起视频查询的集成；具体返回字段和数据范围应以实际账户可见的 Playground 与响应为准。

## 端点能做什么

Bodapi 将此端点描述为“按地点 ID 获取视频”。该端点是 `GET /v1/location/posts/{location_id}`，其中 `location_id` 是必填路径参数。官方页面明确展示了可选的 `count`、`offset` 和 `region` 查询参数，以及必填的 `X-Bodapi-Key` 请求头。

一个具体场景是让内容分析工作流针对预先确定的地点 ID 发起查询，再由调用方保存实际返回结果并按业务规则整理。文档没有承诺覆盖范围、排序方式或返回数据字段，因此不应仅凭此端点名称推断视频记录含有哪些属性。

## 已公开的请求参数

| 位置 | 参数 | 必填 | 官方页面公开的信息 |
| --- | --- | --- | --- |
| 路径 | `location_id` | 是 | 字符串；示例 `22535796485353377`。 |
| 查询 | `count` | 否 | 数字；示例 `20`。页面没有明确标注默认值。 |
| 查询 | `offset` | 否 | 数字；示例 `0`。页面没有明确标注默认值。文档说明：若响应中 `hasMore` 等于 `1`，还会有用于下一组结果的 `cursor` 值；但页面未将 `cursor` 列为请求参数，也没有公开其传递方式或完整分页协议。 |
| 查询 | `region` | 否 | 字符串；Alpha-2 国家代码；示例 `GB`。页面没有明确标注默认值。 |
| 请求头 | `X-Bodapi-Key` | 是 | Bodapi API 密钥；官方页面提示可在控制台的 API keys 区域创建或查看。 |

认证方式是通过 `X-Bodapi-Key` 请求头提供 Bodapi API 密钥。官方端点页没有说明其他认证方式。

## 调用示例

下例沿用官方文档公开的请求主机、路径和参数示例，并将密钥写作环境变量占位符。它只展示请求构造，不会执行请求；请先在 Bodapi 控制台确认账户和 Playground 中当前可用的参数配置。

```bash
export BODAPI_KEY='your_api_key'

curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-location-posts-location-id/22535796485353377?count=20&offset=0&region=GB" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

对照端点页检查了方法、示例路径、查询项及必需请求头；上面的双引号让 shell 展开环境变量。未发送 API 请求，也未使用真实密钥。官方页另有多语言代码示例入口；如需确认其他语言格式、账户专属参数或完整分页细节，请在端点页 Playground 查看。官方页面要求登录后才能运行 Playground。

## 响应信息与公开边界

端点页列出响应状态码 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`。对 `200` 的文字说明是请求成功并返回该端点的响应载荷。但公开页面没有展示该端点的响应 JSON 样例或响应字段 schema；因此，视频业务字段以及 `data`、`hasMore`、`cursor` 等字段的完整结构、类型和所在层级均未公开。文档在分页说明中提到 `hasMore` 和 `cursor`，这不足以构成完整响应 schema，也不足以推断其余业务字段。

若要实现翻页，应先在登录后的 Playground 查看当前请求与响应，再确认服务端实际返回的分页信息和下一页请求方式；不要把未公开字段当作稳定接口契约。

## 官方链接与咨询

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档：GET /v1/location/posts/{location_id}](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-location-posts-location-id)
- [官方套餐与定价页面](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：如需了解产品或请求配置，可通过官方联系页咨询。

本说明为第三方撰写，不表示与 TikTok 存在关联或获其背书。TikTok 及相关标识归其各自权利人所有。
