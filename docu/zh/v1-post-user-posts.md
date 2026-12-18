# 按用户标识请求 TikTok 视频流：先核对参数，再接入内容研究流程

Bodapi 的 `GET /v1/post/user/posts` 用于按不同用户标识请求视频流。它适合用作创作者内容研究流程的入口：例如，团队可针对已选定的账号发起请求，再将实际返回的数据接入内部分析。官方端点页没有公布视频记录的业务字段，因此在确认 Playground 的实时响应前，不应把未公开的字段当作可用数据。

## 官方端点公开了哪些请求项

请求方法为 `GET`，文档路径为 `/v1/post/user/posts`。页面列出的筛选项都属于查询参数，没有 path 参数。

| 查询参数 | 类型 | 必填 | 页面展示的默认值或示例 |
| --- | --- | --- | --- |
| `count` | integer | 否 | 默认值 `10`；示例 `10` |
| `offset` | integer | 否 | 默认值 `0`；示例 `0` |
| `region` | string | 否 | 示例 `GB`；说明为两位字母的国家代码 |
| `user_id` | string | 否 | 未展示默认值或示例 |
| `username` | string | 否 | 未展示默认值或示例 |
| `sec_user_id` | string | 否 | 未展示默认值或示例 |
| `with_pinned_posts` | string | 否 | 示例 `1`；未展示默认值 |

页面没有说明这些用户标识之间的选择规则，也没有说明是否可同时传入多个标识。各字段均标为可选，所以此处不推断任何一个是必需条件。

认证通过必填请求头 `X-Bodapi-Key` 完成。产品说明也指出，请求需要与有效订阅计划关联的 Bodapi API 密钥。

## 调用示例

官方页面的 cURL 示例展示了 `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-posts` 网关地址。下面沿用该地址，并用双引号让 shell 展开 `$BODAPI_KEY`。示例中的用户名为占位值；请按 Playground 显示的参数规则替换。此示例仅校验请求结构，没有发送 API 请求。

```bash
curl --get 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-posts' \
  -H "X-Bodapi-Key: $BODAPI_KEY" \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'region=GB' \
  --data-urlencode 'username=EXAMPLE_USERNAME' \
  --data-urlencode 'with_pinned_posts=1'
```

官方示例把密钥写在单引号内，shell 会将 `$BODAPI_API_KEY` 当作普通文本，而不是环境变量。上面的写法修正了这一点，并使用 `BODAPI_KEY` 环境变量占位。端点页 Playground 当前提示登录后才能发送实时请求；如需确认参数之间的关系，请在那里核对，本文不执行付费或带真实密钥的调用。

## 分页说明与响应字段边界

`offset` 是可选整数，默认值为 `0`。官方说明提到：当响应中的 `hasMore` 等于 `1` 时，还会有 `max_cursor` 值供下一组结果使用。但该页面没有给出 `hasMore` 或 `max_cursor` 的类型、完整响应结构，也没有明确说明如何把 `max_cursor` 用于后续请求；页面列出的请求参数中也没有 `max_cursor`。

成功状态码 `200` 的说明仅为请求成功并返回端点响应载荷。页面列出了 `401`、`402`、`403`、`422`、`423`、`429` 和 `502`，没有在此端点页逐一说明其含义。页面没有公开业务响应 schema 或响应样例，因此视频记录的具体字段尚未公开。需要字段级确认时，请查看官方 Playground 中的实时响应。

## 官方链接与联系

- [查看本端点官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-posts)
- [查看 TikTok 移动视频与社交数据 API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [查看官方计划与价格](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi 咨询](https://bodapi.com/contact)（support@bodapi.com）

TikTok 是其各自权利人的商标。Bodapi 与 TikTok 无关联，本页内容不表示 TikTok 对 Bodapi 或该 API 的背书。
