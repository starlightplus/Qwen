package com.stu.helloserver.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.stu.helloserver.common.Result;
import com.stu.helloserver.dto.UserDTO;
import com.stu.helloserver.entity.User;
import com.stu.helloserver.entity.UserInfo;
import com.stu.helloserver.model.vo.UserDetailVO;

public interface UserService {
    Result<String> register(UserDTO userDTO);
    Result<String> login(UserDTO userDTO);
    Result<String> getUserById(Long id);

    // 新增：分页查询用户列表
    Result<IPage<User>> getUserPage(Integer pageNum, Integer pageSize);
    
    // 新增：获取用户详细信息
    Result<UserDetailVO> getUserDetail(Long userId);
    
    // 新增：更新用户信息
    Result<String> updateUserInfo(Long userId, UserInfo userInfo);
    
    // 新增：删除用户
    Result<String> deleteUser(Long userId);
}