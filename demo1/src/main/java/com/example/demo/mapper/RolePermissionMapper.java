package com.example.demo.mapper;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RolePermissionMapper {
    @Insert("INSERT INTO role_permission(role_id, permission_id) VALUES(#{roleId}, #{permissionId})")
    void insert(@Param("roleId") Integer roleId, @Param("permissionId") Integer permissionId);

    @Delete("DELETE FROM role_permission WHERE role_id = #{roleId} AND permission_id = #{permissionId}")
    void delete(@Param("roleId") Integer roleId, @Param("permissionId") Integer permissionId);

    @Delete("DELETE FROM role_permission WHERE role_id = #{roleId}")
    void deleteByRoleId(Integer roleId);

    @Select("SELECT permission_id FROM role_permission WHERE role_id = #{roleId}")
    List<Integer> getPermissionIdsByRoleId(Integer roleId);
}