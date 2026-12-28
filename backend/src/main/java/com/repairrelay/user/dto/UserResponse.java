package com.repairrelay.user.dto;

import com.repairrelay.user.entity.AccountStatus;
import com.repairrelay.user.entity.Role;
import com.repairrelay.user.entity.User;
import java.time.Instant;

public record UserResponse(
    Long id,
    String fullName,
    String email,
    String phone,
    Role role,
    AccountStatus status,
    Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getPhone(),
            user.getRole(),
            user.getStatus(),
            user.getCreatedAt()
        );
    }
}
