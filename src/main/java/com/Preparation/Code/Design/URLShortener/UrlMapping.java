package com.Preparation.Code.Design.URLShortener;

import java.time.LocalDateTime;

public class UrlMapping {
    private final String longURL;
    private final String shortURL;
    private final LocalDateTime createdAt;
    private final LocalDateTime expiresAt;

    public UrlMapping(String longURL, String shortURL, LocalDateTime createdAt, int expiresAfterInHours) throws IllegalArgumentException {
         if (longURL.isEmpty() || shortURL.isEmpty())
             throw new IllegalArgumentException();
        this.longURL = longURL;
        this.shortURL = shortURL;
        this.createdAt = createdAt;
        this.expiresAt =  createdAt.plusHours(expiresAfterInHours);
    }

    public String getLongURL() {
        return longURL;
    }

    public String getShortURL() {
        return shortURL;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public boolean isExpired() {
        if (this.expiresAt != null && LocalDateTime.now().isAfter(this.expiresAt))
            return true;
        return false;
    }
}
