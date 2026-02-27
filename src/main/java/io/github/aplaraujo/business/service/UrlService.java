package io.github.aplaraujo.business.service;

import io.github.aplaraujo.infrastructure.entity.Url;
import io.github.aplaraujo.infrastructure.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final UrlRepository repository;

    public String encurtarUrl(String originalUrl) {
        String shortUrl = gerarUrlCurta();
        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortUrl(shortUrl);
        url.setExpirationDate(LocalDateTime.now().plusDays(30));
        repository.save(url);
        return shortUrl;
    }

    public Optional<Url> obterUrlOriginal(String shortUrl) {
        Optional<Url> urlOptional = repository.findByShortUrl(shortUrl);
        if (urlOptional.isPresent()) {
            Url url = urlOptional.get();
            if (url.getExpirationDate().isAfter(LocalDateTime.now())) {
                return Optional.of(url);
            } else {
                repository.delete(url);
            }
        }
        return Optional.empty();
    }

    // Método para encurtar a URL
    private String gerarUrlCurta() {
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder shortUrl = new StringBuilder();
        Random random = new Random();
        int length = 5 + random.nextInt(6);

        for(int i = 0; i < length; i++) {
            shortUrl.append(characters.charAt(random.nextInt(characters.length())));
        }
        return shortUrl.toString();
    }
}
