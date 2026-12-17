package com.meerkatgram.v1.global.cookie.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 'application.yaml'의 cookie 설정 값
 * @param secure HTTPS 에서만 쿠키를 전송할 지 여부(localhost는 https만 존재)
 * @param refreshTokenName 리프레시 토큰 쿠키의 이름(key 값)
 */
@ConfigurationProperties(prefix = "cookie")
// Properties -> application.yaml에서 바인딩
public record CookieProperties(
    // 운영환경에서는 true로 설정 -> http냐 https냐
    boolean secure,
    // key값을 관리하기 쉽게 환경변수로 사용 -> 유지보수성 높임
    String refreshTokenName
) {}
