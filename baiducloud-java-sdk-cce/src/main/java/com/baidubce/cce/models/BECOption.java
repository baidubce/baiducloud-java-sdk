package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BECOption {
    /**
     * BEC 区域
     */
    private String becRegion;

    /**
     * BEC 城市
     */
    private String becCity;

    /**
     * BEC 运营商
     */
    private String becServiceProvider;

    public BECOption setBecRegion(String becRegion) {
        this.becRegion = becRegion;
        return this;
    }

    public String getBecRegion() {
        return this.becRegion;
    }

    public BECOption setBecCity(String becCity) {
        this.becCity = becCity;
        return this;
    }

    public String getBecCity() {
        return this.becCity;
    }

    public BECOption setBecServiceProvider(String becServiceProvider) {
        this.becServiceProvider = becServiceProvider;
        return this;
    }

    public String getBecServiceProvider() {
        return this.becServiceProvider;
    }

    @Override
    public String toString() {
        return "BECOption{" + "becRegion=" + becRegion + "\n" + "becCity=" + becCity + "\n" + "becServiceProvider=" + becServiceProvider + "\n" + "}";
    }

}