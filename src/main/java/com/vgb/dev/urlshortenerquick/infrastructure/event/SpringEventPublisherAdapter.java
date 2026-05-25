package com.vgb.dev.urlshortenerquick.infrastructure.event;

import com.vgb.dev.urlshortenerquick.domain.model.event.DomainEvent;
import com.vgb.dev.urlshortenerquick.domain.ports.out.EventPublisherPort;
import org.springframework.context.ApplicationEventPublisher;

public class SpringEventPublisherAdapter implements EventPublisherPort {

    private final ApplicationEventPublisher springEventPublisher;

    public SpringEventPublisherAdapter(ApplicationEventPublisher springEventPublisher) {
        this.springEventPublisher = springEventPublisher;
    }

    @Override
    public void publish(DomainEvent event) {
        springEventPublisher.publishEvent(event);
    }
}
