package org.bhupendra.year26.urlshortner;

public interface UrlRepository {
    void save(UrlMapping urlMapping);
    UrlMapping findByShortUrl(String shortUrl);
}
