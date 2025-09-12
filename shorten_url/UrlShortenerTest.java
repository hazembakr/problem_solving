package shorten_url;
// javac shorten_url/UrlShortener.java shorten_url/UrlShortenerTest.java
// This will generate .class files inside shorten_url/. bytecode
// java -ea shorten_url.UrlShortenerTest

class UrlShortenerTest {
    public static void main(String[] args) {
        UrlShortener shortener = new UrlShortener();

        // Test 1: Shorten and expand should work
        String longUrl = "https://example.com";
        String shortUrl = shortener.shorten(longUrl);
        assert shortUrl.startsWith("http://short.ly/") : "Short URL should start with domain";

        String expanded = shortener.expand(shortUrl);
        assert expanded.equals(longUrl) : "Expand should return original long URL";

        // Test 2: Shorten same URL should return same short URL
        String shortUrl2 = shortener.shorten(longUrl);
        assert shortUrl.equals(shortUrl2) : "Same long URL should map to same short URL";

        // Test 3: Expand unknown URL should return 404
        String notFound = shortener.expand("http://short.ly/unknown");
        assert notFound.equals("Not found Status code 404") : "Unknown short URL should return 404";

        // Test 4: Validation - empty URL
        String error1 = shortener.shorten("");
        assert error1.contains("cannot be null or empty") : "Empty long URL should give error";

        String error2 = shortener.expand("");
        assert error2.contains("cannot be null or empty") : "Empty short URL should give error";

        // Test 5: Validation - invalid long URL
        String error3 = shortener.shorten("not-a-valid-url");
        assert error3.contains("is not a valid URL") : "Invalid URL should give error";

        System.out.println("✅ All tests passed!");
    }
}
