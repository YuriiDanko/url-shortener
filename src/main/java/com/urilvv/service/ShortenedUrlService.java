package com.urilvv.service;

import java.net.URISyntaxException;

public interface ShortenedUrlService {

    String generate(String originalUrl) throws URISyntaxException;
    String getShortenedUrlObj(String shortenedUrl);

}
