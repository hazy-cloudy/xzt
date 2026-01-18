package com.xzt.dev.java.v1;

/**
 * 基于 XZT20251202V13
 * 1. 启用新线程作为告警中心，监听911端口，接收告警日志，并发送邮件通知告警信息，可以自发自收
 * 2.之前的线程作为监控中心，连接911端口，发送告警文案
 * 3. 升级配置优化告警策略
 *      支持多阶梯告警，比如 成功率 跌下90%则打印，跌下70%则打印+发邮件，超时占比同上
 *      支持告警抄送，配置抄送邮箱
 * 邮件依赖：
 * <dependency>
 *     <groupId>com.sun.mail</groupId>
 *     <artifactId>jakarta.mail</artifactId>
 *     <version>2.2.0</version>
 * </dependency>
 *
 * 需要注意以下几点：
 * 需设计合理的线程模型避免阻塞；
 * 邮件发送可能因网络波动导致失败，建议异步执行；
 * 注意端口占用和防火墙限制问题。
 */
public class XZT20251202V14 {
}
