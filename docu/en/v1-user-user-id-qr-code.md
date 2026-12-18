# Look up a TikTok user QR code by ID

When an operations or internal-tools workflow needs to look up a user QR code by identifier, Bodapi provides the `GET /v1/user/{user_id}/qr_code` endpoint. Check the Playground for the available parameters and returned content before deciding how to integrate it.

## What the endpoint is for

This endpoint takes a user identifier in the path and targets a QR-code lookup for that user. Bodapi’s product page lists user QR codes among the product’s user-related capabilities.

For example, an account-operations team could evaluate this endpoint as one step in an internal account-profile workflow. The team can inspect the Playground output and decide whether it fits an account record or sharing interface. The official endpoint page does not publish the QR code’s business fields or data format.

## Request details published by Bodapi

| Item | What the official page shows |
| --- | --- |
| Method and path | `GET /v1/user/{user_id}/qr_code` |
| Path parameter | `user_id`: required string; the user ID can be a `uid` or `sec_uid`. The page displays `6784563164518679557` as both the example and default value. |
| Query parameters | No query parameters are shown on the endpoint page. |
| Header | `X-Bodapi-Key`: required; create or view an API key in the dashboard. The product page says requests require a valid Bodapi API key associated with an active subscription plan. |
| Pagination | No pagination parameter or mechanism is shown on the endpoint page. |

The endpoint documentation’s request example uses a relative path and does not show the API host. The following is a request skeleton based on the published method, path, and authentication header. Confirm the complete request URL and parameters in the official Playground before replacing `<API_BASE_URL>` and `<user_id>`. The example uses an environment-variable placeholder for the key and does not make a request.

```bash
curl -X GET '<API_BASE_URL>/v1/user/<user_id>/qr_code' \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

The example follows the page’s `GET` method, user-ID path parameter, and `X-Bodapi-Key` header. Since the page does not provide the API host, it is not a directly executable full URL. The placeholders are not real host or user values.

## Response details and field limits

The official page lists `200 OK` and says a successful request returns the endpoint response payload. It does not provide a response schema or JSON example. QR-code business fields, field types, encoding or presentation format, and error response bodies are therefore not publicly specified on this page. Do not infer them from other endpoints; check the Playground for its displayed output.

## Official links and next steps

- [Official documentation for this QR-code endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-user-id-qr-code)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Bodapi pricing page](https://bodapi.com/pricing)
- [Contact Bodapi](https://bodapi.com/contact) to discuss integration or data requirements.

Note: Bodapi is a third-party service. This page describes the API as documented by Bodapi and does not imply endorsement by or affiliation with TikTok.
