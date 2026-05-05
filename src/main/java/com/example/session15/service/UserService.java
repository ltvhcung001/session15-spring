package com.example.session15.service;

import com.example.session15.dto.UserResponse;
import com.example.session15.entity.User;
import com.example.session15.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserResponse getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return convertToResponse(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public UserResponse updateUserRole(Long id, String newRole) {
        User user = getUserById(id);

        if (!isValidRole(newRole)) {
            throw new RuntimeException("Invalid role: " + newRole);
        }

        user.setRole(newRole);
        User updatedUser = userRepository.save(user);

        return convertToResponse(updatedUser);
    }

    private boolean isValidRole(String role) {
        return role.equals("ROLE_USER") || role.equals("ROLE_STAFF") || role.equals("ROLE_ADMIN");
    }

    private UserResponse convertToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .phone(user.getPhone())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
