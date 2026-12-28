package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Skill {
    /**
     * Skill ID。
     */
    private String id;

    /**
     * Skill名称。
     */
    private String name;

    /**
     * Skill 描述，最多 1000 字节，更新时整体覆盖。
     */
    private String description;

    /**
     * skill来源。
     */
    private String source;

    /**
     * 创建时间，使用 UTC 时间。
     */
    private String createdTimestamp;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    /**
     * 被评估器挂载的数量。
     */
    private Integer refEvaluatorCount;

    public Skill setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public Skill setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Skill setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public Skill setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public Skill setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public Skill setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public Skill setRefEvaluatorCount(Integer refEvaluatorCount) {
        this.refEvaluatorCount = refEvaluatorCount;
        return this;
    }

    public Integer getRefEvaluatorCount() {
        return this.refEvaluatorCount;
    }

    @Override
    public String toString() {
        return "Skill{" + "id=" + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "source=" + source + "\n" + "createdTimestamp=" + createdTimestamp
                + "\n" + "updatedTimestamp=" + updatedTimestamp + "\n" + "refEvaluatorCount=" + refEvaluatorCount + "\n" + "}";
    }

}