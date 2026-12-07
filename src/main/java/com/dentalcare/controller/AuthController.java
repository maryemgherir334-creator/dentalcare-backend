package com.dentalcare.controller;

import com.dentalcare.model.User;
import com.dentalcare.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public User login(@RequestBody Map<String, String> credentials) {
        String rawUser = credentials.get("username");
        String rawPwd = credentials.get("pwd");
        String username = rawUser != null ? rawUser.trim() : "";
        String pwd = rawPwd != null ? rawPwd.trim() : "";

        if (username.isEmpty() || pwd.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Veuillez remplir tous les champs");
        }

        return userRepository.findByUsernameAndPwd(username, pwd)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Nom d'utilisateur ou mot de passe incorrect !"));
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public User signup(@Valid @RequestBody User user) {
        if (userRepository.existsById(user.getCin())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce CIN existe déjà");
        }
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce nom d'utilisateur existe déjà");
        }
        return userRepository.save(user);
    }
}
