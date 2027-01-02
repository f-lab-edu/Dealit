package flab.dealit.domain.user.dto.data;

import flab.dealit.domain.user.entity.Role;

import java.time.Instant;
import java.util.UUID;

public record UserDto(
        UUID id,
        Instant createdAt,
        String email,
        String name,
        String nickname,
        Role role,
        boolean locked
) {
}
