package com.urilvv.service.scheduler;

import com.github.benmanes.caffeine.cache.LoadingCache;
import com.urilvv.repository.ShortenedUrlRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExpiryTimeScheduler {

    private final ShortenedUrlRepository shortenedUrlRepository;
    private final LoadingCache<String, Optional<String>> shortenedUrlCache;

    private static final int DELETION_BATCH_SIZE = 5000;

    @Scheduled(cron = "0 */2 * * * *")
    public void expiredUrlsCleanup() {
        Instant instant = Instant.now();
        int totalDeleted = 0;
        List<String> expiredRecordsIds;

        do {
            expiredRecordsIds = shortenedUrlRepository.findAllExpiredUrls(instant, DELETION_BATCH_SIZE);

            if (!expiredRecordsIds.isEmpty()) {
                shortenedUrlRepository.deleteAllByIdInBatch(expiredRecordsIds);
                expiredRecordsIds.forEach(id -> shortenedUrlCache.put(id, Optional.empty()));
                totalDeleted += expiredRecordsIds.size();
            }

        } while (!expiredRecordsIds.isEmpty());

        if (totalDeleted > 0) {
            log.trace("Deleted {} records for expired URLs", totalDeleted);
        }
    }

}
