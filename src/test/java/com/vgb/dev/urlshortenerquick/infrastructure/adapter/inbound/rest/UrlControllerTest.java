package com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest;

import com.vgb.dev.urlshortenerquick.domain.exception.InvalidUrlException;
import com.vgb.dev.urlshortenerquick.domain.exception.UrlNotFoundException;
import com.vgb.dev.urlshortenerquick.domain.ports.in.ResolveUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.in.ShortenUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;
import com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class UrlControllerTest {

    private MockMvc mockMvc;
    private ShortenUrlUseCase shortenUrlUseCase;
    private ResolveUrlUseCase resolveUrlUseCase;
    private UrlRepositoryPort urlRepository;

    @BeforeEach
    void setUp() {
        shortenUrlUseCase = mock(ShortenUrlUseCase.class);
        resolveUrlUseCase = mock(ResolveUrlUseCase.class);
        urlRepository = mock(UrlRepositoryPort.class);
        var controller = new UrlController(shortenUrlUseCase, resolveUrlUseCase, urlRepository);
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void shouldReturnShortCodeOnPost() throws Exception {
        when(shortenUrlUseCase.shortenUrl("https://example.com")).thenReturn("abc1234");

        mockMvc.perform(post("/api/v1/urls")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"https://example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortCode").value("abc1234"))
                .andExpect(jsonPath("$.shortUrl").isNotEmpty());
    }

    @Test
    void shouldReturnRedirectOnGet() throws Exception {
        when(resolveUrlUseCase.resolveUrl("abc1234")).thenReturn("https://example.com");

        mockMvc.perform(get("/abc1234"))
                .andExpect(status().isFound())
                .andExpect(header().string("Location", "https://example.com"));
    }

    @Test
    void shouldReturn404WhenCodeNotFound() throws Exception {
        when(resolveUrlUseCase.resolveUrl("invalid")).thenThrow(new UrlNotFoundException("invalid"));

        mockMvc.perform(get("/invalid"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }

    @Test
    void shouldReturn400WhenUrlIsInvalid() throws Exception {
        when(shortenUrlUseCase.shortenUrl("invalid")).thenThrow(new InvalidUrlException("URL must start with http:// or https://"));

        mockMvc.perform(post("/api/v1/urls")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"invalid\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad Request"));
    }
}
