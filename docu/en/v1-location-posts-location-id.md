# Retrieve TikTok Videos by Location ID: Add a Location Lens to Content Research

Teams comparing video content associated with different places can use a location ID as an input to a location-focused observation workflow. This endpoint is intended for integrations that already have a location identifier and want to request videos by that identifier. The actual response fields and data scope should be confirmed in the signed-in Playground and the response returned for the account.

## What the endpoint does

Bodapi describes this endpoint as getting videos by location ID. It is `GET /v1/location/posts/{location_id}`. The official page documents a required `location_id` path parameter, optional `count`, `offset`, and `region` query parameters, and a required `X-Bodapi-Key` request header.

For example, a content-research workflow could issue a request for a previously identified location and then store and organize the actual results according to its own business rules. The public endpoint page does not promise coverage, ordering, or a set of returned video attributes, so the endpoint name alone should not be treated as a response-field specification.

## Publicly documented request parameters

| In | Parameter | Required | Information shown on the official page |
| --- | --- | --- | --- |
| Path | `location_id` | Yes | String; example: `22535796485353377`. |
| Query | `count` | No | Number; example: `20`. No default is explicitly labeled. |
| Query | `offset` | No | Number; example: `0`. No default is explicitly labeled. The page says that if a response has `hasMore` equal to `1`, a `cursor` value for the next set is also available. However, `cursor` is not listed as a request parameter, and the page does not document how to pass it or provide a complete pagination protocol. |
| Query | `region` | No | String; Alpha-2 country code; example: `GB`. No default is explicitly labeled. |
| Header | `X-Bodapi-Key` | Yes | Bodapi API key. The page says a key can be created or viewed under API keys in the dashboard. |

Authentication is provided through the `X-Bodapi-Key` request header. The endpoint page does not document another authentication method.

## Request example

This example follows the request host, path, and parameter examples displayed by the official endpoint page. The key is an environment-variable placeholder. It shows how to construct a request and does not send one; confirm the currently available parameters in the signed-in Playground and your Bodapi account first.

```bash
export BODAPI_KEY='your_api_key'

curl -X GET "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-location-posts-location-id/22535796485353377?count=20&offset=0&region=GB" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

The method, example path, query parameters, and required header were checked against the endpoint page. Double quotes allow the shell to expand the environment variable. No API request was sent and no real key was used. The official page also offers code-example tabs for multiple languages. Consult the endpoint Playground for other language formats, account-specific parameter details, or complete pagination behavior; the page requires sign-in to run the Playground.

## Response information and limits

The endpoint page lists response codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200` says that the request succeeded and returned the endpoint response payload. The public page does not show a response JSON example or response-field schema for this endpoint. Therefore, the video business fields—and the complete structure, types, and nesting of fields such as `data`, `hasMore`, or `cursor`—are not publicly specified. The pagination note mentions `hasMore` and `cursor`, but it is not a complete response schema and does not establish any other business fields.

Before implementing pagination, inspect the live request and response in the signed-in Playground and confirm which pagination information the service actually returns and how to request the next page. Do not treat undocumented fields as a stable interface contract.

## Official links and contact

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official documentation for this endpoint: GET /v1/location/posts/{location_id}](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-location-posts-location-id)
- [Official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact): use the official contact page for product or request-configuration inquiries.

This third-party article does not imply an affiliation with or endorsement by TikTok. TikTok and related marks belong to their respective owners.
