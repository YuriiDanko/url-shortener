package com.urilvv.service;

import com.urilvv.model.ShortenedUrl;

import java.net.URISyntaxException;
import java.util.Optional;

public interface ShortenedUrlService {

    String generate(String originalUrl) throws URISyntaxException;
    Optional<ShortenedUrl> getShortenedUrlObj(String shortenedUrl);

}
