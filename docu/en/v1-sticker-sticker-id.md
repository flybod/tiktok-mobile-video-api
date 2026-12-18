# Look Up TikTok Effect Information by ID: A Verifiable Step for Content Research

When a content team encounters an effect ID in a public-video record, a useful next step in organizing references or maintaining an internal research list is to look up information for that ID. Bodapi documents `GET /v1/sticker/{sticker_id}` as retrieving effect information by ID and points readers to the `stickers` field in a video response. This endpoint is an entry point for looking up a known ID. The public documentation does not specify the business fields returned, so the endpoint name alone should not be taken to guarantee a title, creator, image, usage count, or any other attribute.

## Endpoint and use case

A research workflow can take an effect ID from an existing video record, call this endpoint, and then review and organize the actual response. The endpoint is for looking up one known ID; it is not documented as an effect-name search or as a list of videos using that effect. The official description identifies the `stickers` field in a video response as a place to look for an ID, but does not guarantee which business fields this endpoint returns.

- **Official endpoint documentation:** [GET /v1/sticker/{sticker_id}](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-sticker-id)
- **Product page:** [TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- **Plans and pricing:** [View the official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- **Contact Bodapi:** [Contact page](https://bodapi.com/contact)

## Public request parameters and authentication

| Type | Name | Information shown on the official page |
|---|---|---|
| Method and path | `GET /v1/sticker/{sticker_id}` | Shown in the endpoint title and official request example. |
| Path parameter | `sticker_id` | Required; type `string`; the page shows `1108584` as the default/example value. |
| Header | `X-Bodapi-Key` | Required; type `string`; the interactive documentation says to create or view a key under API keys in the dashboard. |
| Query parameters | None listed | The endpoint page does not publish query parameters. |
| Pagination | None listed | The endpoint page does not publish pagination parameters or behavior. |
| Request body | None listed | The official example is a GET request, and the page lists no request-body fields. |

The Bodapi product page says requests require a valid API key associated with an active subscription plan. The following is a **verifiable request skeleton** with an environment-variable placeholder; its URL and header structure follow the endpoint's official example. Set `BODAPI_KEY` locally and replace the sample path ID as appropriate. No request is sent here, and no real key is included.

```bash
export BODAPI_KEY="<YOUR_API_KEY>"

curl -X GET \
  "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-sticker-sticker-id/1108584" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

`1108584` is the example/default shown on the official page, not a recommended real lookup target. The page does not publish ID validation rules. For interactive parameter details, open the [endpoint documentation and Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-sticker-sticker-id); no live test was run for this article.

## Response information and limitations

The endpoint page documents a successful status of **200 OK**, described as a successful request returning the endpoint response payload. It does not show a success JSON example or response schema, so **the business fields are not publicly specified**. The page does not establish whether an envelope such as `data` exists, and it does not support naming any effect-object properties. If an integration depends on specific fields, inspect an actual response in the official Playground and use a subsequently published schema as the source of truth; do not treat assumed fields as guaranteed.

## Learn more or contact Bodapi

Review the [Bodapi TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api) for product scope and the [plans and pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for current plan information. For integration questions, use the [contact page](https://bodapi.com/contact).

*Notice: TikTok is a trademark of its respective owner. This API and article are not affiliated with, endorsed by, or sponsored by TikTok.*
