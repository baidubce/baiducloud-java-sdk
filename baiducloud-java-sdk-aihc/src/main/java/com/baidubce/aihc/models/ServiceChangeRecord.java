package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceChangeRecord {
    /**
     * 变更ID
     */
    private String changeId;

    /**
     * 前一条变更记录
     */
    private String prev;

    /**
     * 变更类型，1:创建 2:更新 3:扩缩容 4:流量接入变更
     */
    private Integer changeType;

    /**
     * 变更描述
     */
    private String description;

    /**
     * 操作人
     */
    private String creator;

    /**
     * 变更创建时间
     */
    private Integer createdAt;

    public ServiceChangeRecord setChangeId(String changeId) {
        this.changeId = changeId;
        return this;
    }

    public String getChangeId() {
        return this.changeId;
    }

    public ServiceChangeRecord setPrev(String prev) {
        this.prev = prev;
        return this;
    }

    public String getPrev() {
        return this.prev;
    }

    public ServiceChangeRecord setChangeType(Integer changeType) {
        this.changeType = changeType;
        return this;
    }

    public Integer getChangeType() {
        return this.changeType;
    }

    public ServiceChangeRecord setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ServiceChangeRecord setCreator(String creator) {
        this.creator = creator;
        return this;
    }

    public String getCreator() {
        return this.creator;
    }

    public ServiceChangeRecord setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    @Override
    public String toString() {
        return "ServiceChangeRecord{" + "changeId=" + changeId + "\n" + "prev=" + prev + "\n" + "changeType=" + changeType + "\n" + "description=" + description + "\n"
                + "creator=" + creator + "\n" + "createdAt=" + createdAt + "\n" + "}";
    }

}