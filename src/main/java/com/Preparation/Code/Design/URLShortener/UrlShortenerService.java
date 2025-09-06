package com.Preparation.Code.Design.URLShortener;

import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UrlShortenerService {
    private final IUrlGenerator urlGenerator;
    private final ISafeUrlChecker safeUrlChecker;

    private final int DEFAULT_EXPIRY_TIME_IN_HOURS = 48;
    private final String SHORT_URL_NOT_FOUND = "Short Url not found";

    private UrlShortenerService(IUrlGenerator urlGenerator, ISafeUrlChecker safeUrlChecker) {
        this.urlGenerator = urlGenerator;
        this.safeUrlChecker = safeUrlChecker;
    }


    public String shortenUrl(String longUrl) throws IllegalArgumentException, NoSuchAlgorithmException {
        String shortUrl = urlGenerator.generate(longUrl);
        return shortenUrl(longUrl, shortUrl, LocalDateTime.now(), DEFAULT_EXPIRY_TIME_IN_HOURS);
    }

    public String shortenUrl(String longUrl, String shortUrl) throws IllegalArgumentException {
        return shortenUrl(longUrl, shortUrl, LocalDateTime.now(), DEFAULT_EXPIRY_TIME_IN_HOURS);
    }

    public String shortenUrl(String longUrl, String shortUrl, LocalDateTime createdAt, int expiryTimeInHours) {
        if (!safeUrlChecker.isSafe(longUrl))
            throw new IllegalArgumentException("Unsafe URL detected");

        UrlMapping urlMapping = new UrlMapping(longUrl, shortUrl, createdAt, expiryTimeInHours);
        boolean result = URLRepository.getInstance().put(shortUrl, urlMapping);
        if (result)
            throw new IllegalArgumentException("Custom URL already exists");

        return shortUrl;
    }



    private URLRepository getRepository() {
        return   URLRepository.getInstance();
    }

    // Bulk shorten
    public Map<String, String> bulkShorten(List<String> urls) throws NoSuchAlgorithmException {
        Map<String, String> result = new HashMap<>();
        for (String url : urls) {
            result.put(url, shortenUrl(url));
        }
        return result;
    }

    public String resolve (String shortUrl) {
        UrlMapping urlMapping =  getRepository().get(shortUrl);
        if (urlMapping == null)
            return SHORT_URL_NOT_FOUND;

        else return urlMapping.getLongURL();
    }

}
