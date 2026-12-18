# Explore Hashtag-Based Video Search with an ID: Bodapi Endpoint Guide

For a team that already has a hashtag ID and wants to evaluate a hashtag-oriented discovery workflow, Bodapi’s TikTok Mobile Video & Social Data API documents `GET /v1/hashtag/{hashtag_id}` as “Search videos by hashtag ID.” This guide is limited to information published on that endpoint’s official page; it does not infer fields or behavior that the page does not show.

## A practical use case

A content research team could place this endpoint in a workflow after it has identified a hashtag ID for a campaign and wants to inspect the endpoint’s returned payload before deciding whether it fits its process. The official page does not publish a business-response schema or field list. Do not assume that the response contains video titles, creators, view counts, timestamps, popularity metrics, or paginated records. Check the endpoint Playground’s request controls and response display before designing reports around particular fields.

## Published endpoint and request details

- **HTTP method and path:** `GET /v1/hashtag/{hashtag_id}`
- **Path parameter:** `hashtag_id` — string, required. The page shows `2878999` as both the default and example value. It also says path parameters are appended to the request path in order and URL-encoded as a single segment.
- **Query parameters:** None are shown on the endpoint page.
- **Header / authentication:** Required `X-Bodapi-Key` header containing a Bodapi API key. The page says a key can be created or viewed under API keys in the dashboard; the product page says requests require a valid API key associated with an active subscription plan. The endpoint page does not document Bearer-token or other authentication schemes.
- **Pagination:** No pagination parameters or response convention are shown; whether pagination applies is not documented on this page.
- **Credit note:** The endpoint page lists 1 credit per call. See the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan details and current prices.

## Request example skeleton

The official example shows the relative request target `/api/tiktok-mobile-video-api/v1/v1-hashtag-hashtag-id/2878999` and the `X-Bodapi-Key` header, but does not show an API hostname that can be used directly. Passing that relative target to cURL by itself fails because it has no host. The skeleton below preserves the documented route and uses an environment variable as a placeholder for the API host, plus an environment variable for the key. Confirm the host and full request format in the official Playground first. This is an example only; no API request is made here.

```bash
: "${BODAPI_BASE_URL:?Set this to the API host/base URL shown in the Playground}"
: "${BODAPI_KEY:?Set your Bodapi API key in your local environment}"

curl --request GET \
  "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-hashtag-hashtag-id/2878999" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

Replace `2878999` with the target `hashtag_id` if needed. Never commit a real key to a repository or publish it in documentation. The route and key header above come from this endpoint’s page; `BODAPI_BASE_URL` is a local placeholder added because the published example omits the hostname, not an officially published host value.

## What the response documentation does—and does not—say

The endpoint page lists response status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its only description of `200 OK` is that the request succeeded and returned the endpoint response payload. It shows no JSON response example, generic envelope, business-field list, or field types. Therefore, **the business response fields are not publicly documented on this page**; the documentation does not substantiate claims about specific video properties, metrics, or pagination cursors. Inspect the endpoint Playground’s response display and build parsing around responses you actually verify.

## Official links

- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-hashtag-hashtag-id)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) for product questions.

*Non-affiliation: TikTok is a trademark of its respective owner. This page describes a third-party Bodapi API endpoint and does not imply endorsement by TikTok.*
