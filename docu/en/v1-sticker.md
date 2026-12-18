# Enrich video workflows with sticker IDs: Bodapi `GET /v1/sticker`

When a content team already has sticker IDs from video data, Bodapi's `GET /v1/sticker` can look up effect information by those IDs. The endpoint page points readers to the `stickers` field in a video response as a place to find the IDs. One practical workflow is to pass those IDs into an internal content-analysis process and attempt to attach effect-related information to videos that use them.

## What the endpoint does

- **Method and path:** `GET /v1/sticker`
- **Documented purpose:** Look up effects information by sticker IDs. The page says to look at the `stickers` field in a video response for IDs.
- **Pagination:** The endpoint page shows no pagination parameters or pagination guidance.

The public page does not list the business fields returned by the lookup. Do not assume that effect names, creators, popularity metrics, or other attributes are included. Check the actual response and the official Playground before designing a parser.

## Request parameters and authentication

| Location | Parameter | Required | Type and documented details |
|---|---|---:|---|
| Query | `sticker_ids` | Yes | String; comma-separated IDs. The page shows `1108584,1108584` as both the example and default. |
| Header | `X-Bodapi-Key` | Yes | Bodapi API key. The page says to create or view a key under API keys in the dashboard. |

No path parameters are shown. The official code sample uses the relative path `/api/tiktok-mobile-video-api/v1/v1-sticker`, but does not include a hostname or full API base URL. Confirm the service URL in the endpoint Playground before setting `BODAPI_BASE_URL` below. Keep the key out of source code and public repositories.

```bash
# Set BODAPI_BASE_URL to the API base URL shown in the official Playground.
# BODAPI_KEY should come from your own Bodapi dashboard.
curl -G "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-sticker" \
  --data-urlencode 'sticker_ids=1108584,1108584' \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

This example uses the documented query field, header, and relative path, with environment variables as placeholders for the host and key. No authenticated request was run. The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`; it describes `200` as a successful request returning the endpoint payload.

## Response details and limits

The public endpoint page provides neither a response schema nor a business-response example. It says only that `200 OK` returns the endpoint response payload, without specifying its business fields. Review the Playground response before deciding how to parse the result.

The endpoint page lists a cost of **1 credit per call**. Check the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and quota details.

## Official documentation and contact

- [Read the official `GET /v1/sticker` endpoint page](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker)
- [View the TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [View plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi about API questions](https://bodapi.com/contact)

This article describes a third-party API offered by Bodapi. TikTok is a trademark of its respective owner. Bodapi is not affiliated with or endorsed by TikTok.
