# Turn a TikTok username into a user-identifier lookup

Bodapi’s `GET /v1/user/username/{username}` endpoint looks up user identifiers by username. It can serve as an entry point in an account-data workflow—for example, a creator-operations team could start with candidate usernames and use the lookup as part of its own record-matching process.

The endpoint page describes the function as “Get user identifiers by username.” It does not name the returned identifier fields, so check the official Playground for the response details available to your account before designing around a specific field.

## Request details published by the endpoint page

| Item | Location | Required | Explicitly documented details |
| --- | --- | --- | --- |
| `username` | Path parameter | Yes | String. The page shows `nike` as both the default and example; it still marks the parameter as required. |
| `X-Bodapi-Key` | Request header | Yes | Bodapi API key. The product page says requests require a key associated with an active subscription plan. |

The endpoint page lists no query parameters, request-body parameters, or pagination parameters. Its Playground says path parameters are appended in order and URL-encoded as a single path segment.

## Request example

This example follows the gateway host, route structure, and `nike` value shown on the official endpoint page. Store your API key in the local `BODAPI_KEY` environment variable; the example contains only an environment-variable placeholder, not a real key. The command structure matches the official cURL example, but no request was sent for this article.

```bash
curl -X GET 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-user-username-username/nike' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

The endpoint page lists a cost of 1 credit per call. See the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for current plans and credit details.

## Response information and field limits

The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200 OK` says only that the request succeeded and returned the endpoint response payload.

The page provides no successful-response example or response schema, and it publishes no business-field list. The endpoint name and description refer to user identifiers, but the exact field names, structure, and any other business data are not disclosed. This article therefore does not assume JSON properties or an envelope. To inspect the response details available to your account, sign in to the endpoint [Playground](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-username-username).

## Product and contact

- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official plans and pricing for this product](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact) to discuss product fit or data needs.

TikTok is a trademark of its respective owner. This Bodapi service is not affiliated with or endorsed by TikTok.
