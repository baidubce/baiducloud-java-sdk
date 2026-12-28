package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalParameterValue {
    /**
     * 评估参数名称。
     */
    private String name;

    /**
     * 值类型。
     */
    private String valueType;

    /**
     * STATIC 类型的静态参数值列表。仅当策略中已有静态配置且取值非空时返回。
     */
    private List<String> values;

    /**
     * 字段映射。
     */
    private String mapping;

    public EvalParameterValue setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvalParameterValue setValueType(String valueType) {
        this.valueType = valueType;
        return this;
    }

    public String getValueType() {
        return this.valueType;
    }

    public EvalParameterValue setValues(List<String> values) {
        this.values = values;
        return this;
    }

    public List<String> getValues() {
        return this.values;
    }

    public EvalParameterValue setMapping(String mapping) {
        this.mapping = mapping;
        return this;
    }

    public String getMapping() {
        return this.mapping;
    }

    @Override
    public String toString() {
        return "EvalParameterValue{" + "name=" + name + "\n" + "valueType=" + valueType + "\n" + "values=" + values + "\n" + "mapping=" + mapping + "\n" + "}";
    }

}