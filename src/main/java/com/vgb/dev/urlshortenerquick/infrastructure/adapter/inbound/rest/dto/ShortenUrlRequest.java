package com.vgb.dev.urlshortenerquick.infrastructure.adapter.inbound.rest.dto;

public class ShortenUrlRequest {

    private String url;

    public ShortenUrlRequest() {}

    public ShortenUrlRequest(String url) {
        this.url = url;
    }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}
