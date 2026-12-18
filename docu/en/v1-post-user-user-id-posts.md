# Read a TikTok user’s post feed for creator-content research

For a content research or social analytics workflow, a user-scoped post feed can provide an entry point for tracking a creator’s posts. A team can request the list for a selected user and pass the returned payload into its own search or analysis tools. The official endpoint page describes it as “User video feed.”

## What the endpoint does

The endpoint retrieves posts for a specified TikTok user. The user identifier can be a `uid` or `sec_uid`. The official endpoint page lists `GET /v1/post/user/{user_id}/posts` and requires a Bodapi API key in the `X-Bodapi-Key` request header.

A practical use is to request a creator’s post list for an internal content research tool. Which attributes the tool can analyze depends on the actual API response. The endpoint page does not publish a business-field schema for post objects.

## Request parameters published by Bodapi

| Location | Parameter | Required | Type | Default or note |
|---|---|---:|---|---|
| Path | `user_id` | Yes | string | User ID; may be a `uid` or `sec_uid`. The page also displays `208464585232822272` as Default and Example. Because the parameter is marked required, provide the target ID explicitly. |
| Query | `count` | No | integer | Default: `10`; Example: `10`. |
| Query | `offset` | No | integer | Default: `0`; Example: `0`. See the pagination note below. |
| Query | `region` | No | string | Alpha-2 country code; Example: `GB`. No default is listed. |
| Query | `with_pinned_posts` | No | string | Example: `1`. No default is listed. |
| Header | `X-Bodapi-Key` | Yes | string | Bodapi API key; the page directs users to the dashboard’s API keys area to create or view a key. |

The product page says requests require a valid API key associated with an active subscription plan. This endpoint page lists a cost of 1 credit per call; see the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and billing information.

## Pagination note

`count` and `offset` show defaults of `10` and `0`. The endpoint page’s description for `offset` says that when a response has `hasMore` equal to `1`, a `max_cursor` value is also available for the next set. The page does not explain how `max_cursor` maps to the next request’s `offset`, and it does not publish types or a complete pagination schema for these response values. See the [official Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-user-id-posts) for parameter details; running it requires signing in.

## cURL request skeleton

This example follows the Gateway address, request-path structure, and parameter examples shown on the official endpoint page. It only illustrates request syntax and is not executed here. Replace `YOUR_TIKTOK_USER_ID_OR_SEC_UID` with the target ID and set your own API key environment variable locally.

```bash
export BODAPI_KEY='YOUR_API_KEY'
USER_ID='YOUR_TIKTOK_USER_ID_OR_SEC_UID'

curl -X GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-user-id-posts/${USER_ID}?count=10&offset=0&region=GB&with_pinned_posts=1" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

The human-readable endpoint path is `/v1/post/user/{user_id}/posts`. The Gateway URL in the example follows the integration route published in the official documentation. The example values come from that page; they do not mean that defaults are listed for `region` or `with_pinned_posts`.

## Published response information and field limits

The official endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200 OK` only says that the request succeeded and returned the endpoint response payload. The page provides no JSON response example and lists no post-object or generic-envelope field schema.

The pagination note mentions `hasMore` and `max_cursor` in the response context, but publishes no types or complete field definitions for them. Beyond that note, post business fields are not publicly specified on this page. No author, caption, URL, timestamp, or engagement-count fields are inferred here.

## Official links

- [Endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-user-id-posts)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) for product or data inquiries.

Bodapi is a third-party API service. This article does not imply endorsement by TikTok.
