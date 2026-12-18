# Search TikTok locations by text query with `GET /v1/search/location`

When a team starts social-content research with a place name, Bodapi’s location-search endpoint provides a text-query entry point. The official description says it searches locations by text query. The endpoint page does not publish a business-response schema, so inspect the Playground before designing downstream field-level integrations.

## What the endpoint does

The endpoint accepts an optional location keyword and optional pagination-related query parameters. For example, a team can submit `London` as a location term when setting up local content research. The public page does not specify whether results include location names, identifiers, or other business fields, so this guide makes no field-level claims.

- **Method:** `GET`
- **Path:** `/v1/search/location`
- **Official endpoint documentation:** [Open this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-location)

## Published request parameters

| Location | Parameter | Type | Required | Default or page example |
|---|---|---|---|---|
| Query | `count` | number | No | `10` (shown as the default and example) |
| Query | `offset` | number | No | `0` (shown as the default and example) |
| Query | `keyword` | string | No | Example: `London`; no default shown |
| Header | `X-Bodapi-Key` | string | Yes | Create or view a key in the Bodapi dashboard under API keys |

The endpoint page lists no path parameters or request-body parameters. The product page says requests require a Bodapi API key associated with an active subscription plan.

## Pagination notes

The documented default for `offset` is `0`. The endpoint page also says that when a response has `hasMore` equal to `1`, it includes a `cursor` value for the next set. The published request-parameter list does not include `cursor`, and the page does not explain how to submit it on a subsequent request. Check the Playground for the pagination flow rather than assuming how the cursor works.

## Request example

The official example shows the relative request path `/api/tiktok-mobile-video-api/v1/v1-search-location`. The cURL structure below uses that path on the documentation host and keeps the key in an environment variable. The endpoint page does not separately specify an API base-host setting; confirm the request URL in the official Playground before calling it.

```bash
: "${BODAPI_KEY:?Set your Bodapi API key in the BODAPI_KEY environment variable}"

curl --get 'https://bodapi.com/api/tiktok-mobile-video-api/v1/v1-search-location' \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'keyword=London' \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

This example shows only the published parameters and authentication header. No request was executed and no real key was used. Open the [official Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-location) to inspect parameters and responses.

## Published response information and limits

The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200 OK` says only that the request succeeded and returned the endpoint response payload. No JSON response example or response schema is published. Business fields beyond the pagination note are therefore undocumented; the page does not provide types or a full structure for `hasMore` or `cursor` either.

## Product, pricing, and contact

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) to discuss API questions or requirements

This article describes a third-party API listed by Bodapi. Bodapi is not affiliated with TikTok. TikTok is a trademark of its respective owner.
