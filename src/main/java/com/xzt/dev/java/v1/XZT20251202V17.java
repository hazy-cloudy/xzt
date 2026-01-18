package com.xzt.dev.java.v1;

import lombok.Data;

/**
 * 基于 Demo 类实现 restful 风格的接口
 * 用 XZT20251215V04{@link com.xzt.dev.java.v2.XZT20251215V04} 的本地缓存 做存储
 * 支持新增: type 和 demoDescription 要求入参非空
 * 支持修改：所有属性非空
 * 支持删除：id非空
 * 支持查找：id、type都可查找
 */
public class XZT20251202V17 {

    @Data
    public class Demo{
        private Integer id;
        private String type;
        private String demoDescription;
    }
}
