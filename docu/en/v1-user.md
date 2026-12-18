# Look up TikTok user information by identifier with Bodapi `GET /v1/user/`

When a research or account-review workflow starts with a known account identifier, Bodapi’s TikTok Mobile Video & Social Data API offers an endpoint described as returning user information by different ID types. Its endpoint page lists three optional query parameters: `user_id`, `username`, and `sec_user_id`.

## A practical use case

A research team could pass a known username or user identifier into this endpoint and route the returned information into its own account-review workflow. The public endpoint page does not disclose the business fields in the response, so do not assume it returns a bio, avatar, follower count, or any other specific attribute.

## Request details shown in the official documentation

| Item | Documented detail |
| --- | --- |
| Method and endpoint | `GET /v1/user/` |
| Path parameters | None listed on the page |
| Query parameters | `user_id` (string, optional); `username` (string, optional); `sec_user_id` (string, optional) |
| Request header | `X-Bodapi-Key` (string, required; create or view a key under API keys in the dashboard) |
| Defaults | None shown |
| Pagination | No pagination parameters or behavior are documented on this page |
| Authentication | Send the Bodapi API key in the `X-Bodapi-Key` header. The product page says requests require a valid key associated with an active subscription plan. |

The endpoint page marks all three query parameters optional. It does not state whether they can be combined or whether at least one must be supplied. Confirm the expected inputs in the official Playground before integration.

## cURL request skeleton

The official cURL snippet uses the relative route `/api/tiktok-mobile-video-api/v1/v1-user` and does not show a complete API host. This skeleton preserves that documented route and uses environment-variable placeholders for the host and username. Check the Playground for the actual request URL and parameter details. Keep the API key out of source code and version control.

```bash
: "${BODAPI_BASE_URL:?Set the API host shown in the Playground}"
: "${BODAPI_KEY:?Set your Bodapi API key}"
: "${TIKTOK_USERNAME:?Set the username to look up}"

curl --get "${BODAPI_BASE_URL%/}/api/tiktok-mobile-video-api/v1/v1-user" \
  --header "X-Bodapi-Key: ${BODAPI_KEY}" \
  --data-urlencode "username=${TIKTOK_USERNAME}"
```

The page also lists `user_id` and `sec_user_id` as optional query inputs. This example demonstrates one input only; it does not imply a documented rule for combining parameters. The endpoint page lists status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its description for `200` says the request succeeded and returned the endpoint response payload.

## What the public response documentation does—and does not—show

The endpoint page provides no response JSON example or business response schema. It says a successful request returns the endpoint response payload, but does not document an envelope such as `data` or name any business fields in that payload. This article therefore does not infer response properties or types. Check the official Playground for the response display.

## Official links

- [Product page: TikTok Mobile Video & Social Data API](https://bodapi.com/apis/tiktok-mobile-video-api)
- [This endpoint: GET /v1/user/](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact)

Use the [contact page](https://bodapi.com/contact) to ask Bodapi about endpoint inputs or integration questions. Refer to the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans) for current plan and billing details.

*This is an independent API guide. TikTok and related marks belong to their respective owners. This article is not affiliated with or endorsed by TikTok.*
