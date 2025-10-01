package dev.natangts.urlshortener.repository;

import dev.natangts.urlshortener.entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface UrlRepository extends JpaRepository<Url, UUID> {
    Url findByShortUrl(String shortUrl);

    List<Url> findByApiKey(String apiKey);

    void deleteByExpiresAtBefore(LocalDateTime expiresAt);
}
