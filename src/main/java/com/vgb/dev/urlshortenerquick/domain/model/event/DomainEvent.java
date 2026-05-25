package com.vgb.dev.urlshortenerquick.domain.model.event;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
}
