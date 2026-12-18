# A Practical Guide to Paginated Video Comments with Bodapi

When a team reviews the conversation around a particular video, it may want to include a comments lookup in its research or customer-support workflow. Bodapi describes `GET /v1/post/{post_id}/comments` as comments by video ID. However, the public endpoint page does not enumerate the comment-level business fields, so verify the live response in the official Playground before designing a dashboard, metric, or data contract around specific fields.

## Endpoint and authentication

- **HTTP method and path:** `GET /v1/post/{post_id}/comments`
- **Required path parameter:** `post_id` (`string`)
- **Authentication:** Send the required `X-Bodapi-Key` request header. The product page says requests require a valid Bodapi API key associated with an active subscription plan.
- **Request body:** The public endpoint page does not list request-body parameters. The example below is a GET query request and sends no body.

| Location | Parameter | Required | Published type, default, and notes |
|---|---|---:|---|
| Path | `post_id` | Yes | `string`; page example: `6977747303692078337`. |
| Query | `count` | No | `integer`; default `10`, example `10`. |
| Query | `offset` | No | `integer`; default `0`. The docs say that if a response has `hasMore` equal to `1`, a `cursor` value for a next set is also available; they do not explain how to use that value in a follow-up request. |
| Query | `region` | No | `string`; default `GB`; described as an Alpha-2 country code, example `GB`. |
| Header | `X-Bodapi-Key` | Yes | `string`; the page says to create or view a key under API keys in the dashboard. |

## Safe request skeleton

The endpoint page's Shell snippet places the API-key variable inside single quotes. In a typical POSIX shell, single quotes prevent `$BODAPI_API_KEY` from expanding. The example below keeps the documented gateway URL and parameter form, but uses double quotes for the header so the environment variable expands. This is a syntax-and-documentation check only: no request was sent and no real key was used. Set the environment variable securely and choose whether to make a request yourself.

```bash
export BODAPI_KEY='YOUR_API_KEY'

curl --get 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-post-id-comments/6977747303692078337' \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'region=GB' \
  --header "X-Bodapi-Key: $BODAPI_KEY"
```

If the public endpoint page does not show a parameter's full value rules or how to request a subsequent page, check the current parameter details in the [official endpoint Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comments). Sign-in is required to run a Playground request. Do not commit a key to a source repository or expose it in public logs.

## What the public response documentation does—and does not—say

The endpoint page lists `200` (OK) and several other HTTP status codes. Its `200` description says only that the request succeeded and returned the endpoint response payload. The page does not publish a complete response schema or business response example. **The fields, types, and meanings of individual comment objects—and any other business data—are not publicly specified**, so this guide does not assume that fields such as comment text, user details, timestamps, or counts are present.

For pagination, the page's `offset` note mentions that a response may contain `hasMore` and that when `hasMore = 1`, a `cursor` value for the next set is also available. This is a pagination note, not a complete response schema. The page does not clarify whether or how to pass `cursor` back as a request parameter. The only publicly listed query parameters are `count`, `offset`, and `region`. Use the endpoint page and Playground as the source of current implementation details.

## Official links

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comments)
- [Product pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) — visit the official contact page for inquiries.

*Non-affiliation: TikTok is a trademark of its respective owner. This guide describes third-party Bodapi API documentation and does not imply endorsement by or affiliation with TikTok.*