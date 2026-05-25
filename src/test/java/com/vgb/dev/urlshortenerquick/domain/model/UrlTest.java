package com.vgb.dev.urlshortenerquick.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UrlTest {

    @Test
    void shouldCreateUrlWithValidUrl() {
        var url = new Url("https://example.com");
        assertEquals("https://example.com", url.getOriginalUrl());
        assertNotNull(url.getCreatedAt());
        assertEquals(0, url.getClickCount());
        assertNull(url.getShortCode());
    }

    @Test
    void shouldThrowWhenUrlIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Url(null));
    }

    @Test
    void shouldThrowWhenUrlIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Url("   "));
    }

    @Test
    void shouldAssignShortCode() {
        var url = new Url("https://example.com");
        url.assignShortCode("abc1234");
        assertEquals("abc1234", url.getShortCode());
    }

    @Test
    void shouldThrowWhenAssigningNullShortCode() {
        var url = new Url("https://example.com");
        assertThrows(NullPointerException.class, () -> url.assignShortCode(null));
    }

    @Test
    void shouldRegisterClick() {
        var url = new Url("https://example.com");
        url.registerClick();
        assertEquals(1, url.getClickCount());
        url.registerClick();
        assertEquals(2, url.getClickCount());
    }

    @Test
    void shouldBeExpiredWhenExpiresAtIsBeforeNow() {
        var url = new Url("https://example.com");
        url = new Url(1L, "https://example.com", "abc1234", LocalDateTime.now(), LocalDateTime.now().minusDays(1), 0);
        assertTrue(url.isExpired());
    }

    @Test
    void shouldNotBeExpiredWhenExpiresAtIsNull() {
        var url = new Url("https://example.com");
        assertFalse(url.isExpired());
    }

    @Test
    void shouldNotBeExpiredWhenExpiresAtIsInFuture() {
        var url = new Url(1L, "https://example.com", "abc1234", LocalDateTime.now(), LocalDateTime.now().plusDays(1), 0);
        assertFalse(url.isExpired());
    }
}
