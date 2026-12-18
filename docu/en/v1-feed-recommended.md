# Bring a Recommended Feed into Your Research Workflow: Bodapi `GET /v1/feed/recommended`

Teams building content-research or social-data workflows can evaluate this endpoint through Bodapi’s TikTok Mobile Video & Social Data API. The endpoint’s own documentation labels it “Trending feed” and publishes two query parameters for region and feed-loading mode. It does not publish the business fields contained in the returned feed.

## A practical use case

A content analytics team could add the endpoint to a research workflow: request a recommended feed for a selected region, then process the response in its own systems and compare it with internal records or other data sources. This is an integration idea, not a guarantee about returned content, ranking, fields, or regional coverage.

## Request details published by the endpoint page

- **Method and endpoint path:** `GET /v1/feed/recommended`.
- **Query parameters:**
  - `region` (string, optional; default `US`; example `US`).
  - `pull_type` (integer, optional; default `0`; `0` means initial loading, `2` means load more, and `8` means reload; example `0`).
- **Headers:**
  - `X-Bodapi-Key` (required; create or view a key under API keys in the Bodapi dashboard). The product page also says requests require a Bodapi API key associated with an active subscription plan.
  - `x-cookie` (string, optional; described as “Cookie string”).
  - `x-device` (string, optional; described as “Device configuration”). No defaults are shown for these optional headers.
- **Path parameters and request body:** The endpoint page lists no path parameters. Its example is a GET query request and shows no request-body parameters.
- **Pagination:** `pull_type` describes feed-loading actions (initial load, load more, reload). The page does not document a page number, cursor, next-page token, or other pagination response field. Do not treat it as a fully specified cursor-pagination contract.

## Request skeleton

The official page’s cURL example uses the relative URL `/api/tiktok-mobile-video-api/v1/v1-feed-recommended` and does not provide a complete hostname in that example. The skeleton below preserves the documented example path and parameters while leaving the host as an environment variable to confirm in the official Playground. It is not a verified production request; no real key or paid call was used.

```bash
# Set this to the API host/base URL shown by the official Playground;
# the endpoint page does not publish a complete hostname.
export BODAPI_BASE_URL="<API host and base URL from the Playground>"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-feed-recommended" \
  --data-urlencode "region=US" \
  --data-urlencode "pull_type=0" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

Set `BODAPI_KEY` securely in your environment before calling; do not put a key in source control, this article, or shell history. The official page also lists optional `x-cookie` and `x-device` headers. Check this endpoint’s Playground for the complete call URL and any parameter details needed for your integration.

## What the response documentation does—and does not—say

The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its only description for `200` says the request succeeded and returned the endpoint response payload. It provides no verifiable response JSON example or business-response schema, so **the feed’s business fields are not publicly specified on the page**. Do not assume the payload necessarily contains video URLs, authors, view or like counts, timestamps, pagination cursors, or any other particular field. Consult the official Playground’s actual response and subsequent documentation updates.

## Official links and next step

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-feed-recommended)
- [Official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) to discuss product questions or an integration approach for your use case.

*Non-affiliation notice: TikTok is a trademark of its respective owner. This page describes a third-party Bodapi API and is not issued, endorsed, or sponsored by TikTok.*
