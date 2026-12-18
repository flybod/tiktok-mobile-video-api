# Find TikTok live streams by keyword with `GET /v1/search/live`

Teams researching live content around a topic can evaluate Bodapi’s live-search endpoint. The official documentation describes it as searching live streams by text query. A research workflow could submit a relevant keyword and then review the returned material in its own process.

## What the endpoint does

The endpoint belongs to the TikTok Mobile Video & Social Data API. Its official page records the method and path as `GET /v1/search/live`. It is a live-stream search endpoint, not a live-room detail or ranking endpoint. The page does not promise particular search coverage or specify which stream or account attributes will appear in results.

For example, a team could test candidate terms while exploring live content about a subject. Which attributes can support further analysis depends on the actual response. The public documentation does not list the business fields.

## Documented parameters and authentication

The public page lists the following request items. It does not list any path parameters.

| Location | Parameter | Required | Type and default | Description |
|---|---|---:|---|---|
| Query | `keyword` | Yes | String; the page shows `work` as the default | Query text; example: `work` |
| Query | `count` | No | Integer; default `10` | Per-request count parameter shown on the page |
| Query | `offset` | No | Integer; default `0` | The page says that when `hasMore` equals `1` in a response, a `cursor` value for the next set is also available. It does not explain how `cursor` relates to `offset`. |
| Query | `region` | No | String; no default listed | Alpha-2 country code; example: `GB` |
| Header | `X-Bodapi-Key` | Yes | String | Create or view a key under API keys in the dashboard |

Authentication uses a Bodapi API key sent in the `X-Bodapi-Key` request header. Keep the key in an environment variable rather than in source code.

## Request example

The official page’s example uses the Playground-relative route `/api/tiktok-mobile-video-api/v1/v1-search-live`, while the endpoint heading identifies the endpoint path as `/v1/search/live`. The page does not show a host for a standalone `curl` request. The example below preserves the documented route and parameters and uses a placeholder for the host. Confirm the request host or full URL shown in the Playground before setting `BODAPI_BASE_URL`; the placeholder is not a real host.

```bash
curl -X GET "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-search-live?count=10&offset=0&region=GB&keyword=work" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

The example uses `keyword=work`, `count=10`, `offset=0`, and `region=GB`, with `$BODAPI_KEY` as the API-key environment-variable placeholder. Because the official sample omits the host, the endpoint page alone does not provide a complete public `curl` URL. Check the [endpoint Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-live) for runnable requests and parameter details. This sample contains no real key and does not make an authorized API call.

## Response and pagination limits

The endpoint page says that a successful request returns the endpoint response payload. It publishes no response example or response schema. Business fields for live-stream results are therefore not publicly specified and should not be inferred from the endpoint name.

The pagination note mentions `hasMore` and a `cursor` for a next set, but does not show their location in the response, their types, or a complete pagination example. The documented default for `offset` is `0`. For implementation, inspect the actual Playground response and any further official documentation; do not assume undisclosed business fields.

## Product, pricing, and contact

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Plans and pricing for this API](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

The endpoint page currently lists a cost of 1 credit per call. Check the pricing page for current plans, quotas, and prices. For questions about data requirements or integration, contact Bodapi through its [contact page](https://bodapi.com/contact).

*Note: This article describes a third-party Bodapi API. TikTok is a trademark of its respective owner. No official affiliation with or endorsement by TikTok is claimed.*