package com.woovalley.learn_spring_boot_with_mysql.service;

import com.woovalley.learn_spring_boot_with_mysql.entity.User;

import java.util.List;

public interface UserService {
    User createUser(User user);

    User getUserById(Long id);

    List<User> getAllUsers();

    User updateUser(User user);

    void deleteUser(Long id);
}
