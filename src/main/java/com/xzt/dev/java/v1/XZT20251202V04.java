package com.xzt.dev.java.v1;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import lombok.Data;
import org.junit.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.TestInstance;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 从 resource 中读取 XZT20251202V04 目录下的所有 json 数据（基于FastJSON实现）
 */
public class XZT20251202V04 {

    // JSON文件根目录（resource下XZT20251202V04路径，本地调试可填绝对路径）
    private static final String JSON_ROOT_PATH = "src/main/resources/XZT20251202V04/";

    /**
     * 通用JSON文件读取方法（FastJSON版）
     * @param fileName JSON文件名（如user.json/role.json）
     * @param typeReference 目标类型
     * @return 解析后的列表
     */
    public static <T> List<T> readJsonFile(String fileName, TypeReference<List<T>> typeReference) throws IOException {
        File jsonFile = new File(JSON_ROOT_PATH + fileName);
        // 读取文件内容为字符串
        try (FileInputStream fis = new FileInputStream(jsonFile)) {
            byte[] bytes = new byte[(int) jsonFile.length()];
            fis.read(bytes);
            String jsonStr = new String(bytes, StandardCharsets.UTF_8);
            // FastJSON解析为指定类型列表
            return JSON.parseObject(jsonStr, typeReference);
        }
    }

    //TODO 1. 打印包含用户全量信息的UserDO列表JSON，权限格式：target@permission#permission
    @Test
    public void getAllUserDO() {
        try {
            // 1. 读取所有JSON数据源（FastJSON解析）
            List<RoleJson> roleList = readJsonFile("role.json", new TypeReference<List<RoleJson>>() {});
            List<PermissionJson> permList = readJsonFile("permission.json", new TypeReference<List<PermissionJson>>() {});
            List<UserJson> userList = readJsonFile("user.json", new TypeReference<List<UserJson>>() {});
            List<DeptJson> deptList = readJsonFile("dept.json", new TypeReference<List<DeptJson>>() {});

            // 2. 构建ID映射（提高查询效率）
            Map<Integer, RoleJson> roleIdMap = roleList.stream().collect(Collectors.toMap(RoleJson::getId, r -> r));
            Map<Integer, DeptJson> deptIdMap = deptList.stream().collect(Collectors.toMap(DeptJson::getId, d -> d));
            Map<Integer, PermissionJson> permIdMap = permList.stream().collect(Collectors.toMap(PermissionJson::getId, p -> p));

            // 3. 封装UserDO列表（匹配JSON数据源结构）
            List<UserDO> userDOList = new ArrayList<>();
            for (UserJson user : userList) {
                UserDO userDO = new UserDO();
                userDO.setUserid(user.getId());
                userDO.setUsername(user.getName());

                // 封装部门信息
                DeptJson dept = deptIdMap.get(user.getDeptId());
                DeptDO deptDO = new DeptDO();
                deptDO.setId(dept.getId());
                deptDO.setName(dept.getName());
                deptDO.setParent(dept.getParent());
                userDO.setDept(deptDO);

                // 封装角色信息（兼容role.json中name/nameCN字段）
                RoleJson role = roleIdMap.get(user.getRoleId());
                RoleDO roleDO = new RoleDO();
                roleDO.setRoleid(role.getId());
                // 优先取name，无则取nameCN
                roleDO.setRolename(Optional.ofNullable(role.getName()).orElse(role.getNameCN()));
                userDO.setRole(roleDO);

                // 封装权限信息（格式：target@permission#permission）
                List<Integer> rolePermIds = role.getPermissions();
                Map<String, List<String>> targetPermMap = new HashMap<>();
                for (Integer permId : rolePermIds) {
                    PermissionJson perm = permIdMap.get(permId);
                    if (perm != null) {
                        targetPermMap.computeIfAbsent(perm.getTarget(), k -> new ArrayList<>())
                                .add(perm.getPermission());
                    }
                }
                // 拼接最终权限字符串（多target用逗号分隔）
                String permStr = targetPermMap.entrySet().stream()
                        .map(e -> e.getKey() + "@" + String.join("#", e.getValue()))
                        .collect(Collectors.joining(","));
                userDO.setPermissionStr(permStr);

                userDOList.add(userDO);
            }


            System.out.println(JSON.toJSONString(userDOList, String.valueOf(true)));

        } catch (IOException e) {
            System.err.println("读取/解析JSON文件失败：" + e.getMessage());
            e.printStackTrace();
        }
    }

    //TODO 2. 验证指定用户是否拥有指定权限（示例：验证"八戒"是否有"code_merge"权限）
    @Test
    public boolean checkUserPermission(String userName, String... permissions) {
        try {
            // 1. 读取核心数据
            List<RoleJson> roleList = readJsonFile("role.json", new TypeReference<List<RoleJson>>() {});
            List<PermissionJson> permList = readJsonFile("permission.json", new TypeReference<List<PermissionJson>>() {});
            List<UserJson> userList = readJsonFile("user.json", new TypeReference<List<UserJson>>() {});

            // 2. 查找目标用户（按用户名匹配）
            UserJson targetUser = userList.stream()
                    .filter(u -> userName.equals(u.getName()))
                    .findFirst()
                    .orElse(null);
            if (targetUser == null) {
                System.out.println("用户[" + userName + "]不存在");
                return false;
            }

            // 3. 查找用户关联的角色
            RoleJson userRole = roleList.stream()
                    .filter(r -> r.getId() == targetUser.getRoleId())
                    .findFirst()
                    .orElse(null);
            if (userRole == null) {
                System.out.println("用户[" + userName + "]的角色不存在");
                return false;
            }

            // 4. 收集用户所有权限
            Set<String> userPermSet = new HashSet<>();
            for (Integer permId : userRole.getPermissions()) {
                permList.stream()
                        .filter(p -> p.getId() == permId)
                        .findFirst()
                        .ifPresent(p -> userPermSet.add(p.getPermission()));
            }

            // 5. 校验权限（需包含所有传入的权限）
            for (String perm : permissions) {
                if (!userPermSet.contains(perm)) {
                    System.out.println("用户[" + userName + "]无权限：" + perm);
                    return false;
                }
            }
            System.out.println("用户[" + userName + "]拥有指定所有权限");
            return true;

        } catch (IOException e) {
            System.err.println("权限校验失败：" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ===================== 对外输出的实体类 =====================
    /**
     * 用户实体（最终输出用）
     */
    @Data
    public static class UserDO {
        private int userid;
        private String username;
        private RoleDO role;
        private String permissionStr; // 权限字符串（target@permission#permission）
        private DeptDO dept;

    }

    /**
     * 部门实体（最终输出用）
     */
    @Data
    public static class DeptDO {
        private int id;
        private String name;
        private int parent;

    }

    /**
     * 角色实体（最终输出用）
     */
    @Data
    public static class RoleDO {
        private int roleid;
        private String rolename;

    }

    // ===================== JSON解析专用实体类（匹配JSON文件字段） =====================
    /**
     * 角色JSON解析实体（匹配role.json字段）
     */
    @Data
    private static class RoleJson {
        private int id;
        private String name;       // 研发工程师、研发负责人等
        private String nameCN;     // 测试工程师、地推人员等
        private String nameEN;
        private List<Integer> permissions; // 权限ID列表

    }

    /**
     * 权限JSON解析实体（匹配permission.json字段）
     */
    @Data
    private static class PermissionJson {
        private int id;
        private String permission; // code_pull、code_merge等
        private String target;     // gitlab、promotion等

    }

    /**
     * 用户JSON解析实体（匹配user.json字段）
     */
    @Data
    private static class UserJson {
        private int id;          // 用户ID
        private String name;     // 大圣、八戒、沙僧等
        private int roleId;      // 角色ID
        private int deptId;      // 部门ID

    }

    /**
     * 部门JSON解析实体（匹配dept.json字段）
     */
    @Data
    private static class DeptJson {
        private int id;          // 部门ID
        private String name;     // 研发部、1部一组等
        private int parent;      // 父部门ID

    }

    // ===================== 测试方法 =====================
    public static void main(String[] args) {
        XZT20251202V04 demo = new XZT20251202V04();

        // 测试TODO1：打印所有用户全量信息（含权限格式化）
        demo.getAllUserDO();

        // 测试TODO2：验证"八戒"是否有"code_merge"权限（预期返回true）
        boolean hasPermission = demo.checkUserPermission("八戒", "code_merge");
        System.out.println("\n===== 权限校验结果 =====");
        System.out.println("八戒是否拥有code_merge权限：" + hasPermission);
    }
}