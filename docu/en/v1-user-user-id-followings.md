# Explore a TikTok account’s following list with a user ID

Bodapi’s `GET /v1/user/{user_id}/followings` endpoint requests the following list for a TikTok user ID. It offers a choice between returning following IDs only and requesting full information. The public endpoint page does not define the business fields in that information, so check the official Playground before building a schema-dependent integration.

## A practical use case

A market research or content operations team could use this endpoint as an initial step in an account-relationship review. The team can request a target account’s followings, then decide which accounts merit further analysis. The endpoint documents a following-list use; it does not specify unpublished profile fields or establish permission for any particular downstream use.

## Request details published by Bodapi

- **Method and path:** `GET /v1/user/{user_id}/followings`
- **Path parameter `user_id`: required, string.** Bodapi says it can be a `uid` or `sec_uid`. The page also displays `6784563164518679557` as an example/default value; substitute the intended account ID.
- **Query parameter `count`: optional integer; default `10`.**
- **Query parameter `offset`: optional integer; default `0`.** The description says that if a response has `has_more` equal to `1`, it also has a `min_time` value for the next request. The page does not explain how `min_time` maps to `offset` or give the exact follow-up request format.
- **Query parameter `ids_only`: optional number.** Set it to `1` to return only following IDs; otherwise the endpoint returns full information. No default is shown for this parameter; the request example uses `0`.
- **Header `X-Bodapi-Key`: required.** Use a Bodapi API key. The product page says requests require a valid key associated with an active subscription plan.
- **Request body:** The endpoint page lists no request-body parameters for this GET request.

## cURL request skeleton

The official endpoint page shows a relative cURL route rather than a complete API hostname. This skeleton uses the documented method, canonical endpoint path, parameters, and authentication header. Set `BODAPI_BASE_URL` to the API host shown in Bodapi’s Playground. Keep the key in an environment variable rather than source code.

```bash
export BODAPI_BASE_URL="<API host shown in the Playground>"
export BODAPI_KEY="<your Bodapi API key>"
export USER_ID="<TikTok user uid or sec_uid>"

curl --get "${BODAPI_BASE_URL}/v1/user/${USER_ID}/followings" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}" \
  --data-urlencode "count=10" \
  --data-urlencode "offset=0" \
  --data-urlencode "ids_only=0"
```

This is a request skeleton, not a claim about the API hostname. Use the [official endpoint page and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-followings) to confirm the runnable URL, pagination details, and response.

## What the public response documentation says

The endpoint page lists `200` as the success status alongside several error status codes, but it publishes no response schema or complete response example. The business fields, field types, and nested structure of the following-account information are therefore not publicly specified here. This article does not invent them.

The pagination note names `has_more` and `min_time`: when `has_more` is `1`, a `min_time` value is available for the next request. That note is not a complete response schema. The page does not describe the rest of the response structure, so use the Playground to inspect the current response.

## Product, pricing, and contact

See the [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api) for the product scope and the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for current plan information. For questions about fields or integration, contact Bodapi through its [contact page](https://bodapi.com/contact).

Bodapi is a third-party service and is not affiliated with or endorsed by TikTok.