package com.raj.Ticketing.System.controllers;

import com.raj.Ticketing.System.dto.JwtResponse;
import com.raj.Ticketing.System.dto.LoginRequest;
import com.raj.Ticketing.System.dto.SignupRequest;
import com.raj.Ticketing.System.dto.UserResponse;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Role;
import com.raj.Ticketing.System.repository.UserRepository;
import com.raj.Ticketing.System.utils.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtUtil;

    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody SignupRequest signupRequest) {
        Optional<User> existingUser = userRepository.findByEmail(signupRequest.getEmail());
        if (existingUser.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists with this email");
        }

        User user = new User();
        user.setUserName(signupRequest.getName());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setRole(signupRequest.getRole() != null ? signupRequest.getRole() : Role.USER);

        User savedUser = userRepository.save(user);

        UserResponse userResponse = new UserResponse(
                savedUser.getId(),
                savedUser.getUserName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );

        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        Optional<User> checkUser = userRepository.findByEmail(loginRequest.getEmail());
        if (checkUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not registered with this email");
        }

        User user = checkUser.get();

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.getRole().name());

        String token = jwtUtil.generateToken(claims, user.getEmail());

        UserResponse userResponse = new UserResponse(
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.getRole()
        );

        return ResponseEntity.ok(new JwtResponse(token, userResponse));
    }
}
