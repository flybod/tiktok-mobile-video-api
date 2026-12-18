# Find videos by effect ID with the TikTok Sticker Posts API

When a team is researching a TikTok effect, Bodapi’s `GET /v1/sticker/posts/{sticker_id}` endpoint can look up videos by sticker ID. A marketing analytics workflow could use it after identifying an effect ID in the `stickers` field of a video response. Bodapi describes this endpoint as “Video by effect ID.”

## Endpoint and authentication

- **Method and path:** `GET /v1/sticker/posts/{sticker_id}`
- **Authentication:** Send a Bodapi API key in the required `X-Bodapi-Key` header. The product page says all requests require a valid API key associated with an active subscription plan. Keys can be created or viewed under API keys in the dashboard.
- **Pagination parameters:** Optional `count` defaults to `10`; optional `offset` defaults to `0`. `region` is also an optional query parameter. The page describes it as an Alpha-2 country code and gives `GB` as an example.
- **Listed endpoint cost:** The endpoint page currently shows `1 credit/call`. Check the [current plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans) before integrating.

| Location | Parameter | Required | Published type, default, or description |
|---|---|---:|---|
| Path | `sticker_id` | Yes | `string`; the page shows `1108584` as both the default and example. |
| Query | `count` | No | `integer`; default `10`. |
| Query | `offset` | No | `integer`; default `0`. The page says that when a response has `hasMore` equal to `1`, it also has a `cursor` value for the next set. |
| Query | `region` | No | `string`; Alpha-2 country code; example `GB`. No default is listed. |
| Header | `X-Bodapi-Key` | Yes | `string`; use a key from API keys in the dashboard. |

## Request example

The endpoint page’s cURL example uses the relative route `/api/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id/1108584` and the `X-Bodapi-Key` header. The page does not publish a standalone API host for this route. The example below preserves the documented route and marks the host as a placeholder to confirm in the Playground or account configuration. It is a request-format skeleton and does not send a request:

```bash
curl -G "https://<API_HOST>/api/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id/1108584" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

Replace `<API_HOST>` with the API host provided by the Bodapi Playground or your account configuration. The values `1108584`, `10`, `0`, and `GB` come from the official page’s examples. This snippet uses only an API-key placeholder; no real key or paid request is involved. Check the [endpoint Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id) for a directly runnable URL and the displayed parameter details.

The page lists `offset` as a query parameter, then mentions a `cursor` in its next-page note. It does not list `cursor` as a request parameter or explain how to submit it. Confirm the actual parameters in the Playground rather than assuming a cursor request format.

## Published response details and limits

The page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`; only `200 OK` is described as a successful request returning the endpoint response payload. It does not provide a response example, business-field list, or response schema. Video-object fields, the payload envelope, record counts, and the formal type and location of `hasMore` and `cursor` are therefore not fully specified on that page.

The `offset` description only says that a response with `hasMore` equal to `1` also has a `cursor` value for the next set. This is a pagination note, not a complete response schema. Inspect an actual response in the Playground before writing parsing logic.

## Official links

- [Product page: TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [This endpoint’s documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-posts-sticker-id)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

For integration or data questions, contact Bodapi through its [contact page](https://bodapi.com/contact).

*Note: TikTok is a trademark of its respective owner. This article describes a Bodapi API and does not imply an official affiliation with or endorsement by TikTok.*
