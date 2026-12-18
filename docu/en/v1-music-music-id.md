# Look up music by a known ID with the TikTok Mobile Video API

When a content research or data operations team already has a music ID, this endpoint can request the information associated with it. Bodapi describes it as “Music information by ID.” The endpoint page does not publish the business fields in the response, so inspect the live Playground output before designing a data mapping.

## A practical use case

A researcher may have a music ID in an internal trend-tracking table and want to look up the information associated with that ID. The team can pass it to this endpoint and check whether the returned content fits its catalog or research workflow. The page does not list response fields, so do not assume it returns a title, creator, usage count, or any other specific property.

## Request details published by the endpoint

| Item | Official documentation |
| --- | --- |
| Method and path | `GET /v1/music/{music_id}` |
| Path parameter | `music_id`: required string; the documented default and example are both `6928004115846924290` |
| Query parameters | Not listed on the page |
| Header and authentication | `X-Bodapi-Key`: required; use a Bodapi API key, which the page says can be created or viewed under API keys in the dashboard |
| Request body | Not listed on the page |
| Pagination | No pagination parameters or instructions are listed on the page |

The official request example uses the relative path `/api/tiktok-mobile-video-api/v1/v1-music-music-id/6928004115846924290` and omits a host name. The command below is therefore a verifiable request skeleton, not a complete URL that can be run unchanged. Set `BODAPI_BASE_URL` to the API host shown in the endpoint Playground, replace the example music ID as needed, and provide the key through an environment variable.

```sh
curl --request GET \
  "${BODAPI_BASE_URL}/api/tiktok-mobile-video-api/v1/v1-music-music-id/6928004115846924290" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}"
```

The ID in the example comes from the official page. Replace it with the target `music_id`. The header name is written as shown in the documentation. Do not put a real key in source code or published examples.

## Response information and field limits

The endpoint page lists response status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its only description for `200 OK` is that the request succeeded and returned the endpoint response payload. The page provides no JSON response example or business response schema, and it does not publish field names or types inside any response data.

Use the live Playground response to determine what can be mapped into an integration. This guide does not infer music metadata or a pagination structure.

## Official documentation and contact

- [Read the official documentation for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-music-music-id)
- [Visit the TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [View official plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact): the official contact page provides a form and the email address `support@bodapi.com`.

Check the endpoint Playground for the complete request host and contact Bodapi if you need to discuss whether this endpoint fits an existing data workflow.

*Trademark note: TikTok is the property of its respective rights holders. This page describes API documentation published by Bodapi and does not imply official affiliation with or endorsement by TikTok.*