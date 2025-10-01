package dev.natangts.urlshortener.controller;


import dev.natangts.urlshortener.dto.LoginDTO;
import dev.natangts.urlshortener.dto.RegisterDTO;
import dev.natangts.urlshortener.entity.User;
import dev.natangts.urlshortener.repository.UserRepository;
import dev.natangts.urlshortener.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/api/register")
    public ResponseEntity registerUser(@RequestBody RegisterDTO data) {
        try {
            userService.register(data);
            return ResponseEntity.ok().body("User registered successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/api/get-api-key")
    public ResponseEntity getApiKey(@RequestBody LoginDTO data) {
        try {
            User user = userService.login(data);
            String apiKey = userService.generateApiKey(user);
            return ResponseEntity.ok().body(apiKey);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
