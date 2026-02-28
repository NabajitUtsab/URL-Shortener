package com.example.URL_Shortener.controller;

import com.example.URL_Shortener.dto.GetResponse;
import com.example.URL_Shortener.dto.SuccessResponse;
import com.example.URL_Shortener.dto.UrlRequest;
import com.example.URL_Shortener.entity.Url;
import com.example.URL_Shortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private  final UrlService urlService;

    @PostMapping("/api/shorten")
    public ResponseEntity<SuccessResponse> shortenUrl(@RequestBody UrlRequest urlRequest) {

        Url url = urlService.createShortUrl(urlRequest);
        SuccessResponse successResponse = SuccessResponse.builder().
                shortUrl("http://localhost:8080/r/"+url.getShortenUrl()).
                originalUrl(url.getOriginalUrl()).
                expiresAt(url.getExpiresAt()).
                build();

        return ResponseEntity.ok(successResponse);
    }


    @GetMapping("r/{shortUrl}")
    public ResponseEntity<?> getUrl(@PathVariable String shortUrl) {
        try{
            Url url = urlService.getOriginalUrl(shortUrl);
            GetResponse getResponse =GetResponse.builder().
                    originalUrl(url.getOriginalUrl()).
                    expiresAt(url.getExpiresAt()).
                    build();

            return ResponseEntity.ok(getResponse);
        }
        catch (RuntimeException e){

            if(e.getMessage().equals("url expired")){
                return ResponseEntity.ok(Map.of("message", "url expired"));
            }
        }

        return new ResponseEntity<>("Url not found",HttpStatus.NOT_FOUND);
    }

}
