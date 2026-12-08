package com.example.himehinaapi.mapper;

import com.example.himehinaapi.dto.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("SELECT user_id, user_name, password, created_at FROM users WHERE user_name = #{username}")
    User selectUserByUser_name(String user_name);
}
