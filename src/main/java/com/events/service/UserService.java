package com.events.service;

import com.events.entity.User;
import com.events.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // Correction : Retrait du "static" et implémentation de la recherche
    public User findByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }

    public User login(String email, String password) {
        // On normalise l'email (minuscules) pour éviter les erreurs de saisie
        String cleanEmail = email.trim().toLowerCase();
        Optional<User> user = repo.findByEmail(cleanEmail);

        // Logique de vérification
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return user.get();
        }
        return null; // Retourne null si les identifiants sont faux
    }

    public String register(User user) {
        // 1. Nettoyage de l'email
        user.setEmail(user.getEmail().trim().toLowerCase());

        // 2. Vérification d'unicité
        Optional<User> existing = repo.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            return "exists";
        }

        // 3. Sauvegarde en base
        repo.save(user);
        return "success";
    }
}