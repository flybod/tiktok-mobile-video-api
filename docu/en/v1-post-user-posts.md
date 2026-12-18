# Request a user video feed with `GET /v1/post/user/posts`

Bodapi documents `GET /v1/post/user/posts` as a way to request a user video feed using different user identifiers. A research team could use it as an input to a creator-content workflow: request a feed for a selected account, then connect the actual response to internal analysis. The endpoint page does not publish the business fields in each video record, so confirm the live response in the Playground before designing around specific fields.

## Request parameters published for this endpoint

The documented method is `GET`, and the documented endpoint path is `/v1/post/user/posts`. The page lists query parameters and no path parameters.

| Query parameter | Type | Required | Default or example shown on the page |
| --- | --- | --- | --- |
| `count` | integer | No | Default `10`; example `10` |
| `offset` | integer | No | Default `0`; example `0` |
| `region` | string | No | Example `GB`; described as an Alpha-2 country code |
| `user_id` | string | No | No default or example shown |
| `username` | string | No | No default or example shown |
| `sec_user_id` | string | No | No default or example shown |
| `with_pinned_posts` | string | No | Example `1`; no default shown |

The page does not define how the user identifiers relate to one another or whether multiple identifiers may be supplied together. Each is marked optional, so this article does not infer that any one identifier is required.

Authentication uses the required `X-Bodapi-Key` request header. The product page says requests require a valid Bodapi API key associated with an active subscription plan.

## cURL request template

The official page's cURL example shows the gateway URL `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-posts`. This template uses that URL and double quotes so the shell expands `$BODAPI_KEY`. The username is a placeholder; check the Playground for parameter rules before substituting values. This example checks request construction only and does not send an API call.

```bash
curl --get 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-posts' \
  -H "X-Bodapi-Key: $BODAPI_KEY" \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'region=GB' \
  --data-urlencode 'username=EXAMPLE_USERNAME' \
  --data-urlencode 'with_pinned_posts=1'
```

The official code sample places the key in single quotes, which makes a shell treat `$BODAPI_API_KEY` as literal text instead of expanding the environment variable. The template above corrects that quoting and uses the `BODAPI_KEY` environment variable placeholder. The endpoint page's Playground currently prompts users to sign in before sending a live request. Check there if you need to confirm parameter relationships. No paid request or request with a real key was made for this article.

## Pagination and response limits

`offset` is an optional integer with a documented default of `0`. The official note says that if the response has `hasMore` equal to `1`, it also has a `max_cursor` value for the next set. The page does not give the types of `hasMore` or `max_cursor`, a complete response structure, or instructions for passing `max_cursor` in a subsequent request. `max_cursor` is not among the query parameters listed on the page.

The page describes HTTP `200` as a successful request that returned the endpoint response payload. It also lists `401`, `402`, `403`, `422`, `423`, `429`, and `502`, without endpoint-specific explanations for those codes. No business response schema or sample is published, so the specific fields in video records are not public in this documentation. Check the official Playground's live response when you need to verify fields.

## Official links and contact

- [Read the official endpoint documentation](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-posts)
- [Visit the TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [View official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) at support@bodapi.com

TikTok is a trademark of its respective owner. Bodapi is not affiliated with TikTok, and this article does not imply TikTok endorsement of Bodapi or this API.
