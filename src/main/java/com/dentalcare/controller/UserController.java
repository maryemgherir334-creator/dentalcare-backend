package com.dentalcare.controller;

import com.dentalcare.model.User;
import com.dentalcare.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getAllUsers(@RequestParam(required = false) String role) {
        if (role != null && !role.isBlank()) {
            return userRepository.findByRoleOrderByFnameAsc(role);
        }
        return userRepository.findAll();
    }

    @GetMapping("/{cin}")
    public User getUserByCin(@PathVariable String cin) {
        return userRepository.findById(cin)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient introuvable avec CIN : " + cin));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@Valid @RequestBody User user) {
        if (userRepository.existsById(user.getCin())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Un patient avec ce CIN existe déjà");
        }
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce nom d'utilisateur existe déjà");
        }
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("Patient");
        }
        return userRepository.save(user);
    }

    @PutMapping("/{cin}")
    public User updateUser(@PathVariable String cin, @Valid @RequestBody User updated) {
        User existing = userRepository.findById(cin)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient introuvable avec CIN : " + cin));

        if (!existing.getUsername().equals(updated.getUsername())
                && userRepository.existsByUsername(updated.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce nom d'utilisateur est déjà utilisé");
        }

        existing.setFname(updated.getFname());
        existing.setLname(updated.getLname());
        existing.setUsername(updated.getUsername());
        existing.setPwd(updated.getPwd());
        existing.setDateNaissance(updated.getDateNaissance());
        if (updated.getRole() != null && !updated.getRole().isBlank()) {
            existing.setRole(updated.getRole());
        }
        return userRepository.save(existing);
    }

    @DeleteMapping("/{cin}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable String cin) {
        if (!userRepository.existsById(cin)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Patient introuvable avec CIN : " + cin);
        }
        userRepository.deleteById(cin);
    }
}
