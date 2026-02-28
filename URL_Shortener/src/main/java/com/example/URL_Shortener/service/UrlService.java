package com.example.URL_Shortener.service;

import com.example.URL_Shortener.dto.UrlRequest;
import com.example.URL_Shortener.entity.Url;
import com.example.URL_Shortener.repository.UrlRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final UrlRepo urlRepository;

    public Url createShortUrl(UrlRequest urlRequest) {
        Optional<Url> existingUrl = urlRepository.findByOriginalUrl(urlRequest.getOriginalUrl());

        if (existingUrl.isPresent()) {
            return existingUrl.get();
        }

        String shortUrl = generateShortUrl();

        Url url = Url.builder().
                originalUrl(urlRequest.getOriginalUrl()).
                shortenUrl(shortUrl).
                createdAt(LocalDateTime.now()).
                expiresAt(urlRequest.getValidity()).
                build();

        return urlRepository.save(url);


    }


    public Url getOriginalUrl(String shortUrl) {
        Url url = urlRepository.findByShortenUrl(shortUrl).orElseThrow(() -> new RuntimeException("Url not found"));

        if(url.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("url expired");
        }

        return url;
    }


    private String generateShortUrl() {

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        String code;

        while (true) {

            sb.setLength(0);

            for (int i = 0; i < 6; i++) {
                sb.append(chars.charAt(random.nextInt(chars.length())));
            }

            code = sb.toString();

            if (!urlRepository.findByShortenUrl(code).isPresent()) {
                break;
            }
        }

        return code;
    }


}
