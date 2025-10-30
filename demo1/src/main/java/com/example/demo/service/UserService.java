package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.mapper.UserRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService implements UserDetailsService {  // 实现UserDetailsService接口
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 实现UserDetailsService接口的方法
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("[DEBUG] 查询用户: " + username);
        User user = userMapper.getByUsername(username);
        if (user == null) {
            System.out.println("[ERROR] 用户不存在: " + username);
            throw new UsernameNotFoundException("用户不存在");
        }
        System.out.println("[DEBUG] 用户密码: " + user.getPassword());
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword()) // 确保这里返回的是数据库中的明文密码
                .authorities(getAuthorities(user.getId()))
                .build();
    }

    // 获取用户权限的方法
    private String[] getAuthorities(Integer userId) {
        // 这里应该查询用户的权限，返回权限字符串数组
        // 例如: return new String[]{"ROLE_ADMIN", "user:add"};
        // 简单示例:
        return new String[]{"ROLE_USER"};
    }

    // 其他原有方法保持不变...
    public User getById(Integer id) {
        return userMapper.getById(id);
    }

    public User getByUsername(String username) {
        return userMapper.getByUsername(username);
    }

    @Transactional
    public void create(User user) {
        User existingUser = userMapper.getByUsername(user.getUsername());
        if (existingUser != null) {
            throw new RuntimeException("用户名已存在");
        }

        // 设置默认状态和创建时间
        if (user.getStatus() == null) {
            user.setStatus(true);
        }
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
        userRoleMapper.insert(user.getId(), 4);
    }

    @Transactional
    public void update(User user) {
//        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
//            user.setPassword(passwordEncoder.encode(user.getPassword()));
//        }
        userMapper.update(user);
    }

    @Transactional
    public void delete(Integer id) {
        userRoleMapper.deleteByUserId(id);
        userMapper.delete(id);
    }

    public List<User> getAll() {
        return userMapper.getAll();
    }

    @Transactional
    public void updateUserRoles(Integer userId, List<Integer> roleIds) {
        userRoleMapper.deleteByUserId(userId);
        if (roleIds != null && !roleIds.isEmpty()) {
            roleIds.forEach(roleId -> userRoleMapper.insert(userId, roleId));
        }
    }
}