package com.example.crud.mapper;

import com.example.crud.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("SELECT password FROM user WHERE username = #{username}")
    String queryPasswordByUsername(String username);

    @Select("SELECT COUNT(*) FROM user WHERE username = #{username}")
    Integer countByUsername(String username);

    @Insert("INSERT INTO user (username, password) VALUES (#{username}, #{password})")
    Integer insert(User user);
}
