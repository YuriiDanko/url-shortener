package com.urilvv.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "urls", indexes = @Index(name = "idx_short_url", columnList = "shortened_url"))
public class ShortenedUrl {

    @Id
    private String id;
    private String originalUrl;
    private String shortenedUrl;

}
