package com.vgb.dev.urlshortenerquick.infrastructure.adapter.out.persistence;

import com.vgb.dev.urlshortenerquick.domain.model.Url;
import com.vgb.dev.urlshortenerquick.domain.ports.out.UrlRepositoryPort;

import java.util.List;
import java.util.Optional;

public class JpaUrlRepositoryAdapter implements UrlRepositoryPort {

    private final SpringDataJpaUrlRepository springRepository;

    public JpaUrlRepositoryAdapter(SpringDataJpaUrlRepository springRepository) {
        this.springRepository = springRepository;
    }

    @Override
    public void save(Url url) {
        var entity = toEntity(url);
        var saved = springRepository.save(entity);
        url.assignShortCode(saved.getShortCode());
    }

    @Override
    public Optional<Url> findByCode(String code) {
        return springRepository.findByShortCode(code).map(this::toDomain);
    }

    @Override
    public List<Url> findAll() {
        return springRepository.findAll().stream().map(this::toDomain).toList();
    }

    private UrlJpaEntity toEntity(Url url) {
        return new UrlJpaEntity(
                url.getId(),
                url.getOriginalUrl(),
                url.getShortCode(),
                url.getCreatedAt(),
                url.getExpiresAt(),
                url.getClickCount()
        );
    }

    private Url toDomain(UrlJpaEntity entity) {
        return new Url(
                entity.getId(),
                entity.getOriginalUrl(),
                entity.getShortCode(),
                entity.getCreatedAt(),
                entity.getExpiresAt(),
                entity.getClickCount()
        );
    }
}
