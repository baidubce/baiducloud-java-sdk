package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VarSummary {
    /**
     * 按模板中变量位从左到右排列，每个变量位一项
     */
    private List<VarDistribution> vars;

    public VarSummary setVars(List<VarDistribution> vars) {
        this.vars = vars;
        return this;
    }

    public List<VarDistribution> getVars() {
        return this.vars;
    }

    @Override
    public String toString() {
        return "VarSummary{" + "vars=" + vars + "\n" + "}";
    }

}