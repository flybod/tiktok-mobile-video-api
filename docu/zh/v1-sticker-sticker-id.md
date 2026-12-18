# 按特效 ID 查询 TikTok 特效信息：为内容研究流程补上一个可核验入口

当内容团队在公开视频记录中发现一个特效 ID，后续整理素材、标注创作趋势或构建内部研究清单时，常见的下一步是回查该 ID 对应的特效信息。Bodapi 的 `GET /v1/sticker/{sticker_id}` 端点官方说明为“按 ID 获取特效信息”，并提示可查看视频响应中的 `stickers` 字段。它适合作为按已知 ID 发起查询的接口入口；公开文档没有列出可保证返回的具体业务字段，因此不应仅凭端点名称假设响应中包含名称、作者、图片、使用量或其他属性。

## 端点与适用场景

该端点可以用于内部内容研究流程：从已有视频记录中取出一个特效 ID，再请求对应端点，把实际返回的结果交由团队核对和整理。它针对的是单个已知 ID 的查询，并非按特效名称搜索，也不是获取使用该特效的视频列表的端点。官方说明指向视频响应中的 `stickers` 字段作为 ID 的参考来源；并未承诺此端点会返回哪些特定业务字段。

- **官方端点文档：** [GET /v1/sticker/{sticker_id}](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-sticker-id)
- **产品介绍：** [TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- **定价与计划：** [查看官方计划与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- **联系 Bodapi：** [联系页面](https://bodapi.com/contact)

## 公开请求参数与认证

| 类型 | 名称 | 官方页面公开的信息 |
|---|---|---|
| 方法与路径 | `GET /v1/sticker/{sticker_id}` | 端点标题和官方示例均显示此方法与路径。 |
| 路径参数 | `sticker_id` | 必填，类型为 `string`；页面显示默认/示例值 `1108584`。 |
| 请求头 | `X-Bodapi-Key` | 必填，类型为 `string`；官方交互文档提示在账户面板的 API keys 区域创建或查看密钥。 |
| 查询参数 | 未列出 | 端点页面没有公开查询参数。 |
| 分页 | 未列出 | 端点页面没有公开分页参数或分页行为。 |
| 请求体 | 未列出 | 官方示例为 GET 请求，页面没有列出请求体字段。 |

Bodapi 产品页说明请求需要与有效订阅计划关联的有效 API key。下例是**可验证的请求骨架**，用占位环境变量表示密钥；URL 和请求头结构遵循该端点官方示例。请在本地先设置 `BODAPI_KEY`，并按实际需要替换路径中的示例 ID。此处不发送请求，也不包含真实密钥。

```bash
export BODAPI_KEY="<YOUR_API_KEY>"

curl -X GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-sticker-sticker-id/1108584" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

路径中的 `1108584` 是官方页面展示的示例/默认值，并非建议查询的真实目标。官方页面未公布 ID 的格式校验规则。需要查看交互式参数详情时，请打开[端点文档与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-sticker-id)；此文档没有执行 live test。

## 响应信息与边界

该端点页面公开的成功状态为 **200 OK**，描述是请求成功并返回该端点响应载荷。页面没有展示成功响应 JSON 样例或响应 schema，因此**业务字段未公开**；目前不能据此确认 `data` 等 envelope 是否存在，也不能列出任何特效对象的属性。若集成必须依赖特定字段，应先在官方 Playground 中查看实际响应，并以官方后续发布的 schema 为准，不要将预期字段当成保证。

## 延伸了解与联系

查看 [Bodapi TikTok Mobile Video & Social Data API 产品页](https://bodapi.com/apis/tiktok-mobile-video-api)了解产品范围，在[定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)核对当前计划；如有接入问题，可通过[联系页面](https://bodapi.com/contact)咨询。

*说明：TikTok 是其权利人的商标。本页所述 API 与 TikTok 并无关联，也不代表 TikTok 的认可或背书。*
