# Find TikTok videos by keyword with `GET /v1/search/post`

When a content research or social listening workflow needs videos matching a text query, Bodapi's TikTok Mobile Video & Social Data API offers this search endpoint. Its official description says it searches videos by text query. Teams can use it to discover candidate content for their own review and research workflows.

## Endpoint and authentication

- **Method and path:** `GET /v1/search/post`
- **Purpose:** Search videos by a text query.
- **Authentication:** Send `X-Bodapi-Key` as a request header. Create or view a key in the API keys area of the Bodapi dashboard.
- **Path parameters:** None are listed on the official endpoint page.

## Public request parameters

| Location | Parameter | Required | Default or page note |
|---|---|---:|---|
| Query | `keyword` (string) | Yes | The page also displays `nike` as the default and example, while marking the parameter required. Supply a query explicitly. |
| Query | `count` (integer) | No | Default `10`; example `10`. |
| Query | `offset` (integer) | No | Default `0`; example `0`. Its description says a `cursor` value for the next set is available if the response's `hasMore` is `1`. |
| Query | `region` (string) | No | Example `GB`; described as an Alpha-2 country code. No default is listed. |
| Query | `sort_type` (string) | No | May be empty; `3` means date posted, `1` means most liked, and `0` means relevance. No default is listed. |
| Query | `publish_time` (string) | No | May be empty; `0` means all time, `1` yesterday, `7` this week, `30` this month, `90` the last three months, and `180` the last six months. No default is listed. |
| Header | `X-Bodapi-Key` (string) | Yes | Use a Bodapi API key from the dashboard. |

The page does not list `cursor` as a request parameter or explain how it works with `offset`. Check the endpoint Playground for the supported next-page request format.

## Request example

The official page shows the relative gateway path `/api/tiktok-mobile-video-api/v1/v1-search-post`, but omits the API host. This example retains that published path and uses an environment variable for the base URL. Confirm the host and full parameter format in the endpoint Playground before calling it. This is an example only and has not been executed.

```bash
curl --get "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-search-post" \
  --data-urlencode "keyword=nike" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

Set `BODAPI_BASE_URL` to the host root shown in the Playground and provide your own key through the `BODAPI_KEY` environment variable. The example contains no key value and makes no live API request.

## Response and pagination limits

The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. It describes `200` as a successful request returning the endpoint payload. The page provides no response schema or response example, so **the video business fields are not publicly specified**. Do not assume that properties such as video titles, authors, URLs, or engagement metrics are returned.

The `offset` description alone mentions that a `cursor` value for the next set is available when response `hasMore` equals `1`. The page does not define a response structure or formally document `hasMore` and `cursor` fields, and it does not list `cursor` as a request parameter. Use the Playground to inspect the available parameters and any runnable example.

## Official pages and contact

- [Open the official endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-post)
- [View the TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [View plans and pricing for this product](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) to discuss data needs or usage questions.

TikTok is named only to identify the relevant platform. This API is provided by Bodapi and is not affiliated with or endorsed by TikTok.
