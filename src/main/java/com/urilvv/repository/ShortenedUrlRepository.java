package com.urilvv.repository;

import com.urilvv.model.ShortenedUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface ShortenedUrlRepository extends JpaRepository<ShortenedUrl, String> {

    @Query("SELECT url FROM ShortenedUrl url WHERE url.shortenedUrl = :shortenedUrl")
    Optional<ShortenedUrl> getReferenceByShortenedUrl(@Param("shortenedUrl") String shortenedUrl);
    @Query("SELECT url.originalUrl FROM ShortenedUrl url WHERE url.shortenedUrl = :shortenedUrl")
    Optional<String> getOriginalUrlByShortenedUrl(@Param("shortenedUrl") String shortenedUrl);
    @Query(value = "SELECT id FROM urls WHERE expiry_time <= :cutoff LIMIT :limit", nativeQuery = true)
    List<String> findAllExpiredUrls(@Param("cutoff") Instant cutoff, @Param("limit") int limit);

}
