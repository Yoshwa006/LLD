package urlShortener;

import java.util.HashMap;
import java.util.Map;

public class Service {
    private Map<String, String> longToShort;
    private Map<String, String> shortToLong;

    private String baseUrl = "shorturl";
    private int unique = 0;

    public Service() {
        longToShort = new HashMap<>();
        shortToLong = new HashMap<>();
    }

    public String put(String longUrl) {
        if (longToShort.containsKey(longUrl)) {
            return longToShort.get(longUrl);
        }

        String shortUrl = baseUrl + unique++ + ".com";
        longToShort.put(longUrl, shortUrl);
        shortToLong.put(shortUrl, longUrl);

        return shortUrl;
    }

    public String get(String shortUrl) {
        return shortToLong.getOrDefault(shortUrl, "URL not found");
    }
}
