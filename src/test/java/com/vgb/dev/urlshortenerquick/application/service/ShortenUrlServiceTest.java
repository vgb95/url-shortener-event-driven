package com.vgb.dev.urlshortenerquick.application.service;

import com.vgb.dev.urlshortenerquick.domain.exception.InvalidUrlException;
import com.vgb.dev.urlshortenerquick.domain.model.event.DomainEvent;
import com.vgb.dev.urlshortenerquick.domain.model.event.UrlCreatedEvent;
import com.vgb.dev.urlshortenerquick.domain.ports.out.EventPublisherPort;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ShortenUrlServiceTest {

    private UrlRepositoryPort urlRepository;
    private EventPublisherPort eventPublisher;
    private ShortenUrlService service;

    @BeforeEach
    void setUp() {
        urlRepository = mock(UrlRepositoryPort.class);
        eventPublisher = mock(EventPublisherPort.class);
        service = new ShortenUrlService(urlRepository, eventPublisher);
    }

    @Test
    void shouldShortenValidUrl() {
        var shortCode = service.shortenUrl("https://example.com");
        assertNotNull(shortCode);
        assertEquals(7, shortCode.length());
        verify(urlRepository).save(any());
        verify(eventPublisher).publish(any(UrlCreatedEvent.class));
    }

    @Test
    void shouldThrowWhenUrlIsNull() {
        assertThrows(InvalidUrlException.class, () -> service.shortenUrl(null));
        verifyNoInteractions(urlRepository, eventPublisher);
    }

    @Test
    void shouldThrowWhenUrlIsEmpty() {
        assertThrows(InvalidUrlException.class, () -> service.shortenUrl(""));
        verifyNoInteractions(urlRepository, eventPublisher);
    }

    @Test
    void shouldThrowWhenUrlHasNoScheme() {
        assertThrows(InvalidUrlException.class, () -> service.shortenUrl("example.com"));
        verifyNoInteractions(urlRepository, eventPublisher);
    }

    @Test
    void shouldAcceptHttpsUrl() {
        var shortCode = service.shortenUrl("https://example.com/path?q=1");
        assertNotNull(shortCode);
        verify(urlRepository).save(any());
        verify(eventPublisher).publish(any(DomainEvent.class));
    }

    @Test
    void shouldAcceptHttpUrl() {
        var shortCode = service.shortenUrl("http://example.com");
        assertNotNull(shortCode);
        verify(urlRepository).save(any());
        verify(eventPublisher).publish(any(DomainEvent.class));
    }
}
