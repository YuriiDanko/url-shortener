package com.urilvv.service.util;

import com.github.f4b6a3.uuid.UuidCreator;
import com.urilvv.model.ShortenedUrl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.math.BigInteger;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class ShortenedUrlGenerator {

    private static final int URL_TTL_MINUTES = 30; // Test amount of time - can be changed
    private static final String BASE62_ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public ShortenedUrl generateShortenedUrl(String originalUrl) throws URISyntaxException {
        if (StringUtils.isBlank(originalUrl)) {
            throw new IllegalArgumentException();
        }
        URI sortedUri = sortQueryParams(new URI(originalUrl));
        UUID id = UuidCreator.getTimeOrderedEpoch();
        return ShortenedUrl.builder()
                .id(id.toString())
                .originalUrl(sortedUri.toString())
                .shortenedUrl(generateSlug(id))
                .expiryTime(Instant.now()
                        .plus(URL_TTL_MINUTES, ChronoUnit.MINUTES)
                )
                .build();
    }

    private URI sortQueryParams(URI uri) throws URISyntaxException {
        String queryParams = uri.getQuery();
        if (StringUtils.isBlank(queryParams)) {
            return uri;
        }
        String sortedQueryParams = Arrays.stream(queryParams.split("&"))
                .sorted()
                .collect(Collectors.joining("&"));

        return new URI(
                uri.getScheme(),
                uri.getAuthority(),
                uri.getPath(),
                sortedQueryParams,
                uri.getFragment()
        );
    }

    private String generateSlug(UUID id) {
        long mostSignificant = id.getMostSignificantBits();
        long leastSignificant = id.getLeastSignificantBits();

        byte[] bytes = new byte[16];
        for (int i = 0; i < 8; i++) {
            bytes[i] = (byte) (mostSignificant >>> (8 * (7 - i)));
            bytes[8 + i] = (byte) (leastSignificant >>> (8 * (7 - i)));
        }
        BigInteger bigInteger = new BigInteger(1, bytes);

        StringBuilder sb = new StringBuilder();

        while (bigInteger.compareTo(BigInteger.ZERO) > 0) {
            BigInteger[] quotientAndRemainder = bigInteger.divideAndRemainder(BigInteger.valueOf(62));
            sb.append(BASE62_ALPHABET.charAt(quotientAndRemainder[1].intValue()));
            bigInteger = quotientAndRemainder[0];
        }

        // Using only the first 8 bytes - to make shortenedUrl relatively small
        return sb.reverse().substring(0, 8);
    }

}
