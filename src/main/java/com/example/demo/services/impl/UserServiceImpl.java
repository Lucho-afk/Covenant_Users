package com.example.demo.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.percistence.models.User;
import com.example.demo.percistence.repositories.UserRepo;
import com.example.demo.services.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    @Autowired
    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User create(String username, String email, String password, String firstName, String lastName) {
        // Validar que el username y email no existan
        if (userRepo.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists: " + username);
        }
        if (userRepo.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists: " + email);
        }

        User user = new User(username, email, password, firstName, lastName);
        return userRepo.save(user);
    }

    @Override
    public User update(User user) {
        if (user.getId() == null || !userRepo.existsById(user.getId())) {
            throw new IllegalArgumentException("User not found with id: " + user.getId());
        }
        return userRepo.save(user);
    }

    @Override
    public void delete(UUID id) {
        if (!userRepo.existsById(id)) {
            throw new IllegalArgumentException("User not found with id: " + id);
        }
        userRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAll() {
        return userRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public User getByUsername(String username) {
        Optional<User> user = userRepo.findByUsername(username);
        return user.orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));
    }

    @Override
    @Transactional(readOnly = true)
    public User getByEmail(String email) {
        Optional<User> user = userRepo.findByEmail(email);
        return user.orElseThrow(() -> new IllegalArgumentException("User not found with email: " + email));
    }
}
