package com.repairrelay.user.service;

import com.repairrelay.exception.DuplicateEmailException;
import com.repairrelay.user.dto.RegisterRequest;
import com.repairrelay.user.dto.UserResponse;
import com.repairrelay.user.entity.AccountStatus;
import com.repairrelay.user.entity.Role;
import com.repairrelay.user.entity.User;
import com.repairrelay.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse registerCustomer(RegisterRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new DuplicateEmailException("An account with this email already exists");
        }
        String normalizedPhone = null;
        if (request.phone() != null && !request.phone().isBlank()) {
            normalizedPhone = request.phone().trim();
        }
        String passwordHash = passwordEncoder.encode(request.password());
        User newUser = new User(
            request.fullName().trim(),
            normalizedEmail,
            passwordHash,
            normalizedPhone,
            Role.CUSTOMER,
            AccountStatus.ACTIVE
        );
        User savedUser = userRepository.save(newUser);
        return UserResponse.from(savedUser);
    }
}
