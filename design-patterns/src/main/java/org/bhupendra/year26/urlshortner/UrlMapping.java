package org.bhupendra.year26.urlshortner;

import lombok.Getter;

@Getter
public class UrlMapping {
    private final String longUrl;
    private final String shortUrl;

    public UrlMapping(String longUrl, String shortUrl) {
        this.longUrl = longUrl;
        this.shortUrl = shortUrl;
    }
}
