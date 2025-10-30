package com.example.demo.controller;

import com.example.demo.entity.Role;
import com.example.demo.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @GetMapping("/{id}")
    public Role getById(@PathVariable Integer id) {
        return roleService.getById(id);
    }

    @GetMapping("/name/{name}")
    public Role getByName(@PathVariable String name) {
        return roleService.getByName(name);
    }

    @PostMapping
    public void create(@RequestBody Role role) {
        roleService.create(role);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody Role role) {
        role.setId(id);
        roleService.update(role);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        roleService.delete(id);
    }

    @GetMapping
    public List<Role> getAll() {
        return roleService.getAll();
    }

    @PutMapping("/{id}/permissions")
    public void updateRolePermissions(@PathVariable Integer id, @RequestBody List<Integer> permissionIds) {
        roleService.updateRolePermissions(id, permissionIds);
    }
}