package com.example.demo.mapper;

import com.example.demo.entity.Employee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    @Select("SELECT * FROM employee WHERE id = #{id}")
    Employee getById(Integer id);

    @Insert("INSERT INTO employee(name, gender, birthday, id_card, phone, email, address, " +
            "education, department_id, position, hire_date, status) " +
            "VALUES(#{name}, #{gender}, #{birthday}, #{idCard}, #{phone}, #{email}, #{address}, " +
            "#{education}, #{departmentId}, #{position}, #{hireDate}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Employee employee);

    @Update("UPDATE employee SET name=#{name}, gender=#{gender}, birthday=#{birthday}, " +
            "id_card=#{idCard}, phone=#{phone}, email=#{email}, address=#{address}, " +
            "education=#{education}, department_id=#{departmentId}, position=#{position}, " +
            "hire_date=#{hireDate}, status=#{status} WHERE id=#{id}")
    void update(Employee employee);

    @Delete("DELETE FROM employee WHERE id = #{id}")
    void delete(Integer id);

    @Select("<script>" +
            "SELECT * FROM employee " +
            "<where>" +
            "   <if test='name != null'>" +
            "       AND name LIKE CONCAT('%', #{name}, '%')" +
            "   </if>" +
            "</where>" +
            "LIMIT #{offset}, #{size}" +
            "</script>")
    List<Employee> getPage(@Param("offset") int offset, @Param("size") int size, @Param("name") String name);

    @Select("<script>" +
            "SELECT COUNT(*) FROM employee " +
            "<where>" +
            "   <if test='name != null'>" +
            "       AND name LIKE CONCAT('%', #{name}, '%')" +
            "   </if>" +
            "</where>" +
            "</script>")
    int count(@Param("name") String name);
}