package com.meerkatgram.v1.global.security.jwt.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

// application.yaml의 설정 경로
@ConfigurationProperties(prefix = "jwt")
public record JwtProperties(
    String issuer,
    String type,
    int accessTokenExpiry,
    int refreshTokenExpiry,
    String headerKey,
    String scheme,
    String secret
) {
}
