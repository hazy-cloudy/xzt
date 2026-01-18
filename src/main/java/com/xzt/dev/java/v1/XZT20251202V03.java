package com.xzt.dev.java.v1;


import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.util.BeanUtils;
import lombok.Data;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

public class XZT20251202V03 {

    private final static String deptJson = "" +
            "[{\"id\":1,\"name\":\"研发部\",\"parent\": 0}," +
            "{\"id\":2,\"name\":\"运营部\",\"parent\": 0}," +
            "{\"id\":3,\"name\":\"研发部1部\",\"parent\": 1}," +
            "{\"id\":4,\"name\":\"研发部2部\",\"parent\": 1}," +
            "{\"id\":5,\"name\":\"1部一组\",\"parent\": 3}," +
            "{\"id\":6,\"name\":\"1部二组\",\"parent\": 3}," +
            "{\"id\":7,\"name\":\"2部一组\",\"parent\": 4}," +
            "{\"id\":8,\"name\":\"2部二组\",\"parent\": 4}," +
            "{\"id\":9,\"name\":\"推广\",\"parent\": 2}," +
            "{\"id\":10,\"name\":\"对接\",\"parent\": 2}]";

    private final static String userJson = "" +
            "[{\"id\":1,\"name\":\"大圣\",\"deptId\": 5}," +
            "{\"id\":2,\"name\":\"八戒\",\"deptId\": 5}," +
            "{\"id\":3,\"name\":\"沙僧\",\"deptId\": 5}," +
            "{\"id\":4,\"name\":\"哪吒\",\"deptId\": 6}," +
            "{\"id\":5,\"name\":\"金吒\",\"deptId\": 6}," +
            "{\"id\":6,\"name\":\"木吒\",\"deptId\": 6}," +
            "{\"id\":7,\"name\":\"张三丰\",\"deptId\": 7}," +
            "{\"id\":8,\"name\":\"东方不败\",\"deptId\": 7}," +
            "{\"id\":9,\"name\":\"独孤求败\",\"deptId\": 7}," +
            "{\"id\":10,\"name\":\"刘备\",\"deptId\": 8}," +
            "{\"id\":11,\"name\":\"曹操\",\"deptId\": 8}," +
            "{\"id\":12,\"name\":\"孙权\",\"deptId\": 8}," +
            "{\"id\":13,\"name\":\"西施\",\"deptId\": 9}," +
            "{\"id\":14,\"name\":\"杨玉环\",\"deptId\": 9}," +
            "{\"id\":15,\"name\":\"妲己\",\"deptId\": 9}," +
            "{\"id\":16,\"name\":\"张三娘\",\"deptId\": 10}," +
            "{\"id\":17,\"name\":\"虞美人\",\"deptId\": 10}," +
            "{\"id\":18,\"name\":\"貂蝉\",\"deptId\": 10}]";

    //TODO 2. println DeptDO对象的集合，构建部门的树形结构
    @Test
    public void getAllDeptTree(){
        List<Dept> deptlist = JSON.parseArray(deptJson, Dept.class);
        Map<Integer, Dept> DeptMap = deptlist.stream().collect(Collectors.toMap(Dept::getId, node -> node));
        Map<Integer, DeptDO> DeptMapDO = deptlist.stream().map(dept -> {
            DeptDO deptDO = new DeptDO();
            deptDO.setDeptId(dept.getId());
            deptDO.setDeptName(dept.getName());
            deptDO.setDeptChild(new ArrayList<>());
            return deptDO;
        }).collect(Collectors.toMap(DeptDO::getDeptId, deptDO -> deptDO));
        deptlist.stream().forEach(dept->{
            int parentId=dept.getParent();
            DeptDO childdept = DeptMapDO.get(dept.getId());
            DeptDO parentdept = DeptMapDO.get(parentId);
            if(parentdept!=null&&parentId!=0){
                parentdept.getDeptChild().add(childdept);

            }

        });
        List<DeptDO> depttreelist = deptlist.stream().filter(dept -> dept.getParent() == 0)
                .map(dept -> DeptMapDO.get(dept.getId()))
                .collect(Collectors.toList());
        System.out.println(JSON.toJSONString(depttreelist));

    }

    //TODO 2. println UserDO对象的集合，所属部门的所有层级，以“/”拼接
    @Test
    public void getAllUserDO(){
        List<Dept> deptList = JSON.parseArray(deptJson, Dept.class);
        List<User> userList = JSON.parseArray(userJson, User.class);

        Map<Integer, Dept> deptMap = deptList.stream()
                .collect(Collectors.toMap(Dept::getId, dept -> dept));
        List<UserDO> userDOList = userList.stream().map(user -> {
            UserDO userDO = new UserDO();
            userDO.setUserId(user.getId());
            userDO.setUserName(user.getName());
            userDO.setDeptName(getFullDeptName(user.getDeptId(), deptMap));
            return userDO;
        }).collect(Collectors.toList());

        System.out.println(JSON.toJSONString(userDOList, String.valueOf(true)));
    }

    public String getFullDeptName(Integer deptId, Map<Integer, Dept> deptMap) {
        Dept currDept = deptMap.get(deptId);
        if (currDept == null) {
            return "";
        }
        Integer parentId = currDept.getParent();
        if (parentId == 0) {
            return currDept.getName();
        }
        return getFullDeptName(parentId, deptMap) + "/" + currDept.getName();
    }


    @Data
    public class User{
        private Integer id;
        private String name;
        private Integer deptId;
    }

    @Data
    public class Dept{
        private Integer id;
        private String name;
        private Integer parent;
    }

    @Data
    public class DeptDO{
        private Integer deptId;
        private String deptName;
        private List<DeptDO> deptChild;
    }

    @Data
    public class UserDO{
        private Integer userId;
        private String userName;
        private String deptName;
    }
}
