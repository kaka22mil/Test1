package com.example.demo.service;

import com.example.demo.entity.Role;
import com.example.demo.mapper.RoleMapper;
import com.example.demo.mapper.RolePermissionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoleService {
    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private RolePermissionMapper rolePermissionMapper;

    public Role getById(Integer id) {
        return roleMapper.getById(id);
    }

    public Role getByName(String name) {
        return roleMapper.getByName(name);
    }

    @Transactional
    public void create(Role role) {
        roleMapper.insert(role);
    }

    @Transactional
    public void update(Role role) {
        roleMapper.update(role);
    }

    @Transactional
    public void delete(Integer id) {
        rolePermissionMapper.deleteByRoleId(id);
        roleMapper.delete(id);
    }

    public List<Role> getAll() {
        return roleMapper.getAll();
    }

    @Transactional
    public void updateRolePermissions(Integer roleId, List<Integer> permissionIds) {
        rolePermissionMapper.deleteByRoleId(roleId);
        if (permissionIds != null && !permissionIds.isEmpty()) {
            permissionIds.forEach(permissionId -> rolePermissionMapper.insert(roleId, permissionId));
        }
    }
}