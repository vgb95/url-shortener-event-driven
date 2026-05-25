package com.vgb.dev.urlshortenerquick.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShortCodeGeneratorTest {

    @Test
    void shouldGenerateCodeOfCorrectLength() {
        var code = ShortCodeGenerator.generate();
        assertEquals(7, code.length());
    }

    @Test
    void shouldGenerateAlphanumericCode() {
        var code = ShortCodeGenerator.generate();
        assertTrue(code.matches("^[a-zA-Z0-9]+$"));
    }

    @Test
    void shouldGenerateUniqueCodes() {
        var code1 = ShortCodeGenerator.generate();
        var code2 = ShortCodeGenerator.generate();
        assertNotEquals(code1, code2);
    }
}
