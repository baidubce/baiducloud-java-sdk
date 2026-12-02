package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FieldInfo {
    /**
     * 字段名。JSON 和键值解析使用日志中的键；正则和分隔解析不赋值，返回空串
     */
    private String fieldName;

    /**
     * 字段类型，取值为 `string`、`int`、`float`、`bool`
     */
    private String fieldType;

    /**
     * 字段值，类型随 `fieldType` 变化
     */
    private Object fieldValue;

    public FieldInfo setFieldName(String fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    public String getFieldName() {
        return this.fieldName;
    }

    public FieldInfo setFieldType(String fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public String getFieldType() {
        return this.fieldType;
    }

    public FieldInfo setFieldValue(Object fieldValue) {
        this.fieldValue = fieldValue;
        return this;
    }

    public Object getFieldValue() {
        return this.fieldValue;
    }

    @Override
    public String toString() {
        return "FieldInfo{" + "fieldName=" + fieldName + "\n" + "fieldType=" + fieldType + "\n" + "fieldValue=" + fieldValue + "\n" + "}";
    }

}