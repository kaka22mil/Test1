package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.mapper.DepartmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentMapper departmentMapper;

    public Department getById(Integer id) {
        return departmentMapper.getById(id);
    }

    public void create(Department department) {
        departmentMapper.insert(department);
    }

    public void update(Department department) {
        departmentMapper.update(department);
    }

    public void delete(Integer id) {
        departmentMapper.delete(id);
    }

    public Map<String, Object> getAll(Integer page, Integer size, String name) {
        Map<String, Object> result = new HashMap<>();
        int offset = (page - 1) * size;

        List<Department> departments = departmentMapper.getPage(offset, size, name);
        int total = departmentMapper.count(name);

        result.put("data", departments);
        result.put("total", total);
        result.put("page", page);
        result.put("size", size);

        return result;
    }
}