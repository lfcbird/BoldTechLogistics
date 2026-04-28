package com.boldtech.logistics.service;

import com.boldtech.logistics.dto.AuthRequest;
import com.boldtech.logistics.dto.AuthResponse;
import com.boldtech.logistics.entity.AppUser;
import com.boldtech.logistics.repository.AppUserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AppUserRepository users;

    public AuthService(AppUserRepository users) {
        this.users = users;
    }

    public AuthResponse login(AuthRequest request) {
        AppUser user = users.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!user.getPassword().equals(request.password())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        String demoToken = "demo-token-" + user.getEmail();
        return new AuthResponse(demoToken, user.getEmail(), user.getRole().name());
    }
}
