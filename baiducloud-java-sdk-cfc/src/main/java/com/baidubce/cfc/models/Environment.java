package com.baidubce.cfc.models;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Environment {
    /**
     * 环境变量参数。
     */
    @JsonProperty("Variables")
    private Map<String, String> variables;

    public Environment setVariables(Map<String, String> variables) {
        this.variables = variables;
        return this;
    }

    public Map<String, String> getVariables() {
        return this.variables;
    }

    @Override
    public String toString() {
        return "Environment{" + "variables=" + variables + "\n" + "}";
    }

}