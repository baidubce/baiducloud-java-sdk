package com.baidubce.apm.models;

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

    public EvalParameterValue setMapping(String mapping) {
        this.mapping = mapping;
        return this;
    }

    public String getMapping() {
        return this.mapping;
    }

    @Override
    public String toString() {
        return "EvalParameterValue{" + "name=" + name + "\n" + "valueType=" + valueType + "\n" + "mapping=" + mapping + "\n" + "}";
    }

}