package com.vgb.dev.urlshortenerquick.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Url {

    private Long id;
    private String originalUrl;
    private String shortCode;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private long clickCount;

    public Url(String originalUrl) {
        if (originalUrl == null || originalUrl.isBlank()) {
            throw new IllegalArgumentException("originalUrl must not be null or blank");
        }
        this.originalUrl = originalUrl;
        this.createdAt = LocalDateTime.now();
        this.clickCount = 0;
    }

    public Url(Long id, String originalUrl, String shortCode, LocalDateTime createdAt, LocalDateTime expiresAt, long clickCount) {
        this.id = id;
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.clickCount = clickCount;
    }

    public void assignShortCode(String shortCode) {
        this.shortCode = Objects.requireNonNull(shortCode, "shortCode must not be null");
    }

    public void registerClick() {
        this.clickCount++;
    }

    public boolean isExpired() {
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }

    public Long getId() { return id; }

    public String getOriginalUrl() { return originalUrl; }

    public String getShortCode() { return shortCode; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public LocalDateTime getExpiresAt() { return expiresAt; }

    public long getClickCount() { return clickCount; }
}
