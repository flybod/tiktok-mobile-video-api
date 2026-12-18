# Retrieve TikTok user information by ID with Bodapi

For creator research or content operations workflows that start with a known user ID, Bodapi's TikTok Mobile Video & Social Data API documents `GET /v1/user/{user_id}` as a user-information lookup. The endpoint page says the ID can be a `uid` or `sec_uid`. It does not publish the returned profile fields, so inspect the response in the official Playground before building field-dependent logic.

## A practical workflow

A team could pass an account ID from an internal review queue to this endpoint and route the resulting payload to a human review or its own research workflow. The public documentation does not specify whether the payload includes a profile image, follower count, bio, or any other particular field. Confirm the actual response in the Playground before relying on a field.

This endpoint looks up user information by ID. The product lists follower, following, and username lookups as separate endpoints; their functionality should not be assumed to appear in this endpoint's response.

## Documented request

- **Method and path:** `GET /v1/user/{user_id}`
- **Path parameter:** `user_id`, required string. The documentation says it can be a `uid` or `sec_uid`. Its displayed example is a numeric ID; replace it with the target user's ID.
- **Query parameter:** `region`, optional Alpha-2 country code. The page displays `GB` as both its default and example value.
- **Authentication header:** `X-Bodapi-Key` is required. The page says to create or view the key under API keys in the dashboard. The product page says requests require a key associated with an active subscription plan.
- **Pagination:** The endpoint page lists no pagination parameters or pagination rules.

The page shows this request path and header pattern:

```text
GET /api/tiktok-mobile-video-api/v1/v1-user-user-id/{user_id}?region=GB
X-Bodapi-Key: $BODAPI_KEY
```

The published cURL example uses a relative path and does not specify a public host name for a standalone command. This skeleton retains the documented route and uses a host-name placeholder. Set `BODAPI_BASE_URL` to the API host provided for your account, and check the Playground for the complete request format. The example was checked against the displayed path, query parameter, and header; it was not executed and uses no real key.

```bash
export BODAPI_BASE_URL="<API host provided by Bodapi>"
export BODAPI_KEY="<API key stored securely in your environment>"
USER_ID="<uid or sec_uid>"

curl -X GET "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-user-user-id/$USER_ID?region=GB" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

If `region` is omitted, the documented default is `GB`. Replace `user_id` with an actual user ID; do not send the angle-bracket placeholders literally.

## What the response documentation confirms

The endpoint page says `200 OK` means the request succeeded and returned the endpoint response payload. It also lists `401`, `402`, `403`, `422`, `423`, `429`, and `502`, without defining each code there.

The page publishes no response example or business-field schema. The business fields inside the user-information payload are **not publicly specified**. The documentation therefore does not establish particular fields, types, nested structures, or field coverage. It also gives no pagination response details.

The endpoint page lists a cost of 1 credit per call. Check the official pricing page for plan and billing terms that apply to your account.

## Official links

- [Endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

Before integrating, review the request controls and response in the Playground. For account or integration questions, [contact Bodapi](https://bodapi.com/contact).

*TikTok is a trademark of its respective owner. This page describes a third-party API from Bodapi and does not imply affiliation with or endorsement by TikTok.*
