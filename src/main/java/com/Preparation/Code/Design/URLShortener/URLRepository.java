package com.Preparation.Code.Design.URLShortener;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class URLRepository {
    private final Map<String, UrlMapping> store;

    private URLRepository() {
        store = new ConcurrentHashMap<>();
    }

    public boolean put(String shortUrl, UrlMapping urlMapping) {
        if (store.containsKey(shortUrl))
            return false;

        return store.putIfAbsent(shortUrl, urlMapping) == null;
    }

    public UrlMapping get(String shortUrl) {
        UrlMapping urlMapping = this.store.get(shortUrl);
        if (urlMapping.isExpired()) {
            remove(shortUrl);
            return null;
        }
        return urlMapping;
    }

    public boolean remove(String shortUrl) {
        if (!store.containsKey(shortUrl))
            return false;

        store.remove(shortUrl);
        return true;
    }

    public static class Holder {
        private static final URLRepository INSTANCE = new URLRepository();
    }

    public static URLRepository getInstance() {
        return Holder.INSTANCE;
    }

}
