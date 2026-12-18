# Start TikTok trend research with a category list: `GET /v1/category`

A category list can give a content or commerce research team a starting point for organizing trend exploration. Bodapi describes this endpoint as a “Trending categories list.” This guide covers only information explicitly shown on the endpoint’s own documentation page; it does not infer category attributes, coverage, or ranking behavior.

## A practical use case

A content strategy team could use the endpoint as an entry step in a trend-research workflow, then decide what to analyze next based on the actual response. The public page confirms that the endpoint returns a trending category-list payload, but it does not specify the detailed fields for each category or promise particular regional coverage, trend methodology, or refresh timing. Check the official Playground before building a workflow that depends on specific fields.

## Publicly documented request details

| Item | What the endpoint page states |
|---|---|
| Method and path | `GET /v1/category` |
| Path parameters | None listed |
| Query: `count` | Integer; optional; default `10`; example `10` |
| Query: `offset` | Integer; optional; default `0`; example `0` |
| Query: `region` | String; optional; default `US`; example `US` |
| Header: `X-Bodapi-Key` | String; required. The page says to create or view a key under API keys in the dashboard |
| Request body | No request-body parameters are listed on the page |

Authentication is provided through the `X-Bodapi-Key` request header. The product page also states that requests require a valid Bodapi API key associated with an active subscription plan.

### Pagination note

The endpoint page’s `offset` description says that if the response has `hasMore` equal to `1`, there is also a `cursor` value for the next set. The page does not define a `cursor` request parameter or explain how to use that value. Do not infer the next-page request format from this note alone; verify pagination behavior in the Playground.

## Request example

The official endpoint page’s cURL example shows a relative request path, `/api/tiktok-mobile-video-api/v1/v1-category`, the three query parameters, and the `X-Bodapi-Key` header, but does not include a hostname. The example below preserves that displayed path and uses environment-variable placeholders for the host and key. Confirm the actual API host in the Bodapi dashboard or endpoint Playground before running it. Do not publish a real key.

```bash
export BODAPI_BASE_URL="<API host confirmed in Bodapi docs or Playground>"
export BODAPI_KEY="<your Bodapi API key>"

curl -X GET "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-category?count=10&offset=0&region=US" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

This is a request skeleton based on the documented example, not a live request. No real key was used and no potentially billable API call was made. If the host, route prefix, or parameters differ, follow the runnable request shown in the official Playground.

## Published response information and limits

The endpoint page lists HTTP response codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its `200 OK` description says only that the request succeeded and returned the endpoint response payload. The page provides neither a response example nor a response schema. Business fields inside category objects—such as names or identifiers—are therefore not publicly specified and should not be assumed.

The pagination note mentions only `hasMore` and a `cursor` value for a next set. This is not a complete response structure and does not document how to pass a cursor in a request. Refer to the endpoint page and Playground for the actual payload and request behavior.

## Official links and next step

- [Product page: TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official endpoint documentation: GET /v1/category](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-category)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans) (the endpoint page currently lists `1 credit/call`; check the official pages for applicable plans and current terms)
- [Contact Bodapi](https://bodapi.com/contact) for product questions or data requirements

This article describes information published by Bodapi only. TikTok is a trademark of its respective owner. This article is not affiliated with or endorsed by TikTok.
