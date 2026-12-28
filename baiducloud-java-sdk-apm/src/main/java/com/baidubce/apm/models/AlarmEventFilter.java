package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AlarmEventFilter {
    /**
     * 过滤字段，例如 service.name。
     */
    private String key;

    /**
     * 比较方式。= 和 : 表示相等，!= 表示不等，contains 表示包含，in 表示匹配列表中任一值。
     */
    private String op;

    /**
     * 单值比较的目标值。
     */
    private String value;

    /**
     * 使用 in 时的候选值列表。
     */
    private List<String> values;

    public AlarmEventFilter setKey(String key) {
        this.key = key;
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public AlarmEventFilter setOp(String op) {
        this.op = op;
        return this;
    }

    public String getOp() {
        return this.op;
    }

    public AlarmEventFilter setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public AlarmEventFilter setValues(List<String> values) {
        this.values = values;
        return this;
    }

    public List<String> getValues() {
        return this.values;
    }

    @Override
    public String toString() {
        return "AlarmEventFilter{" + "key=" + key + "\n" + "op=" + op + "\n" + "value=" + value + "\n" + "values=" + values + "\n" + "}";
    }

}