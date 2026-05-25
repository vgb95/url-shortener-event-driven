package com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest.dto;

import java.time.LocalDateTime;

public class UrlListResponse {

    private Long id;
    private String originalUrl;
    private String shortCode;
    private LocalDateTime createdAt;
    private long clickCount;

    public UrlListResponse() {}

    public UrlListResponse(Long id, String originalUrl, String shortCode, LocalDateTime createdAt, long clickCount) {
        this.id = id;
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.createdAt = createdAt;
        this.clickCount = clickCount;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOriginalUrl() { return originalUrl; }
    public void setOriginalUrl(String originalUrl) { this.originalUrl = originalUrl; }

    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public long getClickCount() { return clickCount; }
    public void setClickCount(long clickCount) { this.clickCount = clickCount; }
}
