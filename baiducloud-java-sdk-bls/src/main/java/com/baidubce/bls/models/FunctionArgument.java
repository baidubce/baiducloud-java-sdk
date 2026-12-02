package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FunctionArgument {
    /**
     * 参数名
     */
    private String argName;

    /**
     * 参数说明
     */
    private String argDesc;

    /**
     * 参数位置，从 1 开始
     */
    private Integer argIndex;

    /**
     * 参数值类型，例如 `String`、`Integer`
     */
    private String argValueType;

    /**
     * 默认值，无默认值时为空串
     */
    private String argValueDefault;

    /**
     * 取值范围，例如 `fill/fill-auto/add/add-auto/overwrite/overwrite-auto`，不限取值时为空串
     */
    private String argValueScope;

    /**
     * 是否必填
     */
    private Boolean isNecessary;

    public FunctionArgument setArgName(String argName) {
        this.argName = argName;
        return this;
    }

    public String getArgName() {
        return this.argName;
    }

    public FunctionArgument setArgDesc(String argDesc) {
        this.argDesc = argDesc;
        return this;
    }

    public String getArgDesc() {
        return this.argDesc;
    }

    public FunctionArgument setArgIndex(Integer argIndex) {
        this.argIndex = argIndex;
        return this;
    }

    public Integer getArgIndex() {
        return this.argIndex;
    }

    public FunctionArgument setArgValueType(String argValueType) {
        this.argValueType = argValueType;
        return this;
    }

    public String getArgValueType() {
        return this.argValueType;
    }

    public FunctionArgument setArgValueDefault(String argValueDefault) {
        this.argValueDefault = argValueDefault;
        return this;
    }

    public String getArgValueDefault() {
        return this.argValueDefault;
    }

    public FunctionArgument setArgValueScope(String argValueScope) {
        this.argValueScope = argValueScope;
        return this;
    }

    public String getArgValueScope() {
        return this.argValueScope;
    }

    public FunctionArgument setIsNecessary(Boolean isNecessary) {
        this.isNecessary = isNecessary;
        return this;
    }

    public Boolean getIsNecessary() {
        return this.isNecessary;
    }

    @Override
    public String toString() {
        return "FunctionArgument{" + "argName=" + argName + "\n" + "argDesc=" + argDesc + "\n" + "argIndex=" + argIndex + "\n" + "argValueType=" + argValueType + "\n"
                + "argValueDefault=" + argValueDefault + "\n" + "argValueScope=" + argValueScope + "\n" + "isNecessary=" + isNecessary + "\n" + "}";
    }

}