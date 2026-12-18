# 按用户 ID 获取 TikTok 关注列表：接口说明与调用骨架

需要梳理某个 TikTok 账号关注了哪些账号时，Bodapi 的 `GET /v1/user/{user_id}/followings` 端点可按用户 ID 请求关注列表。它支持选择返回关注账号 ID，或请求完整信息；具体业务字段以官方 Playground 实际展示为准。

## 适合的业务场景

市场研究或内容运营团队可以把它作为账号关系分析流程的入口。例如，先查看一个目标账号的关注列表，再由团队决定是否对其中的账号做进一步分析。这个端点只说明关注列表用途，不承诺返回未公开的个人资料字段，也不代表数据适用于任何未经授权的使用场景。

## 官方记录的请求

- **方法与路径：** `GET /v1/user/{user_id}/followings`
- **路径参数 `user_id`：必填，字符串。** 官方说明可以使用 `uid` 或 `sec_uid`。页面还显示了示例/默认值 `6784563164518679557`；实际调用时应换成目标账号 ID。
- **查询参数 `count`：可选，整数，默认值 `10`。**
- **查询参数 `offset`：可选，整数，默认值 `0`。** 官方说明称：若响应中的 `has_more` 为 `1`，还会有 `min_time` 值用于下一次请求。文档没有进一步说明 `min_time` 与 `offset` 的对应方式或后续请求的精确参数形式。
- **查询参数 `ids_only`：可选，数字。** `1` 表示仅返回关注账号 ID，否则返回完整信息。页面未显示该参数的默认值；请求示例使用 `0`。
- **请求头 `X-Bodapi-Key`：必填。** 使用 Bodapi API 密钥。产品页说明请求需要与有效订阅计划关联的有效密钥。
- **请求体：** 此 GET 请求页面没有列出请求体参数。

## 调用示例

官方端点页给出的 cURL 示例使用相对路径，没有展示完整 API 主机名。因此下面提供与官方方法、端点路径、参数及认证头对应的骨架。将 `BODAPI_BASE_URL` 设置为 Bodapi 官方 Playground 为你展示的 API 主机地址；不要把密钥写入源码或提交到仓库。

```bash
export BODAPI_BASE_URL="<Playground 显示的 API 主机地址>"
export BODAPI_KEY="<你的 Bodapi API 密钥>"
export USER_ID="<TikTok 用户 uid 或 sec_uid>"

curl --get "${BODAPI_BASE_URL}/v1/user/${USER_ID}/followings" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "ids_only=0"
```

这段代码是参数骨架，不猜测 API 主机地址。请在[端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followings) 核对可直接运行的请求 URL、分页参数和响应。

## 官方公开的响应信息

端点页列出了 `200` 成功状态及若干错误状态码，但没有公开响应 schema 或完整响应样例。因此，关注账号对象包含哪些业务字段、字段类型和嵌套结构均未公开，本文不列举或推测这些字段。

分页说明中只明确提到：当响应参数 `has_more` 等于 `1` 时，会有 `min_time` 值供下一次请求使用。这是文档中的分页提示，不是完整响应 schema；页面没有解释这两个值之外的响应结构。实际响应应以 Playground 展示为准。

## 产品、定价与联系

查看 [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api) 了解产品范围；套餐信息以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。有关字段需求或集成问题，可通过 [Bodapi 联系页](https://bodapi.com/contact)咨询。

Bodapi 是第三方服务，与 TikTok 无隶属或背书关系。
