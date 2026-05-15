package com.stu.helloserver.model.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class UserDetailVO {
    private Long userId;       // 用户ID
    private String username;   // 用户名
    private String realName;   // 真实姓名
    private String phone;      // 手机号
    private String address;    // 地址

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChatResponseVO {
        private String question;
        private String answer;
    }
}