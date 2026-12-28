package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalParameterDef {
    /**
     * 评估参数名称。
     */
    private String name;

    /**
     * 参数标签，与name一致。
     */
    private String label;

    /**
     * 参数控件类型，当前为 INPUT。
     */
    private String type;

    /**
     * 该参数是否必填，固定为true。
     */
    private Boolean required;

    /**
     * 可选的参数值。
     */
    private List<String> options;

    /**
     * 参数默认值列表。
     */
    private List<String> defaultValues;

    public EvalParameterDef setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvalParameterDef setLabel(String label) {
        this.label = label;
        return this;
    }

    public String getLabel() {
        return this.label;
    }

    public EvalParameterDef setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public EvalParameterDef setRequired(Boolean required) {
        this.required = required;
        return this;
    }

    public Boolean getRequired() {
        return this.required;
    }

    public EvalParameterDef setOptions(List<String> options) {
        this.options = options;
        return this;
    }

    public List<String> getOptions() {
        return this.options;
    }

    public EvalParameterDef setDefaultValues(List<String> defaultValues) {
        this.defaultValues = defaultValues;
        return this;
    }

    public List<String> getDefaultValues() {
        return this.defaultValues;
    }

    @Override
    public String toString() {
        return "EvalParameterDef{" + "name=" + name + "\n" + "label=" + label + "\n" + "type=" + type + "\n" + "required=" + required + "\n" + "options=" + options + "\n"
                + "defaultValues=" + defaultValues + "\n" + "}";
    }

}