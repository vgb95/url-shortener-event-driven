package com.vgb.dev.urlshortenerquick.infrastructure.config;

import com.vgb.dev.urlshortenerquick.application.service.ResolveUrlService;
import com.vgb.dev.urlshortenerquick.application.service.ShortenUrlService;
import com.vgb.dev.urlshortenerquick.domain.ports.in.ResolveUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.in.ShortenUrlUseCase;
import com.vgb.dev.urlshortenerquick.domain.ports.out.EventPublisherPort;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;
import com.vgb.dev.urlshortenerquick.infrastructure.adapter.out.persistence.JpaUrlRepositoryAdapter;
import com.vgb.dev.urlshortenerquick.infrastructure.adapter.out.persistence.SpringDataJpaUrlRepository;
import com.vgb.dev.urlshortenerquick.infrastructure.event.SpringEventPublisherAdapter;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UrlShortenerConfig {

    @Bean
    public UrlRepositoryPort urlRepositoryPort(SpringDataJpaUrlRepository springRepository) {
        return new JpaUrlRepositoryAdapter(springRepository);
    }

    @Bean
    public EventPublisherPort eventPublisherPort(ApplicationEventPublisher springEventPublisher) {
        return new SpringEventPublisherAdapter(springEventPublisher);
    }

    @Bean
    public ShortenUrlUseCase shortenUrlUseCase(UrlRepositoryPort urlRepositoryPort, EventPublisherPort eventPublisherPort) {
        return new ShortenUrlService(urlRepositoryPort, eventPublisherPort);
    }

    @Bean
    public ResolveUrlUseCase resolveUrlUseCase(UrlRepositoryPort urlRepositoryPort, EventPublisherPort eventPublisherPort) {
        return new ResolveUrlService(urlRepositoryPort, eventPublisherPort);
    }
}
