package com.example.demo.service;

import com.example.demo.entity.Permission;
import com.example.demo.mapper.PermissionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionService {
    @Autowired
    private PermissionMapper permissionMapper;

    public Permission getById(Integer id) {
        return permissionMapper.getById(id);
    }

    public Permission getByCode(String code) {
        return permissionMapper.getByCode(code);
    }

    public void create(Permission permission) {
        permissionMapper.insert(permission);
    }

    public void update(Permission permission) {
        permissionMapper.update(permission);
    }

    public void delete(Integer id) {
        permissionMapper.delete(id);
    }

    public List<Permission> getAll() {
        return permissionMapper.getAll();
    }
}