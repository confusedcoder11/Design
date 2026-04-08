package org.bhupendra.year26.urlshortner;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUrlRepository implements UrlRepository {
    // short url -> long url
    private final Map<String,UrlMapping> urls;

    public InMemoryUrlRepository() {
        urls = new ConcurrentHashMap<>();
    }
    @Override
    public void save(UrlMapping urlMapping) {
        urls.put(urlMapping.getShortUrl(), urlMapping);
    }

    @Override
    public UrlMapping findByShortUrl(String shortUrl) {
        return urls.get(shortUrl);
    }
}
