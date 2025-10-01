package dev.natangts.urlshortener.controller;

import dev.natangts.urlshortener.dto.NewUrlDTO;
import dev.natangts.urlshortener.entity.Url;
import dev.natangts.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/api/shorten")
    public ResponseEntity shorten(@RequestBody NewUrlDTO data){
        try {
            Url url = urlService.shorten(data);
            return ResponseEntity.ok().body(url.getShortUrl());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{shortenUrl}")
    public ResponseEntity getUrl(@PathVariable("shortenUrl") String shortenUrl){
        try {
            Url url = urlService.getUrlByShortUrl(shortenUrl);

            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(URI.create(url.getUrl()));

            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
