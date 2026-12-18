# Search TikTok music by text with Bodapi’s music endpoint

When a content or market-research team needs to look up music using a text query, Bodapi’s TikTok Mobile Video & Social Data API provides a dedicated music-search endpoint. The official page describes text-based music search; check the Playground for the actual result fields before building workflows around them.

- [Product page: TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [This endpoint: GET /v1/search/music](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-music)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

## A practical use case

A content team can search with a campaign term, brand name, or another text clue while researching music for a publishing plan. The `filter_by` option selects all matches, titles, or creators. The `sort_type` option selects relevance, most used, most recent, shortest, or longest. Check the Playground to see whether returned results fit a specific research task.

## Endpoint and documented request parameters

- **Method and path:** `GET /v1/search/music`
- **Function:** Search music by text query.
- **Path parameters:** None listed on the official page.
- **Query parameters:**

| Parameter | Required | Type | Official default | Description |
| --- | --- | --- | --- | --- |
| `keyword` | Yes | string | `nike` (the page marks it required as well) | Query text. |
| `count` | No | integer | `10` | The page shows `10` as its example. |
| `offset` | No | integer | `0` | The page says a response with `hasMore` equal to `1` also has a `cursor` value for a next set. It does not list a `cursor` request parameter or specify how to continue pagination. |
| `region` | No | string | `GB` | Alpha-2 country code. |
| `filter_by` | No | string | Not shown | May be empty or set to `0` (All), `1` (Title), or `2` (Creators). |
| `sort_type` | No | string | Not shown | May be empty or set to `0` (Relevance), `1` (Most used), `2` (Most recent), `3` (Shortest), or `4` (Longest). |

- **Header:** `X-Bodapi-Key`, required. The documentation says to create or view a key under API keys in the dashboard.
- **Authentication:** Send the Bodapi API key in the request header.
- **Credit cost:** The endpoint page lists 1 credit per call. Check the [official plans page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and quota details.

## cURL example

This example uses the gateway host and request route shown in the official endpoint page. Set `BODAPI_KEY` in your shell environment before running it. The key is not embedded in the article or URL.

```bash
curl -G 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-search-music' \
  --data-urlencode 'keyword=nike' \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'region=GB' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

The values `nike`, `10`, `0`, and `GB` are the example values displayed on the endpoint page. Add `filter_by` or `sort_type` if needed. The endpoint Playground requires sign-in to send a live request and view its response. No API request was sent for this article.

## What the public response documentation shows

The endpoint page lists `200 OK` and describes it as a successful request that returned the endpoint response payload. It provides no response schema for music results and shows no JSON response example. The business fields in the music results are therefore not publicly specified. Do not assume that fields such as a track title, creator, music ID, or usage count are returned.

The pagination note says that when `hasMore` is `1`, a `cursor` value for a next set is also present. The page does not publish the response structure or explain how to use that value in a follow-up request. The request table lists `offset`, but not `cursor`.

The page lists response codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`; it provides a text description only for `200`.

## Plans and contact

Read the [product page](https://bodapi.com/apis/tiktok-mobile-video-api) for the API overview and the [plans and pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for current plan information. For integration or data questions, [contact Bodapi](https://bodapi.com/contact).

**Non-affiliation notice:** TikTok is mentioned only to identify the platform associated with this data service. This service is provided by Bodapi; this article does not imply endorsement by or affiliation with TikTok.
