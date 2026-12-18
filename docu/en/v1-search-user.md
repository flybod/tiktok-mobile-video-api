# Find TikTok Users by Keyword: A Guide to `GET /v1/search/user`

Need to research TikTok users around a brand, topic, or name? Bodapi’s TikTok Mobile Video & Social Data API offers a text-query user-search endpoint with optional filters for username matching, verified profile type, and follower-count ranges. It can serve as an entry point for building a candidate list for further review. The official page does not publish the user-profile fields returned, so check the Playground first to confirm that the response contains the information your workflow needs.

## What the endpoint does

This endpoint searches users by text query. For example, a market research team could start a candidate list for a topic by submitting a keyword, then optionally narrow the query by where the keyword is used, profile type, or follower-count range. The public documentation confirms these request filters, but does not specify search ranking, coverage, or the business fields included in user results. Do not treat those details as guaranteed.

## Request details published by Bodapi

- **HTTP method and path:** `GET /v1/search/user`
- **Query parameters:**
  - `keyword` (string, required): Search term. The page also shows `nike` as its default and example; because the parameter is marked required, provide it explicitly.
  - `count` (integer, optional, default `10`): The page does not further define its meaning or accepted limits.
  - `offset` (integer, optional, default `0`): The page says that if a response has `hasMore` equal to `1`, it also has a `cursor` value for a next set. However, `cursor` is not listed as a request parameter, and the page does not explain how it relates to `offset`. Verify the actual next-page request in the Playground.
  - `other_pref` (string, optional): May be empty or `USERNAME`, described as using the keyword in the username.
  - `profile_type` (string, optional): May be empty or `VERIFIED`, described as filtering by verified profile type.
  - `follower_count` (string, optional): May be empty or one of the documented range codes: `ZERO_TO_ONE_K` (0 to 1k), `ONE_K_TO_TEN_K` (1k to 10k), `TEN_K_TO_ONE_H_K` (10k to 100k), or `ONE_H_K_PLUS` (100k+).
- **Header:** `X-Bodapi-Key` (string, required): Bodapi API key.
- **Authentication:** Send the API key in the `X-Bodapi-Key` header. Keep the key in an environment variable; do not hard-code or share a real key.
- **Call cost shown on the endpoint page:** 1 credit/call. Refer to the official plans page for plan and other billing details.

## cURL skeleton

The official endpoint page shows a cURL request with the relative path `/api/tiktok-mobile-video-api/v1/v1-search-user`. It does not provide a complete host address that can be used as-is. Also, single quotes around `$BODAPI_API_KEY` in a shell prevent environment-variable expansion. The following is a verifiable request-format skeleton that does not send a request: first confirm the API host in the official endpoint Playground and set it as `BODAPI_BASE_URL`. The example uses only a placeholder environment variable for the key.

```bash
: "${BODAPI_BASE_URL:?Confirm the API host in the official Playground and set it first}"
: "${BODAPI_KEY:?Set your Bodapi API key in your local environment}"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-search-user" \
  --data-urlencode 'count=10' \
  --data-urlencode 'offset=0' \
  --data-urlencode 'keyword=nike' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

This is only a request-format skeleton; it is not executed here and does not assert a verified API host. To use optional filters, add the corresponding query parameters as shown in the official Playground.

## Response information and limits

The endpoint page lists HTTP response codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200` says only that the request succeeded and returned the endpoint response payload. The page provides no response example or response schema, and publishes no business fields inside `data`. The structure, names, and types of returned user-result fields are therefore **not publicly specified**. Do not assume that the response includes a username, user ID, follower count, verification flag, or any other particular profile field.

The page’s pagination note mentions `hasMore` and `cursor` in a response, but does not show their complete response structure or explain how to pass `cursor` in a subsequent request. Use the official endpoint Playground linked below to inspect the actual request and response formats.

## Official links and next steps

- [Endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-user)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact): contact the official team with data requirements.

**Non-affiliation notice:** TikTok is a trademark of its respective owner. This page describes a third-party API offered by Bodapi and does not imply any partnership, endorsement, or official affiliation with TikTok.
