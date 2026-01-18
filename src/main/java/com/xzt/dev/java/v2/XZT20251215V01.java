package com.xzt.dev.java.v2;

/**
 * V1 进阶
 * 在 implement 包中构建一个自定义不可变对象 Thing
 *
 * 含有属性 id、type、description、hash
 * 实现 Serializable 序列化 serialVersionUID
 * 确保反序列化时对象状态不会被篡改
 * 提供所有属性的获取方法
 * 提供 equals() 方法, 比较 hash 是否相等
 * 提供 clone() 方法, 浅拷贝
 * 提供 deepClone() 方法, 深拷贝
 * 提供 compare() 方法, 对比 id 先后顺序
 */
public class XZT20251215V01 {

    //TODO 1. 创建一个 Thing 对象A
    // 再通过 clone 和 deepClone 方法创建2个新的 Thing 对象B和C
    // 修改A的ID，执行 A、B、C 三个对象的 equals、compare 方法
    public void testThing() {
        // ...
    }

    //TODO 2. 新建一个 Thing 对象
    // 通过反射机制修改 description 的值，验证 Thing 类型是否不可变
    // 如果可变抛出 IllegalAccessException
    public void isImmutable(){
        // ...
    }

    //TODO 3. 新建一个 Thing 对象
    // 通过 ObjectOutputStream、 ObjectInputStream 验证序列化与反序列化
    // 通过 FileOutputStream、 FileInputStream 输出/读取txt文件
    public void checkSerializable(){
        // ...
    }


}
