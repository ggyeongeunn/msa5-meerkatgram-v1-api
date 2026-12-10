package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.entity.PostWithAuthor;
import com.meerkatgram.v1.domain.post.mapper.LikeMapper;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostDetailResponseDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import com.meerkatgram.v1.global.error.constant.CustomErrorCode;
import com.meerkatgram.v1.global.error.custom.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;
    private final LikeMapper likeMapper;

    // public PostService(PostMapper postMapper) {
    //     this.postMapper = postMapper;
    // }

    public PostPaginationResponseDTO getPagination(PostIndexRequestDTO postIndexRequestDTO) {
        int page = postIndexRequestDTO.page();
        int limit = postIndexRequestDTO.limit();

        // page가 '0'일 경우
        // int offset = postIndexRequestDTO.page() * postIndexRequestDTO.limit();

        int offset = page * limit;

        List<Post> pagination = postMapper.pagination(offset, limit + 1);

        // int nextOffset = (page + 1) * limit;

        // 다음페이지 여부 확인을 위해 `limit + 1`해서 조회
        // 조회 결과의 개수가 limit보다 클 경우, 다음 페이지 정보가 있다.
        // List<Post> nextPagination = postMapper.pagination(nextOffset, limit + 1);
        boolean hasNext = pagination.size() > limit;

        // PostPaginationResponseDTO postPaginationResponseDTO = new PostPaginationResponseDTO(pagination, page, hasNext);
        // -> PostListImteResponseDTO 생성 후 삭제

        // return postPaginationResponseDTO;
        // pagination.subList(0, pagination.size() < limit ? pagination.size() : limit);
        // 다음 페이지가 있다면 잘라서 페이지네이션을 가져오고 페이지가 없다면 그냥 페이지네이션만 반환

        // List.subList(fromIdx, toIndex) : 해당 리스트의 fromIdx부터 toIndex 앞까지 잘라서 반환하는 메서드
        // -> 만약 없는 인덱스를 전달해주면, 예외가 발생한다.
        // -> 그래서 마지막 페이지일 경우에는 subList()를 하지 않고, DB 조회 결과를 그대로 사용
        return PostPaginationResponseDTO.from(
            hasNext ? pagination.subList(0, limit) : pagination,
            page,
            hasNext
        );
    }

    public PostDetailResponseDTO getDetail(Long id) {
        // Optional<T> : 값이 있을 수도 있고 없을 수도 있는 상태를 명시적으로 표현하기 위한 클래스
        //      > Optional<T>.orElseThrow()
        //          결과가 Null일 경우 실행할 처리를 작성하는 메서드
        //          결과가 Null이 아닐 경우는 Optional을 벗기고 <T>의 결과를 반환
        // 게시글 조회
        PostWithAuthor post = postMapper.findWithAuthorById(id)
            .orElseThrow(() -> new BusinessException(CustomErrorCode.NOT_FOUND_RESOURCE_ERROR, "이미 삭제된 게시글"));

        // 게시글 좋아요 수 조회
        long likeCount = likeMapper.countByPostId(id);

        // TODO : 로그인 한 유저가 해당 게시글의 좋아요 여부 획득 처리 구현 필요
        boolean liked = false;

        // TODO : 코멘트 기능 추후에 시간 여유 있으면 추가할 것
        return PostDetailResponseDTO.from(post, likeCount, liked);
    }
}
