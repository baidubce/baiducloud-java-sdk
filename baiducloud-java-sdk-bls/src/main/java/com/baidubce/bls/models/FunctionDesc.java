package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FunctionDesc {
    /**
     * 函数名，例如 `e_regex`、`e_json`、`e_set`
     */
    private String funcName;

    /**
     * 函数用途说明
     */
    private String funcUseDesc;

    /**
     * 函数语法说明，包含参数顺序和默认值
     */
    private String funcSyntaxDesc;

    /**
     * 返回值类型说明，例如 `返回日志(LOG)`
     */
    private String returnType;

    /**
     * 函数分类，例如 `字段值提取函数`
     */
    private String funcType;

    /**
     * 是否为可变参数函数
     */
    private Boolean isVariadic;

    /**
     * 最大参数个数
     */
    private Integer maxArgumentSize;

    /**
     * 参数列表
     */
    private List<FunctionArgument> arguments;

    /**
     * 函数示例，包含原始日志、加工规则和加工结果，文本较长
     */
    private String funcDemo;

    public FunctionDesc setFuncName(String funcName) {
        this.funcName = funcName;
        return this;
    }

    public String getFuncName() {
        return this.funcName;
    }

    public FunctionDesc setFuncUseDesc(String funcUseDesc) {
        this.funcUseDesc = funcUseDesc;
        return this;
    }

    public String getFuncUseDesc() {
        return this.funcUseDesc;
    }

    public FunctionDesc setFuncSyntaxDesc(String funcSyntaxDesc) {
        this.funcSyntaxDesc = funcSyntaxDesc;
        return this;
    }

    public String getFuncSyntaxDesc() {
        return this.funcSyntaxDesc;
    }

    public FunctionDesc setReturnType(String returnType) {
        this.returnType = returnType;
        return this;
    }

    public String getReturnType() {
        return this.returnType;
    }

    public FunctionDesc setFuncType(String funcType) {
        this.funcType = funcType;
        return this;
    }

    public String getFuncType() {
        return this.funcType;
    }

    public FunctionDesc setIsVariadic(Boolean isVariadic) {
        this.isVariadic = isVariadic;
        return this;
    }

    public Boolean getIsVariadic() {
        return this.isVariadic;
    }

    public FunctionDesc setMaxArgumentSize(Integer maxArgumentSize) {
        this.maxArgumentSize = maxArgumentSize;
        return this;
    }

    public Integer getMaxArgumentSize() {
        return this.maxArgumentSize;
    }

    public FunctionDesc setArguments(List<FunctionArgument> arguments) {
        this.arguments = arguments;
        return this;
    }

    public List<FunctionArgument> getArguments() {
        return this.arguments;
    }

    public FunctionDesc setFuncDemo(String funcDemo) {
        this.funcDemo = funcDemo;
        return this;
    }

    public String getFuncDemo() {
        return this.funcDemo;
    }

    @Override
    public String toString() {
        return "FunctionDesc{" + "funcName=" + funcName + "\n" + "funcUseDesc=" + funcUseDesc + "\n" + "funcSyntaxDesc=" + funcSyntaxDesc + "\n" + "returnType=" + returnType
                + "\n" + "funcType=" + funcType + "\n" + "isVariadic=" + isVariadic + "\n" + "maxArgumentSize=" + maxArgumentSize + "\n" + "arguments=" + arguments + "\n"
                + "funcDemo=" + funcDemo + "\n" + "}";
    }

}