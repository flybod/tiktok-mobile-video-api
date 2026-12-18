# Retrieve Videos for a TikTok Playlist by ID

When a research or content workflow starts with a known playlist, Bodapi documents `GET /v1/user/{user_id}/playlist/{playlist_id}/videos` as the endpoint for requesting videos by playlist ID. The endpoint page does not publish the business fields returned in the response.

## A focused playlist lookup

A content research team could use a known user and playlist identifier to make a playlist-scoped request, then feed the response into its own review or archival workflow. The documented function is limited to requesting videos by playlist ID. The page does not promise particular video metadata or state the coverage of playlist contents.

## Request details published by the endpoint page

| Type | Parameter | Published details |
|---|---|---|
| Method and path | `GET /v1/user/{user_id}/playlist/{playlist_id}/videos` | Described as videos by playlist ID. |
| Path | `user_id` | Required string. The description says the user's ID can be a `uid` or `sec_uid`. The field display shows default `6784563164518679557` and separately gives example `6896921279983977474`. |
| Path | `playlist_id` | Required string; example `6974449062670027522`. No default is shown. |
| Query | `offset` | Optional number; example `0`. No default is explicitly labeled. |
| Header | `X-Bodapi-Key` | Required. Create or view a key in the Bodapi dashboard. |

The page publishes `offset` as its only pagination-related parameter. It does not list a page size, total count, next-page marker, or cursor, so the full pagination procedure is not specified there. The `user_id` field is marked required while also displaying a default. For an integration, provide the intended user's ID explicitly and check the current parameter definition in the official Playground.

## Request skeleton

The official example shows a relative request path beginning with `/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id-videos/`, followed by the two path values in order. That example does not include an API host. The following verifiable skeleton follows the published relative route. Set the base URL from the official Playground before using it. This example is not executed and contains no real key.

```bash
# Set these values using the official Playground and your own environment.
# BODAPI_BASE_URL is the Bodapi API base for the published request path.
export BODAPI_BASE_URL="<API base URL from the official Playground>"
export USER_ID="<uid or sec_uid>"
export PLAYLIST_ID="<playlist_id>"
export BODAPI_KEY="<your API key>"

curl -G "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id-videos/${USER_ID}/${PLAYLIST_ID}" \
  --data-urlencode "offset=0" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

`offset` is optional; remove the `--data-urlencode` line if you do not want to send it. The route comes from the endpoint page, while the host should be taken from the Playground. Do not use the placeholder key for a live request.

## What the response documentation establishes

The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. It describes `200 OK` as a successful request that returns the endpoint response payload. It does not show a JSON response example or a business-field schema. Video properties, list or envelope structure, pagination metadata, and error-body fields are therefore not published on this endpoint page and are not inferred here.

## Official links and contact

- [Endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id-videos)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

For questions about the Playground parameters or your API integration, contact Bodapi through its [contact page](https://bodapi.com/contact).

*Trademark note: TikTok is a trademark of its respective owner. Bodapi is a third-party service; this article does not imply endorsement by TikTok.*