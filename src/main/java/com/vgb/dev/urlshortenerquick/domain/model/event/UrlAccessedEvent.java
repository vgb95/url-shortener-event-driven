package com.vgb.dev.urlshortenerquick.domain.model.event;

import java.time.Instant;

public class UrlAccessedEvent implements DomainEvent {

    private final String shortCode;
    private final String originalUrl;
    private final Instant occurredOn;

    public UrlAccessedEvent(String shortCode, String originalUrl) {
        this.shortCode = shortCode;
        this.originalUrl = originalUrl;
        this.occurredOn = Instant.now();
    }

    public String getShortCode() { return shortCode; }

    public String getOriginalUrl() { return originalUrl; }

    @Override
    public Instant occurredOn() { return occurredOn; }
}
