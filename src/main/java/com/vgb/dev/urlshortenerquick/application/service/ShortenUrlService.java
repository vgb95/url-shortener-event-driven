package com.vgb.dev.urlshortenerquick.application.service;

import com.vgb.dev.urlshortenerquick.domain.exception.InvalidUrlException;
import com.vgb.dev.urlshortenerquick.domain.model.ShortCodeGenerator;
import com.vgb.dev.urlshortenerquick.domain.model.Url;
import com.vgb.dev.urlshortenerquick.domain.model.event.UrlCreatedEvent;
import com.vgb.dev.urlshortenerquick.domain.ports.in.ShortenUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.out.EventPublisherPort;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;

public class ShortenUrlService implements ShortenUrlUseCase {

    private final UrlRepositoryPort urlRepository;
    private final EventPublisherPort eventPublisher;

    public ShortenUrlService(UrlRepositoryPort urlRepository, EventPublisherPort eventPublisher) {
        this.urlRepository = urlRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public String shortenUrl(String url) {
        validateUrl(url);

        var urlEntity = new Url(url);
        var shortCode = ShortCodeGenerator.generate();
        urlEntity.assignShortCode(shortCode);

        urlRepository.save(urlEntity);
        eventPublisher.publish(new UrlCreatedEvent(urlEntity));

        return shortCode;
    }

    private void validateUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new InvalidUrlException("URL must not be null or empty");
        }
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            throw new InvalidUrlException("URL must start with http:// or https://");
        }
    }
}
