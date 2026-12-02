package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FieldRegexRule {
    /**
     * 规则作用的字段名。为空的规则会被忽略
     */
    private String field;

    /**
     * 匹配该字段值的正则。为空或无法编译时预览失败
     */
    private String regex;

    public FieldRegexRule setField(String field) {
        this.field = field;
        return this;
    }

    public String getField() {
        return this.field;
    }

    public FieldRegexRule setRegex(String regex) {
        this.regex = regex;
        return this;
    }

    public String getRegex() {
        return this.regex;
    }

    @Override
    public String toString() {
        return "FieldRegexRule{" + "field=" + field + "\n" + "regex=" + regex + "\n" + "}";
    }

}