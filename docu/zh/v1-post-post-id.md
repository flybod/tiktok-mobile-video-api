# 按视频编号读取 TikTok 视频：从单条内容记录开始

当研究人员或内容运营团队已经选定一条视频，并希望把它纳入内部复核清单时，可以用 Bodapi TikTok Mobile Video & Social Data API 的 `GET /v1/post/{post_id}` 按视频编号发起查询。官方页面将该端点描述为“Video by ID”。页面没有公开成功响应中的业务字段，因此集成时应先在 Playground 检查实际返回，再决定如何映射到内部表格或流程。

## 适合的工作场景

例如，品牌内容研究团队从公开内容线索中整理出一组视频编号，再逐条读取对应视频记录，供分析人员复核。这个端点适用于已知单条视频编号的查询；文档没有说它用于搜索、列表翻页或评论读取，这些需求应以各自端点文档为准。

## 官方记录的请求信息

- **方法与业务路径：** `GET /v1/post/{post_id}`。
- **路径参数：** `post_id`，字符串，必填。页面显示的示例值和默认值均为 `6977747303692078337`。由于参数标为必填，调用时仍应显式提供视频编号。
- **查询参数：** `region`，可选，Alpha-2 国家/地区代码；页面示例为 `GB`。页面没有显示默认值。
- **请求头：** `X-Bodapi-Key`，字符串，必填。官方说明是在控制台的 API keys 中创建或查看密钥；产品页说明请求需使用与有效订阅计划关联的有效 Bodapi API key。
- **认证方式：** 通过 `X-Bodapi-Key` 请求头传递 Bodapi API 密钥。
- **分页：** 端点页没有列出分页参数或分页说明。
- **计费提示：** 端点页标示每次调用 1 credit。具体计划与计费条件以[官方定价页](https://bodapi.com/apis/tiktok-mobile-video-api/plans)为准。

## 调用示例

端点页给出的示例路由是相对路径，没有展示完整主机名。以下示例保留该页面的路由形式，以环境变量填写 Playground 或控制台提供的 API 主机地址；只使用环境变量形式的密钥占位符，不包含真实凭证，也没有发起请求。

```bash
curl --get "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-post-post-id/6977747303692078337" \
  --data-urlencode 'region=GB' \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

示例中的 `post_id` 和 `region` 来自官方页面。先在端点 [Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id) 查看当前可运行示例与请求主机，再设置 `BODAPI_BASE_URL`。如果不需要指定地区，可省略 `--data-urlencode` 一行。示例的命令语法已静态检查；未使用真实密钥，也未执行 API 请求。

## 响应信息与字段边界

端点页列出响应代码 `200`、`401`、`402`、`403`、`422`、`423`、`429` 和 `502`。页面对 `200 OK` 的说明只有“请求成功并返回端点响应载荷”。页面没有展示响应样例或响应 schema，也没有列出 `data` 内部的业务字段。因此，本文不推断视频标题、作者、互动量、时间戳、链接或其他字段是否存在。请在 Playground 检查实际响应后再设计字段映射。

## 官方链接与联系

- [产品页：TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [本端点官方文档与 Playground：GET /v1/post/{post_id}](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id)
- [套餐与定价](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [联系 Bodapi](https://bodapi.com/contact)：咨询产品或数据需求。

Bodapi 是第三方服务，与 TikTok 无关联，也不代表 TikTok 获得背书或赞助。