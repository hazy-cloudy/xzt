package com.xzt.dev.java.v1;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import lombok.Data;
import org.junit.Test;

import java.util.*;
import java.util.stream.Collectors;

public class XZT20251202V01 {

    private static Map<String, Integer> heroMap = new HashMap<>();
    private static Map<Integer, String> countryMap = new HashMap<>();
    private static Map<String, Integer> yearMap = new HashMap<>();

    static {
        heroMap.put("狂傲天", 1);
        heroMap.put("假面骑士",3);
        heroMap.put("钢铁侠",2);
        heroMap.put("惊奇队长",2);
        heroMap.put("哪吒",1);
        heroMap.put("雅典娜",5);
        heroMap.put("宙斯",5);
        heroMap.put("孙悟空",1);
        heroMap.put("刹帝利",4);

        countryMap.put(1, "中国");
        countryMap.put(2, "美国");
        countryMap.put(3, "日本");
        countryMap.put(4, "印度");
        countryMap.put(5, "希腊");

        yearMap.put("狂傲天", 300);
        yearMap.put("假面骑士",20);
        yearMap.put("钢铁侠",21);
        yearMap.put("惊奇队长",17);
        yearMap.put("哪吒",2000);
        yearMap.put("雅典娜",900);
        yearMap.put("宙斯",1000);
        yearMap.put("孙悟空",500);
        yearMap.put("刹帝利",1200);
    }

    //TODO 1. println List<Hero>的 Json 对象
    @Test
    public void assemblyHero(){
        ArrayList<Hero> heroelist  = new ArrayList<>();
        for (String name:heroMap.keySet()) {
            int countrynumber=heroMap.get(name);
            String country= countryMap.get(countrynumber);
            int year=yearMap.get(name);
            Hero hero = new Hero(name,country,year);
            heroelist.add(hero);

        }
        System.out.println(JSON.toJSONString(heroelist));

    }

    //TODO 2. println 一个Map<String, Integer>的 Json 对象，统计出每个国家的英雄数量
    @Test
    public void countHero(){
        HashMap<String, Integer> countryHashMap = new HashMap<>();
        for(String name:heroMap.keySet()){
            int countrynumber=heroMap.get(name);
            String country= countryMap.get(countrynumber);
            if(!countryHashMap.containsKey(country)){
                countryHashMap.put(country,1);

            }else{
                int newvalue = (Integer) countryHashMap.get(country);
                countryHashMap.put(country,newvalue+1);
            }
        }
//        for (String keys:countryHashMap.keySet()) {
//            JSONObject jsonObject = new JSONObject();
//            jsonObject.put( keys,countryHashMap.get(keys));
//            System.out.println(jsonObject.toString());
//        }
        System.out.println(JSON.toJSONString(countryHashMap));
    }

    //TODO 3. println 一个Map<String, String>的 Json 对象，根据年龄进行倒着排序，key是英雄名字，value是国家
    @Test
    public void orderByCountry(){
        //map对值的顺序转换，用stream流。也能用comparator
        Map sortedmap=yearMap.entrySet()
                        .stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed()//倒序
                         )
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(oldvalue,newvalue)->oldvalue,LinkedHashMap::new));
        for (Object key:sortedmap.keySet()) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put((String) key,heroMap.get(key));
            System.out.println(jsonObject.toString());

        }
    }

    //TODO 4. 在当前包下创建一个XZT20251202V01Enum枚举类，并在枚举类中实现：
    // 根据国家获取该国家所有英雄的枚举实例 定义方法: getHeroByCountry(String country)；
    // 根据年龄范围获取范围内的所有英雄的枚举实例 定义方法: getHeroByYears(Integer startYear, Integer endYear)


    @Data
    public class Hero{
        private String name;
        private String country;
        private Integer year;
        public Hero(String heroName, String country, Integer year) {
            this.name = heroName;
            this.country = country;
            this.year = year;
        }


    }
}
