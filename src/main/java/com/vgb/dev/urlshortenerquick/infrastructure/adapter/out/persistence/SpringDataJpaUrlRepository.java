package com.vgb.dev.urlshortenerquick.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataJpaUrlRepository extends JpaRepository<UrlJpaEntity, Long> {
    Optional<UrlJpaEntity> findByShortCode(String shortCode);
}
