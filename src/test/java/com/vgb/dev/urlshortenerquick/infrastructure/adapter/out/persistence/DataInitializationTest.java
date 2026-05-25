package com.vgb.dev.urlshortenerquick.infrastructure.adapter.out.persistence;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class DataInitializationTest {

    @Autowired
    private SpringDataJpaUrlRepository repository;

    @Test
    void shouldLoadPredefinedDataset() {
        var urls = repository.findAll();
        assertTrue(urls.size() >= 4, "Expected at least 4 preloaded URLs, got " + urls.size());

        var github = repository.findByShortCode("github");
        assertTrue(github.isPresent());
        assertEquals("https://github.com/anomalyco/opencode", github.get().getOriginalUrl());
        assertEquals(42, github.get().getClickCount());
    }
}
