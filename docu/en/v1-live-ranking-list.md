# Retrieve a TikTok live ranking list by room and user ID

Bodapi’s `GET /v1/live/ranking/list` endpoint retrieves an available live ranking list. A research or analytics team can use it as one lookup in a live-stream monitoring workflow, then inspect the actual payload before deciding what to analyze. The public documentation does not disclose ranking-item fields, so it does not establish that the response includes rank positions, creator profiles, or engagement metrics.

## Endpoint and request parameters

- Method and path: `GET /v1/live/ranking/list`
- `room_id`: Required query parameter, string. The documentation describes it as the user’s room ID and says it can be obtained from a user-info response. The page’s example is `7300624451387869995`.
- `user_id`: Required query parameter, string. The documentation describes it as the user’s numeric ID and says it can be obtained from a user-info response. The page’s example is `7283609883211334699`.
- `X-Bodapi-Key`: Required request header. Use a Bodapi API key. The product page says requests require a key associated with an active subscription plan.
- Path parameters: None.
- Optional parameters or defaults: None are listed on the endpoint page.
- Pagination: No pagination parameters or behavior are documented on the page.

The endpoint page lists a cost of 1 credit per call. Check the [official plans and pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and credit details.

## Request example

The endpoint page’s example uses the relative route `/api/tiktok-mobile-video-api/v1/v1-live-ranking-list` and does not include a complete hostname. The example below retains that documented route and uses a placeholder base URL. Confirm the complete request address in the [official Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking-list) before setting `BODAPI_BASE_URL`. This command’s shell syntax was checked; no API request was sent.

```bash
curl --get "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-live-ranking-list" \
  --data-urlencode "room_id=7300624451387869995" \
  --data-urlencode "user_id=7283609883211334699" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

Provide the key through the `BODAPI_KEY` environment variable. The official sample encloses `$BODAPI_API_KEY` in single quotes, which makes a shell pass it literally instead of expanding it. The double-quoted header above expands the environment variable. Do not put a real key in source code.

## Response details and limits

The endpoint page lists a `200` success status and describes it as a successful request returning the endpoint response payload. It provides no response example or field schema and does not specify a generic envelope. The business fields in the ranking list, their types, ranking rules, and the format for an empty result are therefore not publicly documented. Inspect the current response in the Playground before designing a parser.

The page also lists status codes `401`, `402`, `403`, `422`, `423`, `429`, and `502`, but does not detail their response-body structures for this endpoint.

## Official links and contact

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking-list)
- [Official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) for product or integration questions.

Bodapi is a third-party API service. This article does not imply an affiliation with or endorsement by TikTok.