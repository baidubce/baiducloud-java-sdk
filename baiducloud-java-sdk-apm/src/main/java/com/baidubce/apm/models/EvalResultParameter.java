package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalResultParameter {
    /**
     * 评估器参数名称。
     */
    private String name;

    /**
     * 取值方式。STATIC 表示静态值，REFERENCE 表示引用数据字段。
     */
    private String valueType;

    /**
     * REFERENCE 类型引用的字段路径，例如 experimentInput。
     */
    private String mapping;

    /**
     * STATIC 类型的参数值列表。未设置静态值时可为 null。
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