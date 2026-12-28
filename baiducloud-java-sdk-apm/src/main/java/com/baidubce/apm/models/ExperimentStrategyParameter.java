package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentStrategyParameter {
    /**
     * 评估参数名称。
     */
    private String name;

    /**
     * 取值方式，可选项为[STATIC, REFERENCE]。
     */
    private String valueType;

    /**
     * 参数值列表。
     */
    private List<String> values;

    /**
     * 字段映射。
     */
    private String mapping;

    public ExperimentStrategyParameter setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ExperimentStrategyParameter setValueType(String valueType) {
        this.valueType = valueType;
        return this;
    }

    public String getValueType() {
        return this.valueType;
    }

    public ExperimentStrategyParameter setValues(List<String> values) {
        this.values = values;
        return this;
    }

    public List<String> getValues() {
        return this.values;
    }

    public ExperimentStrategyParameter setMapping(String mapping) {
        this.mapping = mapping;
        return this;
    }

    public String getMapping() {
        return this.mapping;
    }

    @Override
    public String toString() {
        return "ExperimentStrategyParameter{" + "name=" + name + "\n" + "valueType=" + valueType + "\n" + "values=" + values + "\n" + "mapping=" + mapping + "\n" + "}";
    }

}