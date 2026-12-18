<?php
/** Call Bodapi's documented TikTok live-feed endpoint using PHP cURL. */

$apiKey = getenv('BODAPI_KEY');
if ($apiKey === false || trim($apiKey) === '') {
    fwrite(STDERR, "Set the BODAPI_KEY environment variable first.\n");
    exit(2);
}

$endpoint = 'https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed';
$url = $endpoint . '?' . http_build_query(
    ['region' => 'GB'],
    '',
    '&',
    PHP_QUERY_RFC3986
);

$handle = curl_init($url);
curl_setopt_array($handle, [
    CURLOPT_RETURNTRANSFER => true,
    CURLOPT_HTTPHEADER => [
        'X-Bodapi-Key: ' . $apiKey,
        'Accept: application/json',
    ],
    CURLOPT_CONNECTTIMEOUT => 10,
    CURLOPT_TIMEOUT => 30,
]);

$body = curl_exec($handle);
if ($body === false) {
    $error = curl_error($handle);
    curl_close($handle);
    fwrite(STDERR, "Request failed: {$error}\n");
    exit(1);
}

$status = (int) curl_getinfo($handle, CURLINFO_RESPONSE_CODE);
curl_close($handle);

echo "HTTP {$status}\n";
// Print the payload as received; the public docs do not define a full schema.
echo $body . "\n";

if ($status < 200 || $status >= 300) {
    exit(1);
}
