package com.xzt.dev;

import com.xzt.dev.java.v1.XZT20251202V01;
import com.xzt.dev.java.v1.XZT20251202V02;

public class Main {
    public static void main(String[] args) {

        // XZT20251202V01 Run Test
        XZT20251202V01 v01 = new XZT20251202V01();
        v01.assemblyHero();
        v01.countHero();
        v01.orderByCountry();
        // XZT20251202V01Enum 枚举类的方法调用getHeroByCountry, getHeroByYears
        // ...

        // XZT20251202V02 Run Test
         XZT20251202V02 v02 = new XZT20251202V02();
         v02.parseToDouble();
         v02.parseToInteger2Binary();
         v02.parseToHex();
         v02.replaceStr();
    }
}