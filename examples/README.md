# API call examples | API 调用示例

Runnable examples for calling Bodapi's TikTok Mobile Video & Social Data API from Python, Java, and PHP. Each sample requests the documented `GET /v1/live/feed` endpoint with the optional `region=GB` query parameter.

| Language | Example | Requirements |
|---|---|---|
| Python | [`python/live_feed.py`](python/live_feed.py) | Python 3; standard library only |
| Java | [`java/LiveFeedExample.java`](java/LiveFeedExample.java) | Java 11+ |
| PHP | [`php/live_feed.php`](php/live_feed.php) | PHP with the cURL extension |

## Authentication

Every example reads the API key from the `BODAPI_KEY` environment variable and sends it in the required `X-Bodapi-Key` header. Set the variable in your shell; never paste a real key into source code or commit it to Git.

Linux/macOS:

```bash
export BODAPI_KEY="YOUR_API_KEY"
```

PowerShell:

```powershell
$env:BODAPI_KEY = "YOUR_API_KEY"
```

## Run an example

From the repository root:

```bash
python3 examples/python/live_feed.py
```

```bash
javac -d /tmp/tiktok-api-java examples/java/LiveFeedExample.java
java -cp /tmp/tiktok-api-java LiveFeedExample
```

```bash
php examples/php/live_feed.php
```

These commands make a real API request when run with a valid key and may consume credits under the active plan. No request is made by merely viewing or copying the examples.

## Endpoint and response notes

- The request uses the documented gateway URL `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed`.
- `region` is optional; `GB` is the official page's example country code. Change or omit it only as appropriate for your use case.
- The official page describes `max_time` and `draw_room_id` as optional continuation parameters. For subsequent requests, it says to use `extra.max_time` from a prior response and `data[0].id_str` from the initial feed, when present.
- The public documentation does not publish a complete response schema. The samples print the returned payload without assuming business fields; inspect the official Playground response before implementing a parser.

See the [official live-feed endpoint and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-feed) and the repository's [Chinese](../docu/zh/v1-live-feed.md) and [English](../docu/en/v1-live-feed.md) endpoint guides for parameter details.

---

## 中文说明

这里提供使用 Python、Java、PHP 调用 Bodapi TikTok Mobile Video & Social Data API 的可运行示例。每个示例请求已公开的 `GET /v1/live/feed` 端点，并传入可选的 `region=GB` 参数。

每个示例均从环境变量 `BODAPI_KEY` 读取 API key，并通过必需的 `X-Bodapi-Key` 请求头发送。请在终端设置密钥，不要将真实 key 写进代码或提交到 Git。

Linux/macOS：

```bash
export BODAPI_KEY="YOUR_API_KEY"
```

PowerShell：

```powershell
$env:BODAPI_KEY = "YOUR_API_KEY"
```

在仓库根目录运行：

```bash
python3 examples/python/live_feed.py
```

```bash
javac -d /tmp/tiktok-api-java examples/java/LiveFeedExample.java
java -cp /tmp/tiktok-api-java LiveFeedExample
```

```bash
php examples/php/live_feed.php
```

使用有效密钥运行命令会真实请求 API，并可能按当前套餐消耗额度；仅查看或复制示例不会发起请求。

端点地址为 `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed`。`region` 是可选参数，`GB` 是官方页面给出的示例国家代码。官方文档还列出可选续页参数 `max_time` 和 `draw_room_id`：后续请求可分别使用先前响应中的 `extra.max_time` 和首次 Feed 响应中的 `data[0].id_str`（如果实际响应中存在）。由于公开文档没有完整响应 schema，示例只输出实际返回内容，不预设业务字段；实现解析逻辑前请先检查官方 Playground 的响应。

更多参数信息请查看[官方 live feed 端点与 Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-feed)以及仓库中的[中文端点指南](../docu/zh/v1-live-feed.md)和[英文端点指南](../docu/en/v1-live-feed.md)。

## Trademark notice | 商标说明

TikTok is a trademark of its respective owner. These examples describe a third-party Bodapi API and do not imply sponsorship, endorsement, or affiliation with TikTok. TikTok 为其所有者的商标；这些示例介绍第三方 Bodapi API，不表示与 TikTok 存在赞助、背书或隶属关系。
