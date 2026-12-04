package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;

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
}
