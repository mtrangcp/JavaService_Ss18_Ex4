package com.btvn.ss18ex4.service;

import com.btvn.ss18ex4.model.dto.response.UserResponse;
import com.btvn.ss18ex4.model.entity.User;
import com.btvn.ss18ex4.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse getCurrentUserProfile() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (principal instanceof UserDetails) {
            String email = ((UserDetails) principal).getUsername();
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng hiện tại"));

            return UserResponse.builder()
                    .id(user.getId())
                    .email(user.getEmail())
                    .phone(user.getPhone())
                    .role(user.getRole())
                    .build();
        }

        throw new RuntimeException("Chưa xác thực người dùng");
    }

    public UserResponse updateUserRole(Long userId, String newRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + userId));

        String formattedRole = newRole.toUpperCase();
        if (!formattedRole.startsWith("ROLE_")) {
            formattedRole = "ROLE_" + formattedRole;
        }

        if (!formattedRole.equals("ROLE_USER") && !formattedRole.equals("ROLE_STAFF") && !formattedRole.equals("ROLE_ADMIN")) {
            throw new IllegalArgumentException("Vai trò (Role) không hợp lệ!");
        }

        user.setRole(formattedRole);
        User updatedUser = userRepository.save(user);

        return UserResponse.builder()
                .id(updatedUser.getId())
                .email(updatedUser.getEmail())
                .phone(updatedUser.getPhone())
                .role(updatedUser.getRole())
                .build();
    }
}
