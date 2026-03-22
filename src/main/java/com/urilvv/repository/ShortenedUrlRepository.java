package com.urilvv.repository;

import com.urilvv.model.ShortenedUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShortenedUrlRepository extends JpaRepository<ShortenedUrl, String> {

    @Query("SELECT u FROM ShortenedUrl u WHERE u.shortenedUrl = :shortenedUrl")
    Optional<ShortenedUrl> getReferenceByShortenedUrl(@Param("shortenedUrl") String shortenedUrl);

    Optional<ShortenedUrl> findByShortenedUrl(String shortenedUrl);

}
