# A practical follower-data workflow for TikTok creator research

Teams researching creator audiences, organizing potential collaboration accounts, or building internal community workflows may need to request follower data by user identifier. Bodapi describes `GET /v1/user/{user_id}/followers` as “User followers” and documents parameters for count, offset, and an IDs-only mode.

This guide is based on the [official documentation for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followers). It does not infer response fields from other endpoints.

## What the endpoint documents

The path parameter `user_id` may be a user's `uid` or `sec_uid`. Optional `count` and `offset` query parameters shape the request. The `ids_only` parameter selects whether the endpoint returns follower IDs only or full information. A creator-research team could use these options to plan batch requests or collect identifiers before a separate review step. The phrase “full information” does not establish a particular set of fields; the response schema is not published on this page.

## Published request parameters

| Location | Parameter | Required | Default | Page description |
|---|---|---:|---:|---|
| Path | `user_id` (string) | Yes | `6784563164518679557` | User ID; may be a `uid` or `sec_uid`. The page lists this as both the default and example value. |
| Query | `count` (integer) | No | `10` | The example value is `10`. |
| Query | `offset` (integer) | No | `0` | The page says that when a response has `has_more` equal to `1`, a `min_time` value is also available for the next request. |
| Query | `ids_only` (number) | No | Not shown | `1` returns follower IDs only; otherwise, the endpoint returns full information. The example value is `0`. |
| Header | `X-Bodapi-Key` (string) | Yes | Not shown | Bodapi API key. The page says to create or view a key under API keys in the dashboard. |

Authentication uses the required `X-Bodapi-Key` header. The product page says requests require a valid Bodapi API key associated with an active subscription plan. The endpoint page currently lists a cost of 1 credit per call; see the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan details.

## Request skeleton

The official example shows the relative path `/api/tiktok-mobile-video-api/v1/v1-user-user-id-followers/{user_id}` but does not show a complete hostname. The skeleton below follows that documented path form. Confirm the API base URL in this endpoint's Playground and replace the placeholders before making a request. This is a request template only; it does not send a request.

```bash
export BODAPI_BASE_URL='https://<API hostname shown in the Playground>'
export BODAPI_KEY='<your Bodapi API key>'
export USER_ID='<uid or sec_uid>'

curl -G "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-user-user-id-followers/$USER_ID" \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'ids_only=0' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

This verifiable call skeleton uses the path, query parameters, and header listed by the official page. It does not supply a real hostname or key. The page's cURL snippet uses a relative path and encloses `$BODAPI_API_KEY` in single quotes. Copied on its own, it has no hostname, and the shell will not expand the key variable inside those single quotes. Check the actual request URL and parameter details in the [official endpoint Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followers) before testing. No paid or credentialed request was made for this guide.

## Pagination and response limits

The documented default for `offset` is `0`. The endpoint page says that when `has_more` equals `1` in a response, a `min_time` value is also available for the next request. However, `min_time` is not listed in that page's query-parameter table. The page does not provide a complete next-page request example, so confirm how to pass pagination values in the Playground.

The page lists HTTP response codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description of `200` only says that the request succeeded and returned the endpoint response payload. The endpoint page publishes no follower response schema, JSON example, generic envelope, or named business fields. It documents the output-mode behavior of `ids_only`, but does not disclose the fields in a follower object beyond the reference to follower IDs.

## Official resources

- [Official endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followers)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) for product or integration questions.

This is an independent technical guide. TikTok and related marks belong to their respective rights holders. This guide is not affiliated with or endorsed by TikTok.
