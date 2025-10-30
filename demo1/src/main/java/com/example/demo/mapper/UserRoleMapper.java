package com.example.demo.mapper;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserRoleMapper {
    @Insert("INSERT INTO user_role(user_id, role_id) VALUES(#{userId}, #{roleId})")
    void insert(@Param("userId") Integer userId, @Param("roleId") Integer roleId);

    @Delete("DELETE FROM user_role WHERE user_id = #{userId} AND role_id = #{roleId}")
    void delete(@Param("userId") Integer userId, @Param("roleId") Integer roleId);

    @Delete("DELETE FROM user_role WHERE user_id = #{userId}")
    void deleteByUserId(Integer userId);

    @Select("SELECT role_id FROM user_role WHERE user_id = #{userId}")
    List<Integer> getRoleIdsByUserId(Integer userId);
}