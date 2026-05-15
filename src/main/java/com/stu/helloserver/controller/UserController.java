package com.stu.helloserver.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.stu.helloserver.model.vo.UserDetailVO;
import com.stu.helloserver.common.Result;
import com.stu.helloserver.dto.UserDTO;
import com.stu.helloserver.entity.User;   // 确保导入 User 实体
import com.stu.helloserver.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.stu.helloserver.entity.UserInfo;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // 注册接口：POST /api/users
    @PostMapping
    public Result<String> register(@RequestBody UserDTO userDTO) {
        return userService.register(userDTO);
    }

    // 登录接口：POST /api/users/login
    @PostMapping("/login")
    public Result<String> login(@RequestBody UserDTO userDTO) {
        return userService.login(userDTO);
    }

    // 根据ID查询用户（测试接口）
    @GetMapping("/{id}")
    public Result<String> getUser(@PathVariable Long id) {
        // 如果你希望调用 service 中的 getUserById，可以改成：
        // return userService.getUserById(id);
        // 目前保持原样
        return Result.success("查询成功，返回ID为 " + id + " 的用户信息");
    }

    // 新增：分页查询用户列表
    // GET /api/users/page?pageNum=1&pageSize=5
    @GetMapping("/page")
    public Result<IPage<User>> getUserPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "5") Integer pageSize) {
        return userService.getUserPage(pageNum, pageSize);
    }

    @GetMapping("/{id}/detail")
    public Result<UserDetailVO> getUserDetail(@PathVariable("id") Long userId) {
        return userService.getUserDetail(userId);
    }

    // 更新用户扩展信息
    @PutMapping("/{id}/detail")
    public Result<String> updateUserInfo(@PathVariable("id") Long userId,
                                         @RequestBody UserInfo userInfo) {
        return userService.updateUserInfo(userId, userInfo);
    }

    // 删除用户（连带删除扩展信息）
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable("id") Long userId) {
        return userService.deleteUser(userId);
    }
}