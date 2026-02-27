package io.github.aplaraujo.controller;

import io.github.aplaraujo.business.service.UrlService;
import io.github.aplaraujo.infrastructure.entity.Url;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/url")
@RequiredArgsConstructor
public class UrlController {
    private final UrlService service;

    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> encurtarUrl(@RequestBody Map<String, String> request) {
        String originalUrl = request.get("url");
        String shortUrl = service.encurtarUrl(originalUrl);
        Map<String, String> response = new HashMap<String, String>();
        response.put("url", "https://xxx.com/" + shortUrl);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Object> redirecionalParaUrlOriginal(@PathVariable String shortUrl) {
        Optional<Url> urlOptional = service.obterUrlOriginal(shortUrl);

        if (urlOptional.isPresent()) {
            Url url = urlOptional.get();
            System.out.println("Redirecionando para " + url.getOriginalUrl());
            return ResponseEntity.status(302).location(URI.create(url.getOriginalUrl())).build();
        }
        System.out.println("URL não encontrada ou expirada!");
        return ResponseEntity.notFound().build();
    }
}
