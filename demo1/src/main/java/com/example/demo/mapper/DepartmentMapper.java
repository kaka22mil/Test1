package com.example.demo.mapper;

import com.example.demo.entity.Department;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DepartmentMapper {
    @Select("SELECT * FROM department WHERE id = #{id}")
    Department getById(Integer id);

    @Insert("INSERT INTO department(name, parent_id, manager_id, order_num, status) " +
            "VALUES(#{name}, #{parentId}, #{managerId}, #{orderNum}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Department department);

    @Update("UPDATE department SET name=#{name}, parent_id=#{parentId}, manager_id=#{managerId}, " +
            "order_num=#{orderNum}, status=#{status} WHERE id=#{id}")
    void update(Department department);

    @Delete("DELETE FROM department WHERE id = #{id}")
    void delete(Integer id);

    @Select("<script>" +
            "SELECT * FROM department " +
            "<where>" +
            "   <if test='name != null'>" +
            "       AND name LIKE CONCAT('%', #{name}, '%')" +
            "   </if>" +
            "</where>" +
            "LIMIT #{offset}, #{size}" +
            "</script>")
    List<Department> getPage(@Param("offset") int offset, @Param("size") int size, @Param("name") String name);

    @Select("<script>" +
            "SELECT COUNT(*) FROM department " +
            "<where>" +
            "   <if test='name != null'>" +
            "       AND name LIKE CONCAT('%', #{name}, '%')" +
            "   </if>" +
            "</where>" +
            "</script>")
    int count(@Param("name") String name);
}