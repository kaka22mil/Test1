package com.example.demo.mapper;

import com.example.demo.entity.Role;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoleMapper {
    @Select("SELECT * FROM role WHERE id = #{id}")
    Role getById(Integer id);

    @Select("SELECT * FROM role WHERE name = #{name}")
    Role getByName(String name);

    @Insert("INSERT INTO role(name, description) VALUES(#{name}, #{description})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Role role);

    @Update("UPDATE role SET name=#{name}, description=#{description} WHERE id=#{id}")
    void update(Role role);

    @Delete("DELETE FROM role WHERE id = #{id}")
    void delete(Integer id);

    @Select("SELECT * FROM role")
    List<Role> getAll();
}