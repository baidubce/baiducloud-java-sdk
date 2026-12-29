package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HPASOption {
    /**
     * 应用类型
     */
    private String appType;

    /**
     * 应用性能等级
     */
    private String appPerformanceLevel;

    /**
     * 名称
     */
    private String name;

    /**
     * 描述
     */
    private String description;

    public HPASOption setAppType(String appType) {
        this.appType = appType;
        return this;
    }

    public String getAppType() {
        return this.appType;
    }

    public HPASOption setAppPerformanceLevel(String appPerformanceLevel) {
        this.appPerformanceLevel = appPerformanceLevel;
        return this;
    }

    public String getAppPerformanceLevel() {
        return this.appPerformanceLevel;
    }

    public HPASOption setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public HPASOption setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        return "HPASOption{" + "appType=" + appType + "\n" + "appPerformanceLevel=" + appPerformanceLevel + "\n" + "name=" + name + "\n" + "description=" + description + "\n"
                + "}";
    }

}