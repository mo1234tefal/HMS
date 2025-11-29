package com.mo.hms.service;

import com.mo.hms.dto.SignUpRequest;
import com.mo.hms.entity.User;
import com.mo.hms.enums.Role;
import com.mo.hms.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public String signUp(SignUpRequest request){
        
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .role(Role.USER)
                .build();
        userRepo.save(user);
        return "signed up successfully";
    }
    public boolean foundByEmail(String email){
        return userRepo.findByEmail(email).isPresent();
    }
}
