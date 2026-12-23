package com.meerkatgram.v1.domain.post.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record PostIndexRequestDTO(
    // Immutable 값이 바뀌면 안됨
    @Min(value = 0, message = "0이상 숫자만 허용합니다.")
    @Max(value = 200000000, message = "허용범위를 초과했습니다.")
    Integer page,
    Integer limit
) {
    public PostIndexRequestDTO {
        page = (page != null) ? page : 0;
        limit = 6;
    }
}
