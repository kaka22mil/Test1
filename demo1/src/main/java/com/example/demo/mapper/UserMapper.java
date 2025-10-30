package com.example.demo.mapper;

import com.example.demo.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM user WHERE id = #{id}")
    User getById(Integer id);

    @Select("SELECT * FROM user WHERE username = #{username}")
    User getByUsername(String username);

//    @Insert("INSERT INTO user(username, password, real_name, phone, email, status) " +
//            "VALUES(#{username}, #{password}, #{realName}, #{phone}, #{email}, #{status})")
//    @Options(useGeneratedKeys = true, keyProperty = "id")
//    void insert(User user);
@Insert("INSERT INTO user(username, password, real_name, phone, email, status, create_time, update_time) " +
        "VALUES(#{username}, #{password}, #{realName}, #{phone}, #{email}, #{status}, NOW(), NOW())")
@Options(useGeneratedKeys = true, keyProperty = "id")
void insert(User user);

    @Update("UPDATE user SET password=#{password}, real_name=#{realName}, phone=#{phone}, " +
            "email=#{email}, status=#{status} WHERE id=#{id}")
    void update(User user);

    @Delete("DELETE FROM user WHERE id = #{id}")
    void delete(Integer id);

    @Select("SELECT * FROM user")
    List<User> getAll();
}