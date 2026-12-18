# Look up TikTok video data from a link with Bodapi `GET /v1/post`

When a social analytics team needs to bring a TikTok video link into a content-review or research workflow, Bodapi’s `GET /v1/post` accepts a video webpage URL. The official endpoint page says the URL can use `vm.tiktok.com` or `tiktok.com`.

## What the endpoint does

The endpoint requests data for a video using its webpage URL. One practical workflow is to pass a video link into the API during content research, then route the returned payload into an internal process. The official page does not publish the business fields in that payload, so confirm the available fields in the signed-in Playground before building an integration that depends on particular data.

- **Method and path:** `GET /v1/post`
- **Official description:** Video by web URL; links may use `vm.tiktok.com` or `tiktok.com`.
- **Pagination:** The endpoint page shows no pagination parameters or pagination details.

## Request parameters and authentication

| Location | Parameter | Required | Type | Information shown on the page |
| --- | --- | --- | --- | --- |
| Path | None listed | — | — | The page lists no path parameters. |
| Query | `video_url` | Yes | String | Video webpage URL. The page displays `https://vm.tiktok.com/ZMekDdYeX/` as both the default and example value, while still marking the parameter as required. |
| Header | `X-Bodapi-Key` | Yes | String | Bodapi API key. The page says to create or view one under API keys in the dashboard. |

The product page says requests require a Bodapi API key associated with an active subscription plan. Set the `BODAPI_KEY` environment variable securely before using the example. The URL below is the documentation’s example; this snippet does not send a request and contains no real key.

```bash
curl -X GET \
  'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post?video_url=https%3A%2F%2Fvm.tiktok.com%2FZMekDdYeX%2F' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

This uses the Bodapi gateway request format shown on the official page. The endpoint is identified as `GET /v1/post`, while the example URL includes the product route prefix. See the [official endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post) for parameter details. Sign-in is required to send a live request from the Playground.

## Published response information

The page lists these HTTP status codes: `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. The only description shown for `200` is that the request succeeded and returned the endpoint response payload.

The official page provides no successful response example, response schema, generic envelope, or list of business fields. Specific fields such as a video title, creator details, or engagement metrics are not confirmed by this page. The request snippet above demonstrates the call format only; it does not show a response.

## Product, pricing, and contact

- Visit the [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api).
- Check current plans and endpoint billing information on the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans).
- For questions about data needs, contact the Bodapi team through the [contact page](https://bodapi.com/contact).

Bodapi is a third-party data API service and is not affiliated with, authorized by, or endorsed by TikTok. TikTok and related marks belong to their respective owners.
