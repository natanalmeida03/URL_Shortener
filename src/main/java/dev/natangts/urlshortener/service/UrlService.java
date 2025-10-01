package dev.natangts.urlshortener.service;

import dev.natangts.urlshortener.dto.NewUrlDTO;
import dev.natangts.urlshortener.entity.Url;
import dev.natangts.urlshortener.entity.User;
import dev.natangts.urlshortener.repository.UrlRepository;
import dev.natangts.urlshortener.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    @Autowired
    private UserRepository userRepository;

    private static final String CHA = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom random = new SecureRandom();

    public Url shorten(NewUrlDTO data) throws Exception {
        if(userRepository.findByApiKey(data.apiKey()) == null){
            throw new Exception("Invalid API KEY");
        }

        if(urlRepository.findByApiKey(data.apiKey()).size() >= 4){
            throw new Exception("Maximum number of URLs exceeded");
        }

        if(userRepository.findByApiKey(data.apiKey()).getExpireApikey().isBefore(LocalDateTime.now())){
            throw new Exception("API KEY has expired");
        }

        Url url = new Url();
        url.setApiKey(data.apiKey());
        url.setUrl(data.url());
        url.setExpiresAt(LocalDateTime.now().plusDays(7));

        String shortenUrl;
        do {
            StringBuilder sb = new StringBuilder(6);
            for (int i = 0; i < 6; i++) {
                sb.append(CHA.charAt(random.nextInt(CHA.length())));
            }
            shortenUrl = sb.toString();
        } while (urlRepository.findByShortUrl(shortenUrl) != null);

        url.setShortUrl(shortenUrl.toString());
        urlRepository.save(url);

        return url;
    }

    public Url getUrlByShortUrl(String shortUrl) throws Exception{
        if(urlRepository.findByShortUrl(shortUrl) == null){
            throw new Exception("Not Found");
        }

        return urlRepository.findByShortUrl(shortUrl);
    }

    @Scheduled(fixedRate = 3600000)
    public void deleteExpiredUrls() {
        urlRepository.deleteByExpiresAtBefore(LocalDateTime.now());
    }

}
