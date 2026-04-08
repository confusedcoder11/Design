package org.bhupendra.year26.urlshortner;

public class UrlShortnerService {

    private static final String DOMAIN = "http://short.ly/";

    private final UrlRepository urlRepository;
    private final UniqueKeyGenerator uniqueKeyGenerator;
    private final Base62Encoder base62Encoder;

    public UrlShortnerService(UrlRepository urlRepository, UniqueKeyGenerator keyGenerator, Base62Encoder encoder) {
        this.urlRepository = urlRepository;
        this.uniqueKeyGenerator = keyGenerator;
        this.base62Encoder = encoder;
    }

    // input long url
    public String shortUrl(String url) {
        long nextId = uniqueKeyGenerator.nextId();
        String shortKey = base62Encoder.encode(nextId);

        UrlMapping mapping = new UrlMapping(url, shortKey);
        urlRepository.save(mapping);

        return DOMAIN + shortKey;
    }

    // input short url
    public String redirectUrl(String url) {
        String shortKey = url.substring(url.lastIndexOf('/') + 1);
        UrlMapping mapping = urlRepository.findByShortUrl(shortKey);
        if (mapping != null) {
            return mapping.getLongUrl();
        }
        return null;
    }
}
