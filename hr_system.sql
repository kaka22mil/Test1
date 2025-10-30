/*
 Navicat Premium Data Transfer

 Source Server         : mysql
 Source Server Type    : MySQL
 Source Server Version : 50719 (5.7.19)
 Source Host           : localhost:3306
 Source Schema         : hr_system

 Target Server Type    : MySQL
 Target Server Version : 50719 (5.7.19)
 File Encoding         : 65001

 Date: 01/07/2025 15:18:16
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for department
-- ----------------------------
DROP TABLE IF EXISTS `department`;
CREATE TABLE `department`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `parent_id` int(11) NULL DEFAULT 0,
  `manager_id` int(11) NULL DEFAULT NULL,
  `order_num` int(11) NULL DEFAULT 0,
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '1-启用,0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of department
-- ----------------------------
INSERT INTO `department` VALUES (1, '总公司', 0, 1, 1, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `department` VALUES (2, '技术部', 1, 2, 1, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `department` VALUES (3, '市场部', 1, 3, 2, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `department` VALUES (4, '人事部', 1, 4, 3, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `department` VALUES (5, '财务部', 1, 5, 4, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `department` VALUES (6, '研发中心', 2, 6, 1, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `department` VALUES (7, '测试部', 2, 7, 2, 1, '2025-06-28 16:03:07', '2025-06-30 22:53:33');

-- ----------------------------
-- Table structure for employee
-- ----------------------------
DROP TABLE IF EXISTS `employee`;
CREATE TABLE `employee`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `gender` tinyint(1) NULL DEFAULT 1 COMMENT '1-男,2-女',
  `birthday` date NULL DEFAULT NULL,
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `education` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `department_id` int(11) NULL DEFAULT NULL,
  `position` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `hire_date` date NULL DEFAULT NULL,
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '1-在职,0-离职',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of employee
-- ----------------------------
INSERT INTO `employee` VALUES (1, '张三', 1, '1985-05-15', '110105198505150001', '13800000001', 'zhangsan@example.com', '北京市朝阳区', '硕士', 1, 'CEO', '2010-06-01', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (2, '李四', 1, '1988-08-20', '110105198808200002', '13800000002', 'lisi@example.com', '北京市海淀区', '本科', 4, '人事经理', '2012-07-15', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (3, '王五', 1, '1986-11-25', '110105198611250003', '13800000003', 'wangwu@example.com', '北京市西城区', '硕士', 2, '技术总监', '2011-05-10', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (4, '赵六', 2, '1989-03-10', '110105198903100004', '13800000004', 'zhaoliu@example.com', '北京市东城区', '本科', 3, '市场总监', '2013-08-20', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (5, '钱七', 2, '1987-07-18', '110105198707180005', '13800000005', 'qianqi@example.com', '北京市丰台区', '硕士', 5, '财务总监', '2012-03-05', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (6, '孙八', 1, '1990-09-22', '110105199009220006', '13800000006', 'sunba@example.com', '北京市石景山区', '本科', 6, '高级开发工程师', '2015-07-10', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (7, '周九', 2, '1992-04-30', '110105199204300007', '13800000007', 'zhoujiu@example.com', '北京市通州区', '本科', 7, '测试工程师', '2016-09-15', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (8, '吴十', 1, '1993-12-05', '110105199312050008', '13800000008', 'wushi@example.com', '北京市昌平区', '大专', 6, '开发工程师', '2017-11-20', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (9, '郑十一', 2, '1991-02-14', '110105199102140009', '13800000009', 'zhengshiyi@example.com', '北京市大兴区', '本科', 3, '市场专员', '2014-10-08', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `employee` VALUES (10, '王十二', 0, '1994-06-27', '110105199406280010', '13800000010', 'wangshier@example.com', '北京市房山区', '硕士', 6, '开发工程师', '2018-04-11', 1, '2025-06-28 16:03:07', '2025-07-01 07:20:50');

-- ----------------------------
-- Table structure for permission
-- ----------------------------
DROP TABLE IF EXISTS `permission`;
CREATE TABLE `permission`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `description` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `type` tinyint(1) NULL DEFAULT 1 COMMENT '1-菜单,2-按钮',
  `parent_id` int(11) NULL DEFAULT 0,
  `path` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `order_num` int(11) NULL DEFAULT 0,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code`(`code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of permission
-- ----------------------------
INSERT INTO `permission` VALUES (1, '系统管理', 'system', '系统管理', 1, 0, '/system', 'el-icon-setting', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (2, '用户管理', 'user', '用户管理', 1, 1, '/system/user', 'el-icon-user', 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (3, '角色管理', 'role', '角色管理', 1, 1, '/system/role', 'el-icon-s-custom', 2, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (4, '权限管理', 'permission', '权限管理', 1, 1, '/system/permission', 'el-icon-lock', 3, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (5, '部门管理', 'department', '部门管理', 1, 0, '/department', 'el-icon-office-building', 2, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (6, '员工管理', 'employee', '员工管理', 1, 0, '/employee', 'el-icon-user-solid', 3, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (7, '添加用户', 'user:add', '添加用户', 2, 2, NULL, NULL, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (8, '编辑用户', 'user:edit', '编辑用户', 2, 2, NULL, NULL, 2, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (9, '删除用户', 'user:delete', '删除用户', 2, 2, NULL, NULL, 3, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (10, '添加角色', 'role:add', '添加角色', 2, 3, NULL, NULL, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (11, '编辑角色', 'role:edit', '编辑角色', 2, 3, NULL, NULL, 2, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (12, '删除角色', 'role:delete', '删除角色', 2, 3, NULL, NULL, 3, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (13, '分配权限', 'role:assign', '分配权限', 2, 3, NULL, NULL, 4, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (14, '添加部门', 'department:add', '添加部门', 2, 5, NULL, NULL, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (15, '编辑部门', 'department:edit', '编辑部门', 2, 5, NULL, NULL, 2, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (16, '删除部门', 'department:delete', '删除部门', 2, 5, NULL, NULL, 3, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (17, '添加员工', 'employee:add', '添加员工', 2, 6, NULL, NULL, 1, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (18, '编辑员工', 'employee:edit', '编辑员工', 2, 6, NULL, NULL, 2, '2025-06-28 16:03:07', '2025-06-28 16:03:07');
INSERT INTO `permission` VALUES (19, '删除员工', 'employee:delete', '删除员工', 2, 6, NULL, NULL, 3, '2025-06-28 16:03:07', '2025-06-28 16:03:07');

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `description` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `name`(`name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of role
-- ----------------------------
INSERT INTO `role` VALUES (1, 'ADMIN', '系统管理员，拥有所有权限', '2025-06-28 16:03:07', '2025-07-01 13:55:41');
INSERT INTO `role` VALUES (2, 'HR', '负责人事管理', '2025-07-01 00:03:24', '2025-07-01 13:55:41');
INSERT INTO `role` VALUES (3, 'MANAGER', '部门经理，管理本部门员工', '2025-06-28 16:03:07', '2025-07-01 13:55:41');
INSERT INTO `role` VALUES (4, 'EMPLOYEE', '普通员工，查看个人信息', '2025-06-28 16:03:07', '2025-07-01 13:55:41');

-- ----------------------------
-- Table structure for role_permission
-- ----------------------------
DROP TABLE IF EXISTS `role_permission`;
CREATE TABLE `role_permission`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `role_id` int(11) NOT NULL,
  `permission_id` int(11) NOT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `role_permission`(`role_id`, `permission_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 61 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of role_permission
-- ----------------------------
INSERT INTO `role_permission` VALUES (1, 1, 5, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (2, 1, 14, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (3, 1, 16, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (4, 1, 15, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (5, 1, 6, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (6, 1, 17, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (7, 1, 19, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (8, 1, 18, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (9, 1, 4, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (10, 1, 3, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (11, 1, 10, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (12, 1, 13, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (13, 1, 12, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (14, 1, 11, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (15, 1, 1, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (16, 1, 2, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (17, 1, 7, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (18, 1, 9, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (19, 1, 8, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (32, 2, 1, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (33, 2, 2, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (34, 2, 3, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (35, 2, 4, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (36, 2, 5, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (37, 2, 6, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (38, 2, 7, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (39, 2, 8, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (40, 2, 9, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (41, 2, 10, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (42, 2, 11, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (43, 2, 12, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (44, 2, 13, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (45, 2, 14, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (46, 2, 15, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (47, 2, 16, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (48, 2, 17, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (49, 2, 18, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (50, 2, 19, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (51, 3, 5, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (52, 3, 6, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (53, 3, 14, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (54, 3, 15, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (55, 3, 16, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (56, 3, 17, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (57, 3, 18, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (58, 3, 19, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (59, 4, 5, '2025-06-28 16:03:07');
INSERT INTO `role_permission` VALUES (60, 4, 6, '2025-06-28 16:03:07');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `status` tinyint(1) NULL DEFAULT 1 COMMENT '1-启用,0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'admin', '123456', '系统管理员', '13800000001', 'admin@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:27:47');
INSERT INTO `user` VALUES (2, 'hr1', '123456', '人事专员', '13800000002', 'hr1@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:27:49');
INSERT INTO `user` VALUES (3, 'tech1', '123456', '技术经理', '13800000003', 'tech1@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:27:51');
INSERT INTO `user` VALUES (4, 'market1', '123456', '市场经理', '13800000004', 'market1@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:27:53');
INSERT INTO `user` VALUES (5, 'finance1', '123456', '财务经理', '13800000005', 'finance1@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:27:55');
INSERT INTO `user` VALUES (6, 'dev1', '123456', '开发工程师', '13800000006', 'dev1@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:27:58');
INSERT INTO `user` VALUES (7, 'test1', '123456', '测试工程师', '13800000007', 'test1@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:28:00');
INSERT INTO `user` VALUES (8, 'emp1', '$2a$10$Egp1/gvFlt7zhlXVfEFl4Ou3oZ6/5R1cBqkFHh6K5TjL1pQ6YQ3mK', '普通员工', '13800000008', 'emp1@example.com', 1, '2025-06-28 16:03:07', '2025-07-01 14:07:32');

-- ----------------------------
-- Table structure for user_role
-- ----------------------------
DROP TABLE IF EXISTS `user_role`;
CREATE TABLE `user_role`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `role_id` int(11) NOT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `user_role`(`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_role
-- ----------------------------
INSERT INTO `user_role` VALUES (1, 1, 1, '2025-06-28 16:03:07');
INSERT INTO `user_role` VALUES (2, 2, 2, '2025-06-28 16:03:07');
INSERT INTO `user_role` VALUES (3, 3, 3, '2025-06-28 16:03:07');
INSERT INTO `user_role` VALUES (4, 4, 3, '2025-06-28 16:03:07');
INSERT INTO `user_role` VALUES (5, 5, 3, '2025-06-28 16:03:07');
INSERT INTO `user_role` VALUES (6, 6, 4, '2025-06-28 16:03:07');
INSERT INTO `user_role` VALUES (7, 7, 4, '2025-06-28 16:03:07');
INSERT INTO `user_role` VALUES (8, 8, 4, '2025-06-28 16:03:07');

SET FOREIGN_KEY_CHECKS = 1;
