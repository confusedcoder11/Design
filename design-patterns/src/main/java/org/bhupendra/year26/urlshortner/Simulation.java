package org.bhupendra.year26.urlshortner;

public class Simulation {
    public static void main(String[] args) {
        UrlRepository urlRepository = new InMemoryUrlRepository();
        UniqueKeyGenerator keyGenerator = new UniqueKeyGenerator();
        Base62Encoder encoder = new Base62Encoder();

        UrlShortnerService urlShortnerService = new UrlShortnerService(
          urlRepository,
          keyGenerator,
          encoder
        );

        String shortUrl1 = urlShortnerService.shortUrl("https://www.google.com");
        String shortUrl2 = urlShortnerService.shortUrl("https://leetcode.com/problems");

        System.out.println("Shorten URL: " + shortUrl1);
        System.out.println("Shorten URL: " + shortUrl2);

        System.out.println("Expanded 1: " + urlShortnerService.redirectUrl(shortUrl1));
        System.out.println("Expanded 2: " + urlShortnerService.redirectUrl(shortUrl2));

    }
}
