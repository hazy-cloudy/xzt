package com.xzt.dev.java.v1;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.alibaba.fastjson2.util.BeanUtils;
import lombok.Data;
import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static com.xzt.dev.java.v1.XZT20251202V04.readJsonFile;

/**
 * 从 resource 中读取 XZT20251202V05 目录下的所有 json 数据
 * 再完成对应的任务
 */
public class XZT20251202V05 {



    public void calculateOptions() throws IOException {
        calculate(1000001);
    }
    private static final String conditionJsonPath ="src/main/resource/XZT20251202V05/condition.json";
    private static final String optionJsonPath ="src/main/resource/XZT20251202V05/option.json";


    //TODO 1. 实现一个条件计算器，适用于 condition.json 的多种计算规则
    // 输出 CalculateResult 的 List 集合，要求 conditionResults 集合的数据按照 conditionSort 顺序排序

    public void calculate(Integer val) throws IOException {
        ArrayList<CalculateResult> calculateResultList = new ArrayList<>();
        // ✅ 修正BUG2：文件和实体类对应上，修正读反问题
        List<OptionDTO> optionDTOS = JSON.parseArray(optionJsonPath, OptionDTO.class);
        List<ConditionDTO> conditionDTOS = JSON.parseArray(conditionJsonPath, ConditionDTO.class);
        optionDTOS.stream().collect(Collectors.toMap(OptionDTO::getId, optionDTO -> optionDTO));
        conditionDTOS.stream().collect(Collectors.toMap(ConditionDTO::getId, conditionDTO -> conditionDTO));
        // 条件按sort排序 你的写法是对的 ✔️
        List<ConditionDTO> sortedconditionDTOS = conditionDTOS.stream()
                .sorted(Comparator.comparing(ConditionDTO::getConditionSort))
                .collect(Collectors.toList());

        System.out.println();
    }

    //TODO 2. 实现一个条件计算器，适用于 condition.json 的多种计算规则
    // 输出 CalculateProcess 的 List 集合，要求 conditionResults 集合的数据按照 conditionSort 顺序排序
    // 计算规则：符合金额区间的计算条件都要进行计算，且所有计算条件过程都要保留
    // 例如： 10000 -> 0 ~ 1000 : 0.05 = 50; 1000 ~ 10000 : 0.04 = 360; 总计 410
    public void calculate(Integer val, String ...opotions){

    }
    public static void main(String [] args){
        XZT20251202V05 xzt20251202V05 = new XZT20251202V05();
        try {
            xzt20251202V05.calculate(100);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Data
    public class CalculateResult{
        // 选项类型
        private String optionType;
        // 选项名称
        private String optionName;
        // 条件计算结果集合
        private List<ConditionResult> conditionResults;
        // 条件计算的总值
        private Double totalValue;
    }

    @Data
    public class ConditionResult{
        // 条件名称
        private String conditionName;
        // 条件序号
        private String conditionSort;
        // 条件计算结果
        private Double conditionValue;
    }

    @Data
    public class CalculateProcess{
        // 选项名称
        private String optionName;
        // 条件名称
        private String conditionName;
        // 计算过程 1000 * 0.05 = 50
        private String calculateProcess;
        // 计算结果 50
        private Double calculateValue;
        // 条件序号
        private String conditionSort;
    }
@Data
private static class OptionDTO {
        int id;
    private String optionType;
    private String optionName;
}

@Data
private static class ConditionDTO {
        int id;
    private String conditionName;
    private String conditionSort;
    private Integer startVal;
    private Integer endVal;
    private Double rate;
}
}
