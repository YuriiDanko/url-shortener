package com.urilvv.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.LoadingCache;
import com.urilvv.repository.ShortenedUrlRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Configuration
public class CacheConfig {

    private static final int CACHE_MAX_SIZE = 1000;
    private static final int CACHE_EXPIRY_TIME_MINUTES = 10;

    @Bean
    public LoadingCache<String, Optional<String>> shortenedUrlCache(ShortenedUrlRepository repository) {
        return Caffeine.newBuilder()
                .maximumSize(CACHE_MAX_SIZE)
                .expireAfterWrite(CACHE_EXPIRY_TIME_MINUTES, TimeUnit.MINUTES)
                .build(repository::getOriginalUrlByShortenedUrl);
    }

}
