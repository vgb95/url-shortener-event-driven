package com.vgb.dev.urlshortenerquick.application.service;

import com.vgb.dev.urlshortenerquick.domain.exception.UrlNotFoundException;
import com.vgb.dev.urlshortenerquick.domain.model.Url;
import com.vgb.dev.urlshortenerquick.domain.model.event.UrlAccessedEvent;
import com.vgb.dev.urlshortenerquick.domain.ports.out.EventPublisherPort;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ResolveUrlServiceTest {

    private UrlRepositoryPort urlRepository;
    private EventPublisherPort eventPublisher;
    private ResolveUrlService service;

    @BeforeEach
    void setUp() {
        urlRepository = mock(UrlRepositoryPort.class);
        eventPublisher = mock(EventPublisherPort.class);
        service = new ResolveUrlService(urlRepository, eventPublisher);
    }

    @Test
    void shouldResolveExistingShortCode() {
        var url = new Url(1L, "https://example.com", "abc1234", null, null, 0);
        when(urlRepository.findByCode("abc1234")).thenReturn(Optional.of(url));

        var originalUrl = service.resolveUrl("abc1234");

        assertEquals("https://example.com", originalUrl);
        verify(urlRepository).save(url);
        verify(eventPublisher).publish(any(UrlAccessedEvent.class));
    }

    @Test
    void shouldThrowWhenShortCodeNotFound() {
        when(urlRepository.findByCode("nonexistent")).thenReturn(Optional.empty());

        assertThrows(UrlNotFoundException.class, () -> service.resolveUrl("nonexistent"));
        verify(urlRepository, never()).save(any());
        verifyNoInteractions(eventPublisher);
    }

    @Test
    void shouldIncrementClickCountOnResolve() {
        var url = new Url(1L, "https://example.com", "abc1234", null, null, 5);
        when(urlRepository.findByCode("abc1234")).thenReturn(Optional.of(url));

        service.resolveUrl("abc1234");

        assertEquals(6, url.getClickCount());
        verify(urlRepository).save(url);
    }

    @Test
    void shouldThrowWhenUrlIsExpired() {
        var url = mock(Url.class);
        when(url.isExpired()).thenReturn(true);
        when(urlRepository.findByCode("expired")).thenReturn(Optional.of(url));

        assertThrows(UrlNotFoundException.class, () -> service.resolveUrl("expired"));
        verify(urlRepository, never()).save(any());
        verifyNoInteractions(eventPublisher);
    }
}
