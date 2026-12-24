package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FlowListItem {
    /**
     * 工作流创建时间，ISO-8601 格式
     */
    private String createdTime;

    /**
     * 工作流定义 YAML 字符串
     */
    private String definition;

    /**
     * 工作流描述
     */
    private String description;

    /**
     * 最后修改时间，ISO-8601 格式
     */
    private String lastModifiedTime;

    /**
     * 工作流名称
     */
    private String name;

    /**
     * 工作流类型，当前为 FDL
     */
    private String type;

    public FlowListItem setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedTime() {
        return this.createdTime;
    }

    public FlowListItem setDefinition(String definition) {
        this.definition = definition;
        return this;
    }

    public String getDefinition() {
        return this.definition;
    }

    public FlowListItem setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public FlowListItem setLastModifiedTime(String lastModifiedTime) {
        this.lastModifiedTime = lastModifiedTime;
        return this;
    }

    public String getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public FlowListItem setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public FlowListItem setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    @Override
    public String toString() {
        return "FlowListItem{" + "createdTime=" + createdTime + "\n" + "definition=" + definition + "\n" + "description=" + description + "\n" + "lastModifiedTime="
                + lastModifiedTime + "\n" + "name=" + name + "\n" + "type=" + type + "\n" + "}";
    }

}