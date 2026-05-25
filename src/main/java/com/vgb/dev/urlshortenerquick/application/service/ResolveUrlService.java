package com.vgb.dev.urlshortenerquick.application.service;

import com.vgb.dev.urlshortenerquick.domain.exception.UrlNotFoundException;
import com.vgb.dev.urlshortenerquick.domain.model.event.UrlAccessedEvent;
import com.vgb.dev.urlshortenerquick.domain.ports.in.ResolveUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.out.EventPublisherPort;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;

public class ResolveUrlService implements ResolveUrlUseCase {

    private final UrlRepositoryPort urlRepository;
    private final EventPublisherPort eventPublisher;

    public ResolveUrlService(UrlRepositoryPort urlRepository, EventPublisherPort eventPublisher) {
        this.urlRepository = urlRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public String resolveUrl(String shortCode) {
        var urlOpt = urlRepository.findByCode(shortCode);
        if (urlOpt.isEmpty()) {
            throw new UrlNotFoundException(shortCode);
        }

        var url = urlOpt.get();

        if (url.isExpired()) {
            throw new UrlNotFoundException(shortCode);
        }

        url.registerClick();
        urlRepository.save(url);
        eventPublisher.publish(new UrlAccessedEvent(shortCode, url.getOriginalUrl()));

        return url.getOriginalUrl();
    }
}
