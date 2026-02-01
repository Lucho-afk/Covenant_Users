package com.example.demo.services;

import java.util.List;
import java.util.UUID;

import com.example.demo.percistence.models.User;

public interface UserService {
    User create(String username, String email, String password, String firstName, String lastName);
    User update(User user);
    void delete(UUID id);
    List<User> getAll();
    User getByUsername(String username);
    User getByEmail(String email);
}
