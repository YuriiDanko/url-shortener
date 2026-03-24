package com.urilvv.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "urls", indexes = {@Index(name = "idx_short_url", columnList = "shortened_url"), @Index(name = "idx_expiry_time", columnList = "expiry_time")})
public class ShortenedUrl {

    @Id
    private String id;
    private String originalUrl;
    private String shortenedUrl;
    private Instant expiryTime;

}
