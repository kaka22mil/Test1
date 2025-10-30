package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.mapper.EmployeeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeMapper employeeMapper;

    public Employee getById(Integer id) {
        return employeeMapper.getById(id);
    }

    public void create(Employee employee) {
        employeeMapper.insert(employee);
    }

    public void update(Employee employee) {
        employeeMapper.update(employee);
    }

    public void delete(Integer id) {
        employeeMapper.delete(id);
    }

    public Map<String, Object> getAll(Integer page, Integer size, String name) {
        Map<String, Object> result = new HashMap<>();
        int offset = (page - 1) * size;

        List<Employee> employees = employeeMapper.getPage(offset, size, name);
        int total = employeeMapper.count(name);

        result.put("data", employees);
        result.put("total", total);
        result.put("page", page);
        result.put("size", size);

        return result;
    }
}