package com.urilvv.service.impl;

import com.github.benmanes.caffeine.cache.LoadingCache;
import com.urilvv.model.ShortenedUrl;
import com.urilvv.repository.ShortenedUrlRepository;
import com.urilvv.service.ShortenedUrlService;
import com.urilvv.service.util.ShortenedUrlGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.net.URISyntaxException;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ShortenedUrlServiceImpl implements ShortenedUrlService {

    private final ShortenedUrlGenerator shortenedUrlGenerator;
    private final ShortenedUrlRepository repository;
    private final LoadingCache<String, Optional<String>> shortenedUrlCache;

    @Override
    public String generate(String originalUrl) throws URISyntaxException {
        ShortenedUrl shortenedUrl = shortenedUrlGenerator.generateShortenedUrl(originalUrl);
        repository.save(shortenedUrl);
        return shortenedUrl.getShortenedUrl();
    }

    @Override
    public Optional<String> getOriginalUrlByShortenedUrl(String shortenedUrl) {
        return  shortenedUrlCache.get(shortenedUrl);
    }

}
