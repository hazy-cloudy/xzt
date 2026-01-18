package com.xzt.dev.java.v1;

import java.util.*;

public enum XZT20251202V01Enum {
    // 根据国家获取该国家所有英雄的枚举实例 定义方法: getHeroByCountry(String country)；
    // 根据年龄范围获取范围内的所有英雄的枚举实例 定义方法: getHeroByYears(Integer startYear, Integer endYear)


    KUANG_AO_TIAN("狂傲天", "中国", 300),
    JIA_MIAN_QI_SHI("假面骑士", "日本", 20),
    GANG_TIE_XIA("钢铁侠", "美国", 21),
    JING_QI_DUI_ZHANG("惊奇队长", "美国", 17),
    NE_ZHA("哪吒", "中国", 2000),
    YA_DI_NA("雅典娜", "希腊", 900),
    ZHOU_SI("宙斯", "希腊", 1000),
    SUN_WU_KONG("孙悟空", "中国", 500),
    SHA_DI_LI("刹帝利", "印度", 1200);
    private final String heroName;
    private final String country;
    private final Integer year  ;

    XZT20251202V01Enum(String heroName, String country, Integer year) {
        this.heroName = heroName;
        this.country = country;
        this.year= year;
    }

}
