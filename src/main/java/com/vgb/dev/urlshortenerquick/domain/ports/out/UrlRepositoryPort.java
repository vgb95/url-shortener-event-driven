package com.vgb.dev.urlshortenerquick.domain.ports.out;

import com.vgb.dev.urlshortenerquick.domain.model.Url;

import java.util.List;
import java.util.Optional;

public interface UrlRepositoryPort {
    void save(Url url);
    Optional<Url> findByCode(String code);
    List<Url> findAll();
}
