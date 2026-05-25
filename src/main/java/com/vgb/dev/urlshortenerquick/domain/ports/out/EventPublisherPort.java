package com.vgb.dev.urlshortenerquick.domain.ports.out;

import com.vgb.dev.urlshortenerquick.domain.model.event.DomainEvent;

public interface EventPublisherPort {
    void publish(DomainEvent event);
}
