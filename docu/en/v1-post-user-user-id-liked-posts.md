# Build research workflows around liked videos with Bodapi’s TikTok endpoint

`GET /v1/post/user/{user_id}/liked_posts` is described as a feed of videos liked by a specified user. A content research or social analytics team could use it as a user-level input to its review workflow. The official page does not publish response business fields, so integrations should not assume which video or user attributes are returned.

## Endpoint and request parameters

- **Method and path:** `GET /v1/post/user/{user_id}/liked_posts`
- **Path parameter:** `user_id` is a required string. The page says it can be a `uid` or `sec_uid`. It also displays a default value of `6784563164518679557` and an example value of `6546356850533602319`; the path parameter remains required in a request.
- **Query parameters:** `count` is an optional integer with a default and example of `10`. `offset` is an optional integer with a default and example of `0`.
- **Authentication header:** `X-Bodapi-Key` is a required string. Create or view a key in the API keys area of the Bodapi dashboard.

The pagination note says that when a response has `hasMore` equal to `1`, it also has a `max_cursor` value for the next set. The published query parameter list contains only `count` and `offset`; the page does not explain how to pass `max_cursor` in a subsequent request.

## cURL request skeleton

The official example displays the gateway host `https://gateway.bodapi.com`. This skeleton follows its published route format and uses environment-variable placeholders. It is an example of request construction, not a request executed on your behalf.

```bash
export BODAPI_KEY="YOUR_API_KEY"
export USER_ID="YOUR_USER_ID"

curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-post-user-user-id-liked-posts/${USER_ID}?count=10&offset=0" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

Double quotes allow the shell to expand the key variable. Set valid variables locally before running the command. The official Playground is also available; sign in there to inspect or run a request and confirm parameter details.

## What the published response information covers

The endpoint page describes the feature as a “User liked video feed” and lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. For `200`, it says that the request succeeded and returned the endpoint response payload.

The page provides no response JSON example or business-field schema. `hasMore` and `max_cursor` appear only in the pagination note; the response structure and video fields are otherwise not disclosed. Confirm the payload through the official Playground or an authorized live request before building a parser.

## Product and contact links

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-post-user-user-id-liked-posts)
- [Product pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) to discuss integration or business needs.

This article covers a third-party API provided by Bodapi and does not imply endorsement by or affiliation with TikTok. TikTok is a trademark of its respective owner.
