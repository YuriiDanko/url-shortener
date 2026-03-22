package com.urilvv.controller;

import com.urilvv.model.ShortenedUrl;
import com.urilvv.service.ShortenedUrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@Controller
@RequestMapping("/shortened-url")
@RequiredArgsConstructor
public class ShortenedUrlController {

    private final ShortenedUrlService shortenedUrlService;

    @PostMapping("/")
    public ResponseEntity<String> generate(@RequestParam("originalUrl") String originalUrl) {
        try {
            return ResponseEntity.ok(shortenedUrlService.generate(originalUrl));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request");
        }
    }

    @GetMapping("/{shortenedUrl}")
    public ResponseEntity<?> redirect(@PathVariable("shortenedUrl") String shortenedUrl) {
        Optional<ShortenedUrl> shortenedUrlOpt = shortenedUrlService.getShortenedUrlObj(shortenedUrl);

        return shortenedUrlOpt.map(url -> ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url.getOriginalUrl()))
                .build()).orElseGet(() -> ResponseEntity.notFound().build());
    }

}
