package com.xzt.dev.java.v1;

import lombok.Data;

/**
 * 从 resource 中读取 XZT20251202V06 目录下的所有 json 数据
 * 密码:
 * 吴生 123456
 * 谢广 aaabbb
 * 陈莉 abc123
 * 再完成对应的任务
 */
public class XZT20251202V06 {

    //TODO 1. 对当前登录用户进行手机号校验和密码进行校验，密码加密方式为 BCryptPasswordEncoder ，比对数据中该用户是否存在
    // 若存在则为用户用 UUID 生成一个唯一字符串作为 token ，组装一个 Token 对象，并保存 Token 与用户的映射关系
    public void checkUser(String phone, String password){
        // ...

    }

    //TODO 2. 校验 token 是否存在，并判断 token 是否过期，若存在且未过期则输出用户信息
    // 若 token 即将过期，则先刷新 token 再输出用户信息
    public void checkToken(String token){
        // ...
    }

    //TODO 3. 使用 refresh_token 来进行更新 token ，则进行 token 更新操作
    public void refreshToken(String refreshToken){
        // ...
    }

    @Data
    public class Token{
        private String token;
        private Long expire;
        private String refreshToken;
    }
}
