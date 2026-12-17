package com.meerkatgram.v1.domain.user.response;

import com.meerkatgram.v1.domain.user.entity.User;
import com.meerkatgram.v1.global.security.constant.RolePolicy;

import java.time.LocalDateTime;

public record UserResponseDTO(
    Long id,
    String email,
    String nickname,
    RolePolicy role,
    String profile,
    LocalDateTime createdAt
) {
    // static으로 하나 만들어서 인스턴스를 여러개 만들지 않고 사용
    // 아니면 사용할 때 마다 new 키워드 써야됨
    public static UserResponseDTO from(User user) {
        return new UserResponseDTO(
            user.getId(),
            user.getEmail(),
            user.getNickname(),
            user.getRole(),
            user.getProfile(),
            user.getCreatedAt()
        );
    }
}
