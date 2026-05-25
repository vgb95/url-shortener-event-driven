package com.vgb.dev.urlshortenerquick.domain.model.event;

import com.vgb.dev.urlshortenerquick.domain.model.Url;

import java.time.Instant;

public class UrlCreatedEvent implements DomainEvent {

    private final Url url;
    private final Instant occurredOn;

    public UrlCreatedEvent(Url url) {
        this.url = url;
        this.occurredOn = Instant.now();
    }

    public Url getUrl() { return url; }

    @Override
    public Instant occurredOn() { return occurredOn; }
}
