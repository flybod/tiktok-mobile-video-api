# Observe Live Activity with `GET /v1/live/feed`

Teams that periodically monitor livestream activity by market can use a live-feed request as an entry point to an internal research or monitoring workflow: request a feed, then use the documented continuation hints for a subsequent request. What can be analyzed depends on the payload actually returned; the endpoint name alone does not establish which livestream attributes are available.

## What the endpoint does

Bodapi's endpoint page describes this operation as **Get live feed**. It exposes a livestream feed through the TikTok Mobile Video & Social Data API at `GET /v1/live/feed`. The page documents one optional region filter and two optional continuation parameters.

This is not the live-ranking endpoint. Consult the product's other live endpoints separately if rankings are the requirement. The page makes no claim about market coverage, specific livestream fields, refresh frequency, or availability.

## Request details

- **HTTP method and path:** `GET /v1/live/feed`
- **Gateway URL shown in the official example:** `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed`
- **Authentication:** A `X-Bodapi-Key` request header is required. The example below reads the key from `$BODAPI_KEY`; do not hard-code a real key or commit it to source control.
- **Path parameters:** None.

| Location | Parameter | Type | Required | What the official page says |
|---|---|---|---|---|
| Query | `region` | string | No | Alpha-2 country code; example: `GB`. No default is stated. |
| Query | `max_time` | string | No | Unix timestamp; use the `extra.max_time` value from a previous response. Example: `1700573843637`. |
| Query | `draw_room_id` | string | No | Use the first livestream ID in the initial feed response, `data[0].id_str`. Example: `7300624451387869995`. |
| Header | `X-Bodapi-Key` | string | **Yes** | Create or view an API key in the Bodapi dashboard. |

### Pagination notes

The endpoint page does not name generic `page`, `limit`, or `cursor` parameters. Instead, its descriptions say that a later request can use `extra.max_time` from the prior response and `data[0].id_str` from the initial response as `max_time` and `draw_room_id`, respectively. Both are optional in the parameter table. Because the public page does not publish a response schema, inspect an actual response in the Playground before assuming these values are present.

## cURL example

This example uses the complete gateway URL and parameter format displayed on the endpoint page. The query values are the page's examples; they are not a claim that live data has been checked. The example is not executed and contains no real API key.

```bash
export BODAPI_KEY="YOUR_API_KEY"

curl -X GET 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed?region=GB&max_time=1700573843637&draw_room_id=7300624451387869995' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

For an initial request, `max_time` and `draw_room_id` are optional; you may send only `region` or omit query parameters. Use the [official endpoint page and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-feed) to inspect interactive parameters and a complete runnable example. No real key was used, and no paid or production API request was made.

## Publicly documented response—and its limits

The official page lists `200 OK` and says that a successful request returns the endpoint response payload. It also lists status codes `401`, `402`, `403`, `422`, `423`, `429`, and `502`. The public page provides no response JSON example or field schema. The Playground response panel says to sign in to send a live request and view its response.

Accordingly, **livestream business fields, the response envelope, array structure, empty-result behavior, and the specific bodies for the listed status codes are not disclosed on the public page**. Apart from the pagination descriptions referencing `extra.max_time` and `data[0].id_str`, no response fields should be inferred. Check the payload in the Playground before designing parsing, storage, or error handling.

## A practical use case

A market-research team could request the live feed periodically using a country code, store whatever content the API actually returns in its own observation workflow, and use the two documented values for continuation when present. This can provide an integration point for internal livestream research; the documentation does not promise fields such as viewer counts, creator profiles, or live titles. Base any analysis on the observed response, not on assumed fields.

## Official links and next step

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-feed)
- [Official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans) (refer to the current page; the endpoint page lists this call at 1 credit/call)
- [Contact Bodapi](https://bodapi.com/contact) for product, integration, or requirements questions.

*Non-affiliation note: TikTok is a trademark of its respective owner. This document describes a third-party Bodapi API and does not imply sponsorship, endorsement, or affiliation with TikTok.*
