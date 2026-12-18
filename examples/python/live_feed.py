#!/usr/bin/env python3
"""Call Bodapi's documented TikTok live-feed endpoint using Python's standard library."""

import json
import os
import sys
import urllib.error
import urllib.parse
import urllib.request

ENDPOINT = "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed"


def main() -> int:
    api_key = os.environ.get("BODAPI_KEY")
    if not api_key:
        print("Set the BODAPI_KEY environment variable first.", file=sys.stderr)
        return 2

    query = urllib.parse.urlencode({"region": "GB"})
    request = urllib.request.Request(
        f"{ENDPOINT}?{query}",
        headers={"X-Bodapi-Key": api_key, "Accept": "application/json"},
        method="GET",
    )

    try:
        with urllib.request.urlopen(request, timeout=30) as response:
            status = response.status
            body = response.read().decode("utf-8", errors="replace")
    except urllib.error.HTTPError as error:
        status = error.code
        body = error.read().decode("utf-8", errors="replace")
    except urllib.error.URLError as error:
        print(f"Request failed: {error.reason}", file=sys.stderr)
        return 1

    print(f"HTTP {status}")
    try:
        print(json.dumps(json.loads(body), ensure_ascii=False, indent=2))
    except json.JSONDecodeError:
        # The public docs do not define a complete response schema; show the payload as-is.
        print(body)

    return 0 if 200 <= status < 300 else 1


if __name__ == "__main__":
    raise SystemExit(main())
