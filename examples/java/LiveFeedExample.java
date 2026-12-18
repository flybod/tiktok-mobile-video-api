import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

/** Calls Bodapi's documented TikTok live-feed endpoint using Java 11+ HttpClient. */
public class LiveFeedExample {
    private static final String ENDPOINT =
            "https://gateway.bodapi.com/api/tiktok-mobile-video-api/v1/v1-live-feed";

    public static void main(String[] args) throws Exception {
        String apiKey = System.getenv("BODAPI_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("Set the BODAPI_KEY environment variable first.");
            System.exit(2);
        }

        String region = URLEncoder.encode("GB", StandardCharsets.UTF_8);
        URI uri = URI.create(ENDPOINT + "?region=" + region);
        HttpRequest request = HttpRequest.newBuilder(uri)
                .header("X-Bodapi-Key", apiKey)
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(30))
                .GET()
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient().send(
                request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

        System.out.println("HTTP " + response.statusCode());
        // Print the payload without assuming undocumented response fields.
        System.out.println(response.body());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            System.exit(1);
        }
    }
}
