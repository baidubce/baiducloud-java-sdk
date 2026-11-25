package com.baidubce.rds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupMember {
    /**
     * 实例Id
     */
    private String instanceId;

    /**
     * 短实例Id
     */
    private String instanceIdShort;

    /**
     * 地域
     */
    private String region;

    /**
     * 可用区
     */
    private String azone;

    /**
     * 实例状态
     */
    private String status;

    /**
     * 锁定模式
     */
    private String lockMode;

    /**
     * 实例名称
     */
    private String name;

    public GroupMember setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public GroupMember setInstanceIdShort(String instanceIdShort) {
        this.instanceIdShort = instanceIdShort;
        return this;
    }

    public String getInstanceIdShort() {
        return this.instanceIdShort;
    }

    public GroupMember setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public GroupMember setAzone(String azone) {
        this.azone = azone;
        return this;
    }

    public String getAzone() {
        return this.azone;
    }

    public GroupMember setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public GroupMember setLockMode(String lockMode) {
        this.lockMode = lockMode;
        return this;
    }

    public String getLockMode() {
        return this.lockMode;
    }

    public GroupMember setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "GroupMember{" + "instanceId=" + instanceId + "\n" + "instanceIdShort=" + instanceIdShort + "\n" + "region=" + region + "\n" + "azone=" + azone + "\n" + "status="
                + status + "\n" + "lockMode=" + lockMode + "\n" + "name=" + name + "\n" + "}";
    }

}