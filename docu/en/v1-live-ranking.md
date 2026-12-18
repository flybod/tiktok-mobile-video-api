# Add live-ranking lookups to your livestream operations workflow

Bodapi’s TikTok Mobile Video & Social Data API provides `GET /v1/live/ranking` to retrieve live ranking information. An operations team can schedule lookups for a target live room and route the returned payload into an internal review workflow. The endpoint page does not publish business response fields, so inspect the Playground response before deciding which metrics to store.

## Endpoint and request parameters

- **Method and path:** `GET /v1/live/ranking`
- **Query parameters:** `room_id`, `user_id`, and `rank_type` are all required strings. The page does not show optional parameters or defaults.
- `room_id` is the user’s room ID; the page says it can be obtained from a user-info response.
- `user_id` is the user’s numeric ID; the page says it can be obtained from a user-info response.
- `rank_type` identifies the ranking type; the page says it can be obtained from the response to the [`/v1/live/ranking/list` documentation](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking-list).
- **Authentication header:** `X-Bodapi-Key` is required. Create or view a key in the Bodapi dashboard.
- **Pagination:** The endpoint page does not document pagination parameters or rules.

## Request example

The official endpoint page’s example sends the request to the relative path `/api/tiktok-mobile-video-api/v1/v1-live-ranking` with the `X-Bodapi-Key` header. It does not show a directly reusable host name. The example below leaves the host as a placeholder; confirm the API host and full request URL in the official Playground before calling it. Parameter values match the published documentation example. No request is made here.

```bash
export BODAPI_BASE_URL="<API host shown in the Playground>"
export BODAPI_KEY="<your API key>"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-live-ranking" \
  --data-urlencode "room_id=7300624451387869995" \
  --data-urlencode "user_id=7283609883211334699" \
  --data-urlencode "rank_type=8" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

This follows the query fields and authentication header in the published example. Confirm the host and current parameter details in the [endpoint Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking). The endpoint page lists a cost of 1 credit per call; see the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and quota details.

## What the public response documentation covers

The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200` only says that the request succeeded and returned the endpoint response payload. The page provides no response example or business response schema, so fields in the ranking payload are not publicly specified. Do not assume that rank position, points, user details, or any other particular property is present. Inspect the actual Playground payload before designing parsing or storage logic.

## Official links

- [Product page: TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Endpoint documentation and Playground: GET /v1/live/ranking](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-ranking)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) to discuss data needs or integration questions.

This API is provided by Bodapi. It is not affiliated with or endorsed by TikTok. TikTok and related marks belong to their respective owners.
