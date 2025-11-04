package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Role;
import com.raj.Ticketing.System.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImplimentation implements UserService{

    private final UserRepository userRepository;

    @Override
    public User CreateUser(User user) {
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }

        User user1= new User();
        user1.setUserName(user.getUserName());
        user1.setEmail(user.getEmail());
        user1.setPassword(user.getPassword());
        user1.setTicketsCreated(user.getTicketsCreated());
        user1.setTicketsAssigned(user.getTicketsAssigned());
        User savedUser= userRepository.save(user1);
        return savedUser;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);

    }

    @Override
    public Optional<User> getUserByEmail( String email) {
        return userRepository.findByEmail(email);
    }
}
