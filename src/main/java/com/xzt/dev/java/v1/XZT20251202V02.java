package com.xzt.dev.java.v1;

import org.junit.Test;

public class XZT20251202V02 {

    private static String value = "17.03";


    //TODO 1. println value 转换成 Double 之后的值
    public void parseToDouble(){
        Double doublenumber = Double.parseDouble(value);
        System.out.println(doublenumber);
    }

    //TODO 2. println value 转换成 Integer 之后的二进制值，00000000格式输出
    @Test
    public void parseToInteger2Binary(){
        //有小数的转换要分部转，整数和小数分别转
        double value1=Double.parseDouble(value);
        int intpart = (int) value1;
        String binaryInteger = Integer.toBinaryString(intpart);
        double lowpart=Double.parseDouble(value)-intpart;
        StringBuilder lowstringBuilder = new StringBuilder();
        while(lowpart!=0){
            lowpart*=2;
            int newintpart=(int) lowpart;
            lowstringBuilder.append(newintpart);
            lowpart=lowpart-newintpart;


        }
        System.out.println(binaryInteger+"."+lowstringBuilder);
    }

    //TODO 2. println value 的整数部份转换成 十六进制的字符串，0x0000格式输出
    @Test
    public void parseToHex(){
        //好像是不能这样parse转，强转就行
//        int integerpart=Integer.parseInt(value);
//        System.out.println(integerpart);
        double value1=Double.parseDouble(value);
        int intpart = (int) value1;
        String s = Integer.toBinaryString(intpart);
        System.out.println(s);
    }

    //TODO 3. println value 截取整数部份，并输出 ‘17 * 100’ 的字符串
    @Test
    public void replaceStr(){
        double value1=Double.parseDouble(value);
        int intpart=(int) value1;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(intpart).append("*100");
        System.out.println(stringBuilder);

    }
}
