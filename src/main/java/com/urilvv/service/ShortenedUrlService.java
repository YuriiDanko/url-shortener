package com.urilvv.service;

import java.net.URISyntaxException;
import java.util.Optional;

public interface ShortenedUrlService {

    String generate(String originalUrl) throws URISyntaxException;
    Optional<String> getOriginalUrlByShortenedUrl(String shortenedUrl);

}
