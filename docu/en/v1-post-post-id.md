# Retrieve a TikTok video by ID: start with one known post

When a research or content operations team has already identified a video and wants to add it to an internal review queue, Bodapi’s TikTok Mobile Video & Social Data API provides `GET /v1/post/{post_id}`. The endpoint page labels it “Video by ID.” It does not publish the business fields in a successful response, so inspect the actual Playground response before mapping values into a workflow.

## A practical use case

A brand’s content research team can collect video IDs from its review process and query each selected post record for analyst review. This endpoint is documented for lookup by a known video ID. The page does not describe it as a search, paginated list, or comment endpoint; use the relevant endpoint documentation for those tasks.

## Request details documented by Bodapi

- **Method and operation path:** `GET /v1/post/{post_id}`.
- **Path parameter:** `post_id`, string, required. The page displays `6977747303692078337` as both its example and default value. Because the parameter is marked required, provide a post ID explicitly.
- **Query parameter:** `region`, optional, an Alpha-2 country code. The displayed example is `GB`; no default is shown.
- **Header:** `X-Bodapi-Key`, string, required. Bodapi says to create or view a key under API keys in the dashboard. The product page says requests need a valid Bodapi API key associated with an active subscription plan.
- **Authentication:** Pass the Bodapi API key in the `X-Bodapi-Key` header.
- **Pagination:** The endpoint page lists no pagination parameters or pagination behavior.
- **Credit note:** The endpoint page lists 1 credit per call. See the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and billing details.

## Request example

The endpoint page’s cURL snippet uses a relative route and does not show a complete hostname. This skeleton preserves the documented route and takes the API host from the Playground or dashboard. It uses an environment-variable placeholder for the key and does not contain credentials or send a request.

```bash
curl --get "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-post-post-id/6977747303692078337" \
  --data-urlencode 'region=GB' \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

The `post_id` and `region` values come from the official page. Check the endpoint [Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id) for the current runnable snippet and request host before setting `BODAPI_BASE_URL`. Omit the `--data-urlencode` line if you do not need to specify a region. The shell syntax was checked statically; no real key was used and no API request was made.

## Published response information and field limits

The page lists response codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200 OK` only says that the request succeeded and returned the endpoint response payload. The page provides no response example or schema and names no business fields inside the payload. This article therefore does not claim that fields such as a caption, author, engagement counts, timestamp, or URL are returned. Inspect the Playground response before designing a field mapping.

## Official links and contact

- [Product page: TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-post-id)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) to discuss product or data needs.

Bodapi is a third-party service. It is not affiliated with, endorsed by, or sponsored by TikTok.