# Look Up TikTok Location Information by ID: Add a Location Check to Your Research Workflow

For teams organizing public-content research by place, a location ID can serve as a lookup key in an internal workflow. This endpoint is documented as retrieving location information by ID, making it a potential location-check step before a team decides how to label or group records in its own research system. The public documentation does not specify the returned business fields, so do not assume it returns a name, address, coordinates, or any other particular location attribute.

## What the endpoint does

The official page describes this operation as getting location information by ID. Its method and product endpoint path are:

```text
GET /v1/location/{location_id}
```

For example, a team could submit an already-known location ID and then decide whether the actual response is suitable for its internal location index. That is an illustrative workflow, not a guarantee about available fields, coverage, or results.

## Request parameters and authentication

| Location | Parameter | Required | Type and notes |
| --- | --- | --- | --- |
| Path | `location_id` | Yes | String. The official example is `22535796485353377`; no default is shown. |
| Header | `X-Bodapi-Key` | Yes | String; create or view a key under API keys in the Bodapi dashboard. |
| Query | None listed | — | The endpoint page does not show query parameters. |

The endpoint page does not document pagination parameters or pagination behavior. The product page says requests require a valid Bodapi API key associated with an active subscription plan; consult your account and the official pricing page for current plan details.

## Verifiable request skeleton

The endpoint page's cURL example uses the relative route `/api/tiktok-mobile-video-api/v1/v1-location-location-id/22535796485353377` and does not provide a hostname that can be used in a standalone terminal command. The skeleton below retains the route format shown in that example while making the host configurable. Confirm the API host and any required prefix in the official Playground before setting `BODAPI_BASE_URL`. No request is sent here, and no real key is used.

```bash
# Set this from the API host/prefix shown in the Bodapi Playground; the page does not publish a hostname.
export BODAPI_BASE_URL="<API host and any required prefix from the Playground>"
export BODAPI_KEY="<your API key>"
export LOCATION_ID="22535796485353377"

curl -X GET "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-location-location-id/${LOCATION_ID}" \
  -H "X-Bodapi-Key: ${BODAPI_KEY}"
```

This skeleton follows the published method, route fragment, and required header. If the Playground displays a different complete request URL for your account, follow that URL. Keep the key in an environment variable rather than hard-coding it or committing it to a repository.

## Published response information and limitations

The endpoint page says `200 OK` means the request succeeded and returned the endpoint response payload. It lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. It does not publish a successful JSON example, a response schema, or a list of business fields. Accordingly, **the location business fields are not publicly documented**. The page also does not specify the bodies for non-`200` responses. Check the live response in the official Playground before designing a parser; do not assume particular field names or pagination cursors.

## Official links

- [Official documentation for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-location-location-id)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

For help confirming the API host, account access, or workflow fit, contact Bodapi through its [contact page](https://bodapi.com/contact). Check the official pricing page for current plans, quotas, and fees.

> Non-affiliation notice: TikTok is a trademark of its respective owner. Bodapi is a third-party service; this article does not imply that TikTok endorses, sponsors, or is affiliated with Bodapi or this endpoint.
