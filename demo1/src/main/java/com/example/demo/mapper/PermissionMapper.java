package com.example.demo.mapper;

import com.example.demo.entity.Permission;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PermissionMapper {
    @Select("SELECT * FROM permission WHERE id = #{id}")
    Permission getById(Integer id);

    @Select("SELECT * FROM permission WHERE code = #{code}")
    Permission getByCode(String code);

    @Insert("INSERT INTO permission(name, code, description, type, parent_id, path, icon, order_num) " +
            "VALUES(#{name}, #{code}, #{description}, #{type}, #{parentId}, #{path}, #{icon}, #{orderNum})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Permission permission);

    @Update("UPDATE permission SET name=#{name}, code=#{code}, description=#{description}, " +
            "type=#{type}, parent_id=#{parentId}, path=#{path}, icon=#{icon}, order_num=#{orderNum} WHERE id=#{id}")
    void update(Permission permission);

    @Delete("DELETE FROM permission WHERE id = #{id}")
    void delete(Integer id);

    @Select("SELECT * FROM permission")
    List<Permission> getAll();
}