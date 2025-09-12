package shorten_url;
// Hazem Bakr
//Problem: In-Memory URL Shortener
//Implement a basic in-memory URL shortener
//You can use only core Java and in-memory data structures.
//Assume single-instance, no persistence needed.

import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Random;
import java.net.*;
class UrlShortener {
  private static final String DOMAIN = "http://short.ly/";
  private static final String SHORT_URL = "shortUrl";
  private static final String LONG_URL = "longUrl";
  private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
  private static final int BASE = ALPHABET.length();
  

  private final Map<String, String> longToShortMap = new ConcurrentHashMap<>();
  private final Map<String, String> shortToLongMap = new ConcurrentHashMap<>();
  //private Random random = new Random();
  private final AtomicLong counter = new AtomicLong(1L);


  String shorten(String longUrl) {
    // Check if the input null or empty 
    String validationErrors = validateInput(longUrl,LONG_URL);	
    if(validationErrors != null) return validationErrors;

    if(longToShortMap.containsKey(longUrl)) return longToShortMap.get(longUrl);
    
    return longToShortMap.computeIfAbsent(longUrl, key -> {
      long id = counter.getAndIncrement();
      String code = encodeBase62(id);
      String shortUrl = DOMAIN + code;
      shortToLongMap.put(shortUrl, key);
      return shortUrl;
    });
  } 

  String expand(String shortUrl) {
    // Check if the input null or empty 
    String validationErrors = validateInput(shortUrl,SHORT_URL);	
    if(validationErrors != null) return validationErrors;

    return shortToLongMap.getOrDefault(shortUrl, "Not found Status code 404");

  } 
  
  private String encodeBase62(long num) {
    if (num == 0) return String.valueOf(ALPHABET.charAt(0));

    StringBuilder sb = new StringBuilder();
    long n = num;
    while (n > 0) {
      int rem = (int) (n % BASE);
      sb.append(ALPHABET.charAt(rem));
      n /= BASE;
    }
    return sb.reverse().toString();
  }

  private String validateInput(String input, String urlType) {
    if (input == null || input.trim().isEmpty()) {
      return "Error: " + urlType + " cannot be null or empty";
    }

    if (urlType.equals(LONG_URL)) {
      try {
        new URL(input); 
      } catch (MalformedURLException e) {
        return "Error: " + urlType + " is not a valid URL";
      }
    }
    return null;
  }

   public static void main(String[] args) {
    UrlShortener shortener = new UrlShortener();
    String longUrl = "https://example.com/my/very/long/url";

    String shortUrl = shortener.shorten(longUrl);
    System.out.println("Shortened: " + shortUrl);

    String expanded = shortener.expand(shortUrl);
    System.out.println("Expanded: " + expanded);

    // Invalid test
    System.out.println(shortener.expand(""));
    System.out.println(shortener.shorten(""));
  }
}



