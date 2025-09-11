// Hazem Bakr
//Problem: In-Memory URL Shortener
//Implement a basic in-memory URL shortener
//You can use only core Java and in-memory data structures.
//Assume single-instance, no persistence needed.

import java.util.Map;
import java.util.concurrent.*;
import java.util.Random;

class UrlShortener {
  private static final String DOMAIN = "http://short.ly/";
  private static final int CODE_LENGTH = 6;
  private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
 
  private Map<String, String> longToShortMap = new ConcurrentHashMap<>();
  private Map<String, String> shortToLongMap = new ConcurrentHashMap<>();
  private Random random = new Random();

  String shorten(String longUrl) {
    // Check if the input null or empty 
    String validationErrors = validateInput(longUrl);	
    if(validationErrors != null) return validationErrors;

    if(longToShortMap.containsKey(longUrl)) return longToShortMap.get(longUrl);
    
    String shortUrl = DOMAIN + encode(); 
    while(shortToLongMap.containsKey(shortUrl)){
      shortUrl = DOMAIN + encode();
    }
    
    longToShortMap.put(longUrl, shortUrl);
    shortToLongMap.put(shortUrl, longUrl);

    return shortUrl;											
  } 

  String expand(String shortUrl) {
    // Check if the input null or empty 
    String validationErrors = validateInput(shortUrl);	
    if(validationErrors != null) return validationErrors;

    return shortToLongMap.getOrDefault(shortUrl, "Not found Status code 404");

  } 
  
  private String encode() {
    StringBuilder code = new StringBuilder();
    for (int i = 0; i < CODE_LENGTH; i++) {
        int index = random.nextInt(ALPHABET.length());
        code.append(ALPHABET.charAt(index));
    }

    return code.toString();							
  }

  private String validateInput(String input) {
    try {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("cannot be null or empty");
        }
        return null;
    } catch (IllegalArgumentException e) {
        return "Error: " + e.getMessage();
    }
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
  }
}



