package com.meerkatgram.v1.domain.post.response;

import com.meerkatgram.v1.domain.post.entity.Author;

public record AuthorResponseDTO (
    Long id,
    String nickname,
    String profile
) {
    // 팩토리 메서드
    public static AuthorResponseDTO from(Author author) {
        // 'author' 가 Null일 경우, 참조에러가 발생할 수 있으므로, 사전에 Null 체크를 함
        if(author == null) {
            return null;
        }
        return new AuthorResponseDTO(author.getId(), author.getNickname(), author.getProfile());
    }
}
