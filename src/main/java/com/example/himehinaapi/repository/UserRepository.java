package com.example.himehinaapi.repository;

import com.example.himehinaapi.dto.User;
import com.example.himehinaapi.mapper.UserMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    public final UserMapper userMapper;

    public UserRepository(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public User selectUserByUser_name(String user_name) {
        return userMapper.selectUserByUser_name(user_name);
    }
}

