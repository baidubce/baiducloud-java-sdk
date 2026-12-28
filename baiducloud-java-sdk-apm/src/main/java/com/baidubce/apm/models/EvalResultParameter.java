package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalResultParameter {
    /**
     * 评估参数名称。
     */
    private String name;

    /**
     * 取值方式，可选项为 STATIC - 静态值 REFERENCE - 引用被评估数据的字段。
     */
    private String valueType;

    /**
     * 字段映射，valueType=REFERENCE时返回，STATIC时为空。
     */
    private String mapping;

    /**
     * 参数本次评估的实际取值，可为多个值，取不到时为空数组。
     */
    private List<String> values;

    public EvalResultParameter setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvalResultParameter setValueType(String valueType) {
        this.valueType = valueType;
        return this;
    }

    public String getValueType() {
        return this.valueType;
    }

    public EvalResultParameter setMapping(String mapping) {
        this.mapping = mapping;
        return this;
    }

    public String getMapping() {
        return this.mapping;
    }

    public EvalResultParameter setValues(List<String> values) {
        this.values = values;
        return this;
    }

    public List<String> getValues() {
        return this.values;
    }

    @Override
    public String toString() {
        return "EvalResultParameter{" + "name=" + name + "\n" + "valueType=" + valueType + "\n" + "mapping=" + mapping + "\n" + "values=" + values + "\n" + "}";
    }

}