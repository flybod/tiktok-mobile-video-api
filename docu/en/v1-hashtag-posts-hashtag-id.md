# Explore TikTok videos by hashtag ID with a focused API request

When a content team wants to examine videos associated with a known hashtag ID, Bodapi’s TikTok Mobile Video & Social Data API provides `GET /v1/hashtag/posts/{hashtag_id}`. Teams can connect the endpoint to their own research or monitoring workflow, then assess whether the actual response fits their analysis needs.

## What the endpoint does

The endpoint page describes this operation as searching videos by hashtag ID. A content strategy team, for example, can query a known hashtag ID and evaluate the returned data in its own system. The public documentation does not specify the video-object schema, so integrations should not assume particular video attributes are present.

- **Method and path:** `GET /v1/hashtag/posts/{hashtag_id}`
- **Required path parameter:** `hashtag_id`, a string. The page shows `2878999` as its example and displayed default.
- **Query parameters:** `count`, optional integer, default `10`; `offset`, optional integer, default `0`; `region`, optional string, with `GB` as the example and an Alpha-2 country/region code as its description. No default is shown for `region`.
- **Authentication header:** `X-Bodapi-Key`, required. The product page says requests need a Bodapi API key associated with an active subscription plan.

The endpoint page currently lists a cost of 1 credit per call. See the [current plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for the published plan information.

## Request example

The official endpoint page’s request snippet uses the relative route `/api/tiktok-mobile-video-api/v1/v1-hashtag-posts-hashtag-id/2878999` and does not include a host in that snippet. Its key placeholder is enclosed in single quotes, which would not expand a shell environment variable if copied as-is. The example below retains the documented relative route and uses double quotes for shell expansion. Set `BODAPI_BASE_URL` to the Bodapi host that serves this route; the page does not publish that host in its snippet. Use the endpoint-page Playground to inspect the generated request details before testing.

```bash
export BODAPI_BASE_URL="<Bodapi host>"
export BODAPI_KEY="<your API key>"

curl -G "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-hashtag-posts-hashtag-id/2878999" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "region=GB" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

This example uses the page’s sample ID, displayed defaults, and sample region. The host must match the actual Bodapi call entry point shown in the Playground; this article does not execute the request or include a real key. The endpoint page lists the canonical endpoint path as `/v1/hashtag/posts/{hashtag_id}` as well as a Playground route. Use the Playground to confirm the complete host and production request URL.

The pagination note says that if a response has `hasMore` equal to `1`, a `cursor` value for the next set is also available. The page also lists `offset` as an optional integer query parameter, but it does not explain how to pass `cursor` on a subsequent request or show the types, locations, or response structure for either value. Check the Playground for available parameters and the live response format.

## Published response information and field limits

The endpoint page lists `200 OK` and says that a successful request returns the endpoint response payload. It provides neither a response example nor a business-response schema. The video list and its business fields are therefore not publicly specified. `hasMore` and `cursor` appear only in the pagination note; the page does not show their containing object, full types, or other response fields. Do not infer video attributes, ordering, or additional pagination behavior from that note.

The page also lists status codes `401`, `402`, `403`, `422`, `423`, `429`, and `502`. It does not expand their response bodies on this endpoint page.

## Official links and contact

- [Open the official endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-hashtag-posts-hashtag-id)
- [View the TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [View current plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- For inquiries, visit [Bodapi’s contact page](https://bodapi.com/contact).

Bodapi is a third-party API service and is not affiliated with, endorsed by, or sponsored by TikTok.