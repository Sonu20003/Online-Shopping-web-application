package com.coforge.training.project.onlineshopping.Service;

import com.coforge.training.project.onlineshopping.Repository.UserRepository;
import com.coforge.training.project.onlineshopping.dto.LoginRequest;
import com.coforge.training.project.onlineshopping.dto.SignupRequest;
import com.coforge.training.project.onlineshopping.model.Role;
import com.coforge.training.project.onlineshopping.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public String signup(SignupRequest request) {
        if (userRepository.findByEmailId(request.getEmailId()).isPresent()) {
            return "Email already registered!";
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmailId(request.getEmailId());
        user.setAddress(request.getAddress());
        user.setMobileNumber(request.getMobileNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);
        return "User registered successfully!";
    }

    public String login(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmailId(request.getEmailId());

        if (userOpt.isEmpty()) {
            return "Invalid email!";
        }

        User user = userOpt.get();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return "Invalid password!";
        }

        return "Login successful as " + user.getRole();
    }

    public Optional<User> getProfile(Long userId) {
        return userRepository.findById(userId);
    }
}
