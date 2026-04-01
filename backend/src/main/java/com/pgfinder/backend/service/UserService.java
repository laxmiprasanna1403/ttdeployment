package com.pgfinder.backend.service;

import com.pgfinder.backend.entity.User;
import java.util.List;

public interface UserService {
    User createUser(User user);
    User loginUser(String email, String password);
    User getUserById(Long userId);
    List<User> getAllUsers();
    User updateUser(Long userId, User userDetails);
    void deleteUser(Long userId);
}
