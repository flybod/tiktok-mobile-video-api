# Look Up a TikTok Live Event by ID with Bodapi

When a workflow already has a live event ID, Bodapi’s `GET /v1/live/event/{event_id}` endpoint provides a lookup for that event. The official endpoint page describes its function as “Get live event info by ID.”

## A practical use case

A team might store a live event ID in an internal operations dashboard and add a lookup step to its workflow. The endpoint can serve as that lookup entry point. What the dashboard can display depends on the returned payload. The public endpoint page does not document business response fields, so an integration should not assume it returns a title, creator details, viewer counts, or any other specific item.

The documentation says `event_id` can be obtained from user info. A workflow that does not yet have an event ID can consult the relevant user-info endpoint first, then pass the ID to this lookup.

## Request details published by Bodapi

| Type | Name | Requirement | Details |
| --- | --- | --- | --- |
| Method and path | `GET /v1/live/event/{event_id}` | — | Looks up a live event by ID |
| Path parameter | `event_id` (string) | Required | Live event ID; the page’s example is `7295967245652459563`, and it says the ID can be obtained from user info |
| Header | `X-Bodapi-Key` (string) | Required | Bodapi API key; create or view one in the account dashboard |
| Query parameters | Not listed | — | The endpoint page shows no query parameters |
| Request body | Not listed | — | The endpoint page shows no request body |
| Pagination | Not listed | — | The endpoint page does not describe pagination parameters or behavior |

The product page says requests require a Bodapi API key associated with an active subscription plan. This endpoint page specifies the `X-Bodapi-Key` header. The endpoint page currently lists a cost of 1 credit per call; consult the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and billing details.

## Request example

Bodapi’s documentation shows this gateway route: `https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-event-event-id/{event_id}`. The example below keeps the key in the `BODAPI_KEY` environment variable. Double quotes allow a POSIX-style shell to expand the variables. Replace `YOUR_EVENT_ID` with an event ID before making a request.

```bash
EVENT_ID="YOUR_EVENT_ID"
curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-event-event-id/${EVENT_ID}" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

Set `BODAPI_KEY` in the shell environment; do not hard-code it in a script or commit it to a repository. This example’s route, required header, and shell variable expansion were checked against the official documentation. No API request was sent and no key was used. For an interactive check of the endpoint parameters, use the [official endpoint page and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-event-event-id).

## Response details and field limits

The official page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description of `200` says the request succeeded and returned the endpoint response payload. The page provides no response example or response-field schema, and it does not disclose the business fields inside any payload. This article therefore does not infer field names, types, or available content.

## Official links

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation and Playground for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-live-event-event-id)
- [Product pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) for product questions.

*Non-affiliation note: Bodapi is a third-party service. This article does not imply endorsement by or affiliation with TikTok.*
