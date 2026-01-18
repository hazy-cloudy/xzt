package com.xzt.dev.java.v1;

/**
 * @author Simon
 * @version 1.0
 * @date 2025/12/8 23:21
 * 注意金额都是以分为单位
 */
public class XZT20251202V07 {

    // TODO 1. 创建一个订单信息对象，加载resource同名目录下的orderinfo.json，提供订单信息查询接口
    class OrderInfo{}
    public OrderInfo getOrderInfo(String orderId){
        return null;
    }

    // TODO 2. 加载resource同名目录下的calcrule.json 构建一个电商平台佣金计费规则引擎

    // TODO 3. 实现一个订单平台佣金试算接口，根据订单信息与规则返回佣金试算结果，匹配费率即可，不需要阶梯计算,匹配失败需要走默认规则
    // 进阶要求：代码简洁，可读性高，高度复用，可扩展
    /**
     * 佣金试算接口，必须使用BigDecimal进行五舍六入的取整计算：200.5 ≈ 200 200.6 ≈ 201(手动实现)
     * @param orderId
     * @return
     */
    public Long preCalcOrderFee(String orderId){
        return null;
    }
}
