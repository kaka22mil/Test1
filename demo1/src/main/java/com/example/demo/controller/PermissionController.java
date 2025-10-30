package com.example.demo.controller;

import com.example.demo.entity.Permission;
import com.example.demo.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
public class PermissionController {
    @Autowired
    private PermissionService permissionService;

    @GetMapping("/{id}")
    public Permission getById(@PathVariable Integer id) {
        return permissionService.getById(id);
    }

    @GetMapping("/code/{code}")
    public Permission getByCode(@PathVariable String code) {
        return permissionService.getByCode(code);
    }

    @PostMapping
    public void create(@RequestBody Permission permission) {
        permissionService.create(permission);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody Permission permission) {
        permission.setId(id);
        permissionService.update(permission);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        permissionService.delete(id);
    }

    @GetMapping
    public List<Permission> getAll() {
        return permissionService.getAll();
    }
}