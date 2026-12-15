package com.example.himehinaapi.mapper;

import com.example.himehinaapi.dto.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    // ユーザー名からユーザー情報を取得
    @Select("SELECT user_id, user_name, password, created_at FROM users WHERE user_name = #{username}")
    User selectUserByUsername(@Param("username") String username);

    // ユーザーを新規登録
    @Insert("INSERT INTO users (user_name, password) VALUES (#{username}, #{password})")
    void insertUser(
            @Param("username") String username,
            @Param("password") String password
    );
}
