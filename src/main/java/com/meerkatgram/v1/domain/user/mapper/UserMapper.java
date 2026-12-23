package com.meerkatgram.v1.domain.user.mapper;

import com.meerkatgram.v1.domain.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

@Mapper
public interface UserMapper {
    Optional<User> findByEmail(@Param("email") String email);

    Optional<User> findByEmailWithDeleted(@Param("email") String email);

    Optional<User> findByNicknameWithDeleted(@Param("nickname") String nickname);

    Optional<User> findById(@Param("id") long id);

    int insert(User user);

    // update, insert, delete -> 실행 후 영향받은 행의 개수를 반환 -> 데이터 타입 int
    // id가 null이 오면 안돼서 원시타입의 long을 받음
    int updateRefreshToken(@Param("id") long id, @Param("refreshToken") String refreshToken);

    int rotateRefreshToken(
        @Param("id") long id,
        @Param("oldRefreshToken") String oldRefreshToken,
        @Param("newRefreshToken") String newRefreshToken
    );
}
