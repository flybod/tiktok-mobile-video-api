# Query a TikTok user's playlists with one endpoint

`GET /v1/user/{user_id}/playlist` retrieves a user's playlists. It can fit a creator-research tool or a content-operations workflow: submit an account identifier, make the request, and route the returned payload for downstream review. The official documentation does not publish the playlist object's fields, so an integration should not assume which playlist details the response contains.

## Endpoint and request details

- **Method and path:** `GET /v1/user/{user_id}/playlist`
- **Path parameter:** `user_id`, required string. The documentation says it can be a `uid` or `sec_uid`. The page also lists default `6784563164518679557` and example `6896921279983977474`.
- **Query parameter:** `offset`, optional integer, default `0`; the example is `0`.
- **Request header:** `X-Bodapi-Key`, required. The page says to create or view a key under API keys in the dashboard.
- **Authentication:** Send a Bodapi API key in the request header. The product page says requests require a key associated with an active subscription plan.

The endpoint page shows the relative request route `/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist/{user_id}`. The example below follows that documented route and reads the API key from an environment variable. Set `BODAPI_BASE_URL` to the API service address shown in the endpoint Playground; the official example provides a relative route rather than a full service URL.

```bash
curl -X GET "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist/6896921279983977474?offset=0" -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

This is a request-format example only; it does not make a request. It uses the sample user ID and `offset=0` shown on the official page and contains no real key. Check the service address and parameter details in the official Playground before running it with your own environment variables.

## Pagination and response limits

The endpoint page's `offset` note says that when the response parameter `has_more` is `1`, a `min_time` value is also available for the next request. However, `min_time` is not listed among the page's query parameters. The page does not specify its type, where to pass it, or the exact pagination rules. Check those details in the Playground before implementing pagination.

The public page says `200 OK` means the request succeeded and returned the endpoint response payload. It provides no response example or business response schema, so playlist data fields are not publicly specified. The page also lists status codes `401`, `402`, `403`, `422`, `423`, `429`, and `502`, without defining their response bodies. The endpoint page lists a cost of 1 credit per call; see the [pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and billing details.

## Official resources and contact

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)

For parameter questions or data inquiries, contact the Bodapi team through the [contact page](https://bodapi.com/contact).

*TikTok is a trademark of its respective owner. This article is independent and is not affiliated with or endorsed by TikTok.*
