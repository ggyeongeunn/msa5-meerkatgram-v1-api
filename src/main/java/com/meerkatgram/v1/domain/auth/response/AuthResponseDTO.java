package com.meerkatgram.v1.domain.auth.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.meerkatgram.v1.domain.user.entity.User;
import com.meerkatgram.v1.domain.user.response.UserResponseDTO;

public record AuthResponseDTO(
    UserResponseDTO user,
    String accessToken,
    @JsonIgnore     // JSON으로 직렬화(Serialization)
    String refreshToken
) {
    // 정적 팩토리 메서드
    public static AuthResponseDTO from(User user, String accessToken, String refreshToken) {
        return new AuthResponseDTO(
            UserResponseDTO.from(user),
            accessToken,
            refreshToken
        );
    }
}
