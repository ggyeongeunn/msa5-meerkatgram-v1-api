package com.meerkatgram.v1.domain.post.response;

import com.meerkatgram.v1.domain.post.entity.Post;

public record PostListItemResponseDTO(
    Long id,
    String image
) {
    public static PostListItemResponseDTO from(Post post) {
        // from : 메서드 명 -> Post entity를 기반으로 내보내겠다~ 해서 from으로 해주는 경향
        // postListItemResponseDTO 를 안쓰는 이유 일반 메서드 생성시 -> 생성자 메서드가 파일명이랑 동일하게 쓰기때문에 헷갈릴까봐

        // 정적 팩토리 메서드
        return new PostListItemResponseDTO(post.getId(), post.getImage());
    }
}
// 위의 레코드로 작성된 코드는 아래와 같은 Class 입니다.
// public class PostListItemResponseDTO {
//     private Long id;
//     private String image;
//
//     public PostListItemResponseDTO(Long id, String image) {
//         this.id = id;
//         this.image = image;
//     }
//
//     public Long id() {
//         return id;
//     }
//
//     public String image() {
//         return image;
//     }
// }