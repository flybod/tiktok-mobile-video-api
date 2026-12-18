# Retrieve replies to a specific comment with Bodapi’s TikTok API

Need to bring replies to a known video comment into a discussion review or support workflow? Bodapi’s `GET /v1/post/{post_id}/comment/{comment_id}/replies` is documented for retrieving replies to a specified comment. The request requires a post ID and comment ID. The endpoint page also lists optional `count` and `offset` query parameters and an API-key header.

## A focused use case

An operations team could add a lookup for replies to a particular public video comment to its topic-monitoring process, then organize the discussion in its own systems. The endpoint’s published description is “Get comment replies.” The public documentation does not list the fields returned for each reply, so it does not establish that author, timestamp, or text fields are present.

This endpoint takes a known `post_id` and `comment_id`. Its page does not explain how to discover video or comment IDs, or promise a particular result coverage.

## Request details published by the endpoint page

| Location | Parameter | Required | Published detail |
|---|---|---:|---|
| HTTP method and path | `GET /v1/post/{post_id}/comment/{comment_id}/replies` | — | Route shown on the endpoint page |
| Path | `post_id` | Yes | `string`; page example: `7241898955607510274` |
| Path | `comment_id` | Yes | `string`; page example: `7244985003627741978` |
| Query | `count` | No | `number`; page example: `10`. No default is stated |
| Query | `offset` | No | `number`; page example: `0`. No default is stated |
| Header | `X-Bodapi-Key` | Yes | `string`; create or view the key under API keys in the Bodapi dashboard |

### Pagination note

The `offset` description says that when a response has `has_more` equal to `1`, a `cursor` value for the next set is also available. The public page does not list `cursor` as a query parameter or explain how to use it in a follow-up request. It also does not state defaults for `count` or `offset`. Check the endpoint Playground for the current parameter details.

## Request example

The official page’s cURL example uses `https://gateway.bodapi.com`, GET, the two path IDs, the `count` and `offset` query parameters, and the `X-Bodapi-Key` header. This example keeps that published route structure and replaces the IDs with placeholders. Provide the key through the `BODAPI_KEY` environment variable; do not hard-code a real key.

```bash
POST_ID="YOUR_POST_ID"
COMMENT_ID="YOUR_COMMENT_ID"
curl --request GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-post-id-comment-comment-id-replies/${POST_ID}/${COMMENT_ID}?count=10&offset=0" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

The example matches the HTTP method, path-parameter order, query parameters, and authentication header shown on the official page. It was checked for local shell syntax only; no API request was sent. Set `BODAPI_KEY` in the runtime environment and replace both ID placeholders before calling the endpoint. For the current Playground parameter details, see the [official endpoint documentation](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comment-comment-id-replies).

## Response information and field limits

The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200 OK` says only that the request succeeded and returned the endpoint response payload. The page publishes no business-response schema or response example. Fields and types for individual comment replies are therefore not publicly specified. `has_more` and `cursor` appear only in the pagination prose, without a complete response structure or type definitions.

The interactive Playground says a user must sign in to send a live request and see its response. This article does not invent a JSON payload or turn the pagination note into an undocumented response schema.

## Official links and contact

- [Official endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id-comment-comment-id-replies)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

For questions about this endpoint or an integration, contact Bodapi through its [official contact page](https://bodapi.com/contact).

*TikTok is a trademark of its respective owner. This article does not claim that Bodapi is affiliated with, sponsored by, or endorsed by TikTok.*