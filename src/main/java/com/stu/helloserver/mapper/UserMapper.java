package com.stu.helloserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stu.helloserver.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 继承 BaseMapper 后，常用 CRUD 方法都有了，无需额外写 SQL
    
    @Select("SELECT * FROM sys_user WHERE username = #{username}")
    User selectByUsername(String username);
}