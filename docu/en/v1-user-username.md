# Look Up TikTok User Information by Username: An API Entry Point for Creator Research

When a team needs to start research from a known TikTok username, organize a candidate-creator list, or pass an account identifier into a broader internal workflow, it can evaluate Bodapi TikTok Mobile Video & Social Data API's `GET /v1/user/{username}` endpoint. The endpoint page describes it as “User information by username.” The public documentation does not specify which profile fields are returned, so integrations should inspect the response in the Playground rather than assume a particular schema.

## What this endpoint documents

The endpoint accepts a username in the URL path to look up user information. For example, a content-research team could pass usernames from a candidate list into a workflow for subsequent internal review. This is an illustrative workflow, not a promise that any specific profile attribute, metric, or availability is returned.

The documented route is `GET /v1/user/{username}`. The request details and documentation limits shown on the endpoint page are:

| Type | Parameter | Required? | Publicly documented details |
| --- | --- | --- | --- |
| Path | `username` | Yes | String; the page's example is `@nike`. A single path segment should be URL-encoded; the official request example encodes `@` as `%40`. |
| Header | `X-Bodapi-Key` | Yes | Bodapi API key; the page says to create or view a key under API keys in the dashboard. |
| Query | None listed | — | The endpoint page does not show query parameters. |
| Request body | None listed | — | The page documents a GET request and does not list a request body. |
| Pagination | None listed | — | No pagination parameters or response rules are published on this page. |

## Request skeleton

The official endpoint page shows the route `/api/tiktok-mobile-video-api/v1/v1-user-username/%40nike` and the `X-Bodapi-Key` header. Its example is a relative gateway route and does not provide a complete absolute host in the snippet. The skeleton below preserves that published route and uses environment-variable placeholders. Set `BODAPI_BASE_URL` to the gateway root supplied for your environment in the console or Playground, and confirm the final request format there. The command's shell syntax was checked locally; no API request was sent.

```bash
export BODAPI_BASE_URL="<Bodapi gateway root>"
export BODAPI_KEY="<your API key>"

curl -X GET \
  "$BODAPI_BASE_URL/api/tiktok-mobile-video-api/v1/v1-user-username/%40nike" \
  -H "X-Bodapi-Key: $BODAPI_KEY"
```

`%40nike` corresponds to the page's example username, `@nike`. Replace it with the username you intend to look up and encode it as a URL path segment. This example contains no real key and was not executed, so it did not make a billable call.

## Response information and limits

The endpoint page lists HTTP status codes `200`, `401`, `402`, `403`, `422`, `423`, `429`, and `502`. Its only description for `200 OK` says that the request succeeded and returned the endpoint response payload. The page does not publish a JSON response example, a response schema, a list of business fields, or a generic response envelope. Accordingly, fields such as `data`, profile attributes, counts, or biographies cannot be treated as documented response fields. Check the official Playground for the displayed parameter details and response before designing a parser.

The endpoint page currently lists `1 credit/call`. For plan, credit, and applicable terms, refer to the [official pricing page](https://bodapi.com/apis/tiktok-mobile-video-api/plans).

## Official links and contact

- [Official documentation for this endpoint](https://bodapi.com/apis/tiktok-mobile-video-api/v1/v1-user-username)
- [TikTok Mobile Video & Social Data API product page](https://bodapi.com/apis/tiktok-mobile-video-api)
- [Plans and pricing](https://bodapi.com/apis/tiktok-mobile-video-api/plans)
- [Contact Bodapi](https://bodapi.com/contact): use the official contact page to ask about data needs or discuss a request.

*Note: TikTok and related names are trademarks of their respective owners. This is an independent description of a third-party API and does not imply publication, approval, or endorsement by TikTok.*
