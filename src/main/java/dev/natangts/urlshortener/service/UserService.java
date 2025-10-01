package dev.natangts.urlshortener.service;

import dev.natangts.urlshortener.dto.LoginDTO;
import dev.natangts.urlshortener.dto.RegisterDTO;
import dev.natangts.urlshortener.entity.User;
import dev.natangts.urlshortener.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(RegisterDTO data) throws Exception {
        if(userRepository.findByEmail(data.email()) != null){
            throw new Exception("Email already exists");
        }

        User user = new User();
        user.setEmail(data.email());
        user.setPassword(passwordEncoder.encode(data.password()));
        user.setUsername(data.username());
        userRepository.save(user);

        return user;
    }

    public User login(LoginDTO data) throws Exception {
        if(userRepository.findByEmail(data.email()) == null){
            throw new Exception("Email or password incorrect");
        }

        User user = userRepository.findByEmail(data.email());
        if (passwordEncoder.matches(data.password(), user.getPassword())) {
            user.setLastLogin(LocalDateTime.now());
            userRepository.save(user);
            return user;
        }

        throw new Exception("Email or password incorrect");
    }

    public String generateApiKey(User user) throws Exception {
        String uuid = UUID.randomUUID().toString();
        if(user.getApiKey() != null && user.getExpireApikey().isAfter(LocalDateTime.now())){
            throw new Exception("User already has an API key");
        }
        user.setApiKey(uuid);
        user.setExpireApikey(LocalDateTime.now().plusHours(6));
        userRepository.save(user);
        return uuid;
    }
}
