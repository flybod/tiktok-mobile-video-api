# Find short videos by music ID with the TikTok Mobile Video API

When a content team already has a TikTok music ID, this endpoint can look up videos associated with that ID. It can support organizing public video examples around a shared sound for creative research or campaign reviews. Which attributes can be analyzed depends on the response actually returned.

## What the endpoint does

Bodapi describes this endpoint as searching videos by music ID. It uses `GET /v1/music/posts/{music_id}`. The path parameter `music_id` is a required string.

- [Official endpoint documentation](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-music-posts-music-id)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)

## Request parameters and authentication

| Location | Parameter | Required | What the page documents |
| --- | --- | --- | --- |
| Path | `music_id` | Yes | String. The page shows `6928004115846924290` as an example and default example value. |
| Query | `count` | No | Integer. Default `20`; example `20`. |
| Query | `offset` | No | Integer. Default `0`. |
| Query | `region` | No | String containing an Alpha-2 country code. Example `GB`; no default is listed. |
| Header | `X-Bodapi-Key` | Yes | Provide a Bodapi API key. |

The endpoint page says that if a response has `hasMore` equal to `1`, it also has a `cursor` value for the next set. The public page does not explain how to pass that `cursor` in a follow-up request. Its listed query parameters include `offset`, so check the official Playground for the current pagination format.

## cURL request skeleton

The official documentation provides a route fragment and header example, but not a complete API hostname. The skeleton below follows the documented route shape. Replace `<API_BASE_URL>` with the hostname shown in the Bodapi console or Playground, and `<MUSIC_ID>` with the target music ID. The key is read from an environment variable.

```bash
curl -X GET '<API_BASE_URL>/api/tiktok-mobile-video-api/v1/v1-music-posts-music-id/<MUSIC_ID>?count=20&offset=0&region=GB' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

The page's example music ID is `6928004115846924290`. This sample uses a placeholder instead of treating that example as a real lookup target. Check the [official Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-music-posts-music-id) for the request host and runnable parameters before sending a request. Keep API keys out of source code and public logs.

## Published response details and limits

The endpoint page says `200 OK` means the request succeeded and returned the endpoint response payload. It does not show a response example or schema, and it does not publish the business fields in the video records. The documentation therefore does not establish that fields such as video IDs, author details, publication dates, or engagement metrics are returned. For pagination, it mentions `hasMore` and `cursor` but does not publish a complete response structure.

The page lists `401`, `402`, `403`, `422`, `423`, `429`, and `502` as other response codes, without documenting their response-body structures there.

## Pricing and contact

The endpoint page lists a cost of `1 credit/call`. See the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for plan and billing information. For product questions or data requirements, contact Bodapi through its [contact page](https://bodapi.com/contact).

This independent description is not affiliated with or endorsed by TikTok. The TikTok name is used only to identify the platform related to the data product.
