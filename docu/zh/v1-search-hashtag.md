# 用话题词检索 TikTok 标签：将搜索结果接入市场研究流程

当团队想了解某个主题对应哪些 TikTok 标签时，`GET /v1/search/hashtag` 提供按文本查询标签的接口。品牌研究人员、电商团队或内容策划人员可以把关键词检索纳入自己的研究流程，再结合已获授权的业务数据进行分析。

该端点的官方说明是“按文本查询搜索标签”。公开页面没有列出返回标签的业务字段，因此本文不假定响应会包含标签名称、帖子数量或其他属性。

## 官方请求格式

- **方法与路径：** `GET /v1/search/hashtag`
- **路径参数：** 未列出。
- **查询参数：** `keyword` 为必填字符串，页面显示的默认值和示例值均为 `work`；`count` 为可选整数，默认值为 `10`；`offset` 为可选整数，默认值为 `0`。
- **请求头：** 必填字符串 `X-Bodapi-Key`。官方说明提示可在控制台的 API keys 页面创建或查看密钥。
- **认证：** 使用 `X-Bodapi-Key` 请求头传入 Bodapi API 密钥。产品页说明请求需要与有效订阅计划关联的有效密钥。

下面的命令以官方 Playground 显示的网关地址和路由为基础。它只使用环境变量占位符，不会发送请求：

```bash
curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-search-hashtag?count=10&offset=0&keyword=work" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

在执行前，将 `BODAPI_KEY` 设置为你自己的密钥。不要把密钥直接写入脚本或版本控制。需要更多语言或参数交互细节时，请查看[官方端点 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-hashtag)。页面要求登录后才能运行 Playground 请求。

## 分页提示与响应范围

`count` 和 `offset` 是页面公开的查询参数，默认值分别为 `10` 和 `0`。官方还提示：如果响应中的 `hasMore` 等于 `1`，会有供下一组结果使用的 `cursor` 值。页面没有说明 `cursor` 的具体响应结构或后续请求传递方式。

端点页面对 `200` 的说明仅为请求成功并返回端点响应负载。公开页面没有给出 JSON 响应样例，也没有列出业务字段 schema。虽然页面列出多个响应状态标签，除 `200` 的上述说明外，没有在抽取到的内容中提供这些状态的具体含义。因此，接入时应以登录后的 Playground 实际展示为准，不要预设标签对象字段。

## 价格与进一步了解

端点页面当前标注每次调用消耗 `1 credit`。计划与额度以[Bodapi 官方价格页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)显示为准；具体方案和条款请直接在官方页面确认。

查看 [TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)，了解其公开的搜索及其他数据接口。若有问题或希望了解更多数据，可通过 [Bodapi 联系页](https://bodapi.com/contact)联系服务方。

*TikTok 是其各自权利人的商标。Bodapi 与 TikTok 没有关联，也不暗示获得 TikTok 背书。*
