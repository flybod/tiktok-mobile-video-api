# Look Up Live Information by Room and User ID with TikTok Mobile Video API

When an operations or data team already has a live room identifier and its associated user identifier, a repeatable lookup endpoint can give that workflow a clear REST integration point. Bodapi lists `GET /v1/live/info` among the live endpoints in its TikTok Mobile Video & Social Data API. The endpoint requires both a room ID and a user ID. Its public page does not publish the business fields in the response, so this guide stays within the documented contract rather than guessing what live attributes are returned.

## A practical use case

A team may have `room_id` and the related account's `user_id` in an internal workflow and want to query information associated with that room, then decide how to handle the actual response after reviewing it. This is an integration example, not a claim that the endpoint returns particular fields, covers particular live streams, or determines a stream's status.

## Official endpoint and documented request

- **Method and documented route:** `GET /v1/live/info`
- **Query parameters:** `room_id` (required string; the user's room ID; the documentation says it can be obtained from a user-info response) and `user_id` (required string; the user's numeric ID; the documentation says it can be obtained from a user-info response).
- **Header:** `X-Bodapi-Key` (required string; create or view a key under API keys in the dashboard). The product page also says requests require a Bodapi API key associated with an active subscription plan.
- **Path parameters, defaults, and request body:** The endpoint page lists no path parameters, defaults, or request body.
- **Pagination:** No pagination parameters or instructions are shown on the page. Do not assume a cursor or page-number format.

The official request example shows the relative request path `/api/tiktok-mobile-video-api/v1/v1-live-info`, with the two query parameters and the authentication header. It does not show the host name for that request path. The cURL skeleton below uses that documented relative path. Before running it, confirm the API host in the Bodapi dashboard or endpoint Playground and set the environment variables locally. This example uses placeholders only; no request was sent.

```bash
export BODAPI_API_BASE_URL="<API host confirmed in the dashboard or Playground>"
export BODAPI_KEY="<your API key>"
export ROOM_ID="<live room ID>"
export USER_ID="<numeric user ID>"

curl --get "${BODAPI_API_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-live-info" \
  --data-urlencode "room_id=${ROOM_ID}" \
  --data-urlencode "user_id=${USER_ID}" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

The structure follows the relative path, required parameter names, and authentication header in the official example. Because the page does not provide the host name, set `BODAPI_API_BASE_URL` only after confirming it in the dashboard or Playground. The endpoint page lists `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502` as possible response status codes. Its description of `200` says only that the request succeeded and returned the endpoint response payload; no further meanings are inferred here.

## Response information and limits

The endpoint page provides no readable response example or business-field schema; the Playground response area appears in a loading state. Therefore, **the business fields in the response payload are not publicly specified**. The public documentation does not support claims that the response includes live status, a title, viewer counts, host details, or any other specific field. Check the official Playground for current parameter details and visible response information before writing a parser against an observed payload.

The endpoint page currently displays a cost of **1 credit per call**. See the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plans, credits, and current billing information.

## Official resources

- [Open the official `/v1/live/info` endpoint documentation](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-info)
- [View the TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [View official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

For help confirming the API host, clarifying parameters, or discussing an integration workflow, contact Bodapi through its [contact page](https://bodapi.com/contact). Actual availability and use remain subject to the official documentation and account plan.

*Non-affiliation notice: TikTok is referenced only to identify the data API use case. This article does not imply that Bodapi is authorized, partnered with, or endorsed by TikTok.*
