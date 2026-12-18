# Look Up a TikTok Playlist by User and Playlist ID

When a content operations team already has a user ID and a playlist ID, Bodapi’s `GET /v1/user/{user_id}/playlist/{playlist_id}` endpoint provides a way to request information for that playlist. The official endpoint page describes it as “Playlist information by ID.”

The endpoint makes a lookup for one playlist using the supplied IDs. The public documentation does not specify the business fields in its response. Before using it in a catalog, review, or research workflow, inspect the current response in the endpoint Playground and confirm that it contains the information your process needs.

## Request method and parameters

| Location | Parameter | Required | Type and documented details |
| --- | --- | --- | --- |
| Path | `user_id` | Yes | String. The documentation says this can be the user’s `uid` or `sec_uid`. The page also displays a default value of `6784563164518679557`; because the parameter is marked required, provide the intended ID explicitly. |
| Path | `playlist_id` | Yes | String. The official example value is `6974449062670027522`; no default is shown. |
| Header | `X-Bodapi-Key` | Yes | Bodapi API key. The product page says requests require a key associated with an active subscription plan. |

The endpoint page shows no query parameters and documents no pagination parameters or pagination response rules. Pass `user_id` and `playlist_id` in that order in the path. The endpoint page lists a cost of 1 credit per call; see the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and pricing details.

## Request example

This command follows the official page’s GET method, gateway host, path structure, and `X-Bodapi-Key` header. Set `USER_ID` and `PLAYLIST_ID` to the IDs you intend to query, and provide the key through an environment variable. The example format has been checked against the published request; no API call is made here.

```bash
: "${USER_ID:?Set USER_ID}"
: "${PLAYLIST_ID:?Set PLAYLIST_ID}"
: "${BODAPI_KEY:?Set BODAPI_KEY}"

curl -X GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id/${USER_ID}/${PLAYLIST_ID}" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

Before integrating, open the [endpoint Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id) to review the required path parameters and the request it currently generates. Do not place a real API key in examples, source control, or logs.

## Response details and field limits

The official page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. It says `200 OK` means the request succeeded and returned the endpoint response payload. The public page provides no JSON response example or response schema. It does not publish a generic envelope or business fields inside a `data` property.

The documentation therefore does not establish that the response includes a playlist name, video list, count, owner information, or any other particular field. Inspect the actual response in the Playground before designing a parser around specific properties.

## Product and contact

Visit the [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api), the [official documentation for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-playlist-playlist-id), and the [pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans). For questions, contact the provider through the [Bodapi contact page](https://bodapi.com/contact).

This article describes an API offered by Bodapi. TikTok is named only to identify the related platform; this article does not imply endorsement by or affiliation with TikTok.