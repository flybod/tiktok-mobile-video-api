# Search TikTok hashtags by keyword: a documented API starting point for topic research

When a team wants to explore hashtags associated with a topic, `GET /v1/search/hashtag` provides a text-query search endpoint. Brand researchers, commerce teams, and content planners can include keyword searches in their research workflows and analyze the results alongside data they are authorized to use.

The endpoint is described as searching hashtags by text query. Its public page does not list business fields in the returned data, so this article makes no assumptions about hashtag names, post counts, or other result properties.

## Documented request

- **Method and path:** `GET /v1/search/hashtag`
- **Path parameters:** None are listed.
- **Query parameters:** `keyword` is a required string; the page shows `work` as its default and example. `count` is an optional integer with a default of `10`. `offset` is an optional integer with a default of `0`.
- **Header:** `X-Bodapi-Key` is a required string. The documentation says to create or view a key under API keys in the dashboard.
- **Authentication:** Send a Bodapi API key in the `X-Bodapi-Key` header. The product page says requests require a valid key associated with an active subscription plan.

This command follows the gateway URL and route shown in the official Playground. It uses an environment-variable placeholder and does not send a request:

```bash
curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-search-hashtag?count=10&offset=0&keyword=work" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

Set `BODAPI_KEY` to your own key before running the command. Do not hard-code a key in a script or commit it to version control. For additional language examples or interactive parameter details, use the [official endpoint Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-search-hashtag). The page requires sign-in to run a Playground request.

## Pagination and response limits

The documented query parameters `count` and `offset` have defaults of `10` and `0`. The page also says that if a response has `hasMore` equal to `1`, a `cursor` value for the next set is available. It does not specify the exact response structure for that cursor or how to pass it in a subsequent request.

For `200`, the endpoint page says the request succeeded and returned the endpoint response payload. The public page provides no JSON response example and no business-field schema. It lists several response-code tabs, but the extracted content explains only `200`; it does not define the other codes. Use the signed-in Playground to inspect its actual output rather than assuming fields on each hashtag result.

## Pricing and next steps

The endpoint page currently lists a cost of `1 credit/call`. Refer to the [official Bodapi pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for current plans and quota details, and confirm plan terms there.

Visit the [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api) for the product's published search and other data capabilities. For questions or to ask about additional data, contact Bodapi through its [contact page](https://bodapi.com/contact).

*TikTok is a trademark of its respective owners. Bodapi is not affiliated with TikTok, and no TikTok endorsement is implied.*
