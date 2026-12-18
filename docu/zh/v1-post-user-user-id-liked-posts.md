# 用喜欢视频动态支持内容研究：Bodapi TikTok 点赞视频接口

`GET /v1/post/user/{user_id}/liked_posts` 用于获取指定用户的喜欢视频动态。内容研究或社媒分析团队可以把它作为一个用户维度的数据入口，再按自身流程整理和审阅结果。官方页面没有公开响应业务字段，因此不要预设返回数据包含哪些视频或用户属性。

## 接口与请求参数

- **方法与路径：** `GET /v1/post/user/{user_id}/liked_posts`
- **路径参数：** `user_id`，必填字符串；页面说明可使用 `uid` 或 `sec_uid`。页面还显示默认值 `6784563164518679557` 和示例值 `6546356850533602319`。实际调用仍须在路径中提供该参数。
- **查询参数：** `count`，可选整数，默认值和示例值均为 `10`；`offset`，可选整数，默认值和示例值均为 `0`。
- **认证请求头：** `X-Bodapi-Key`，必填字符串；在 Bodapi 控制台的 API keys 页面创建或查看密钥。

分页说明提到：当响应中的 `hasMore` 为 `1` 时，还会有用于下一组结果的 `max_cursor`。公开参数列表只列出 `count` 和 `offset`，页面没有说明如何将 `max_cursor` 作为请求参数使用。

## cURL 调用骨架

官方示例展示的网关地址为 `https://gateway.bodapi.com`。下面保留其公开的路由格式，并使用环境变量占位符。示例只展示请求构造，不会自动发送请求。

```bash
export BODAPI_KEY="YOUR_API_KEY"
export USER_ID="YOUR_USER_ID"

curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-user-id-liked-posts/${USER_ID}?count=10&offset=0" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

双引号允许 shell 展开密钥变量。请在本地设置有效变量后再自行执行。页面也提供 Playground；登录后可查看或运行请求，并核对参数详情。

## 响应公开范围

端点页面将功能描述为“用户喜欢的视频动态”，并列出 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502` 状态码。对于 `200`，页面只说明请求成功并返回端点响应负载。

页面没有给出响应 JSON 样例或业务字段 schema。`hasMore` 和 `max_cursor` 只在分页说明中出现；除这两个名称外，具体响应结构和视频字段均未公开。接入前应通过官方 Playground 或实际获准的调用确认响应格式。

## 产品与联系

- [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-user-id-liked-posts)
- [产品定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询接入或业务需求。

本文介绍的是 Bodapi 提供的第三方 API，不代表 TikTok 的认可或关联。TikTok 为其权利人的商标。
