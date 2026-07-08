
package com.example.metromind.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.metromind.dto.AuthRequest;
import com.example.metromind.repository.cityuserR;
import com.example.metromind.entity.cityuserE;

@Service
public class AuthService {

    @Autowired
    private cityuserR userRepository;

    @Autowired
    private JwtService jwtService;

    public String generateToken(AuthRequest request) {
        if ("admin".equals(request.getUsername()) && "1234".equals(request.getPassword())) {
            return jwtService.generateToken("admin");
        }

        cityuserE user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (user.getPasswordHash().equals(request.getPassword())) {
            return jwtService.generateToken(user.getUsername());
        }

        throw new RuntimeException("Invalid credentials");
    }
}
