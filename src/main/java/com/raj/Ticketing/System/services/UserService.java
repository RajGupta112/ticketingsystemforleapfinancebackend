package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {


   User CreateUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    void deleteUser(Long id);
    Optional<User> getUserByEmail( String email);




}
