package com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest;

import com.vgb.dev.urlshortenerquick.domain.ports.in.ResolveUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.in.ShortenUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;
import com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest.dto.ShortenUrlRequest;
import com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest.dto.ShortenUrlResponse;
import com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest.dto.UrlListResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
public class UrlController {

    private final ShortenUrlUseCase shortenUrlUseCase;
    private final ResolveUrlUseCase resolveUrlUseCase;
    private final UrlRepositoryPort urlRepository;

    public UrlController(ShortenUrlUseCase shortenUrlUseCase, ResolveUrlUseCase resolveUrlUseCase, UrlRepositoryPort urlRepository) {
        this.shortenUrlUseCase = shortenUrlUseCase;
        this.resolveUrlUseCase = resolveUrlUseCase;
        this.urlRepository = urlRepository;
    }

    @PostMapping("/api/v1/urls")
    public ResponseEntity<ShortenUrlResponse> shortenUrl(@RequestBody ShortenUrlRequest request, HttpServletRequest httpRequest) {
        var shortCode = shortenUrlUseCase.shortenUrl(request.getUrl());
        var shortUrl = buildShortUrl(httpRequest, shortCode);
        var response = new ShortenUrlResponse(shortCode, shortUrl);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/v1/urls")
    public ResponseEntity<List<UrlListResponse>> listUrls() {
        var urls = urlRepository.findAll().stream()
                .map(u -> new UrlListResponse(u.getId(), u.getOriginalUrl(), u.getShortCode(), u.getCreatedAt(), u.getClickCount()))
                .toList();
        return ResponseEntity.ok(urls);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginal(@PathVariable String shortCode) {
        var originalUrl = resolveUrlUseCase.resolveUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }

    private String buildShortUrl(HttpServletRequest request, String shortCode) {
        return "%s://%s:%d/%s".formatted(
                request.getScheme(),
                request.getServerName(),
                request.getServerPort(),
                shortCode
        );
    }
}
