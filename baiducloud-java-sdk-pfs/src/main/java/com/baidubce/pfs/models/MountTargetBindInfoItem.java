package com.baidubce.pfs.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MountTargetBindInfoItem {
    /**
     * 绑定关系 ID
     */
    private String mountTargetBindId;

    /**
     * 挂载服务 ID
     */
    private String mountTargetId;

    /**
     * 挂载服务名称
     */
    private String mountTargetName;

    /**
     * 绑定的实例 ID
     */
    private String instanceId;

    /**
     * 绑定的实例名称
     */
    private String instanceName;

    /**
     * 地域
     */
    private String region;

    /**
     * 可用区
     */
    private String zone;

    /**
     * 挂载路径
     */
    private String localMountPath;

    /**
     * 绑定时间
     */
    private String bindTime;

    /**
     * 绑定状态
     */
    private Integer state;

    /**
     * 是否为主实例
     */
    private Boolean isPrimaryInstance;

    public MountTargetBindInfoItem setMountTargetBindId(String mountTargetBindId) {
        this.mountTargetBindId = mountTargetBindId;
        return this;
    }

    public String getMountTargetBindId() {
        return this.mountTargetBindId;
    }

    public MountTargetBindInfoItem setMountTargetId(String mountTargetId) {
        this.mountTargetId = mountTargetId;
        return this;
    }

    public String getMountTargetId() {
        return this.mountTargetId;
    }

    public MountTargetBindInfoItem setMountTargetName(String mountTargetName) {
        this.mountTargetName = mountTargetName;
        return this;
    }

    public String getMountTargetName() {
        return this.mountTargetName;
    }

    public MountTargetBindInfoItem setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public MountTargetBindInfoItem setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public MountTargetBindInfoItem setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public MountTargetBindInfoItem setZone(String zone) {
        this.zone = zone;
        return this;
    }

    public String getZone() {
        return this.zone;
    }

    public MountTargetBindInfoItem setLocalMountPath(String localMountPath) {
        this.localMountPath = localMountPath;
        return this;
    }

    public String getLocalMountPath() {
        return this.localMountPath;
    }

    public MountTargetBindInfoItem setBindTime(String bindTime) {
        this.bindTime = bindTime;
        return this;
    }

    public String getBindTime() {
        return this.bindTime;
    }

    public MountTargetBindInfoItem setState(Integer state) {
        this.state = state;
        return this;
    }

    public Integer getState() {
        return this.state;
    }

    public MountTargetBindInfoItem setIsPrimaryInstance(Boolean isPrimaryInstance) {
        this.isPrimaryInstance = isPrimaryInstance;
        return this;
    }

    public Boolean getIsPrimaryInstance() {
        return this.isPrimaryInstance;
    }

    @Override
    public String toString() {
        return "MountTargetBindInfoItem{" + "mountTargetBindId=" + mountTargetBindId + "\n" + "mountTargetId=" + mountTargetId + "\n" + "mountTargetName=" + mountTargetName + "\n"
                + "instanceId=" + instanceId + "\n" + "instanceName=" + instanceName + "\n" + "region=" + region + "\n" + "zone=" + zone + "\n" + "localMountPath="
                + localMountPath + "\n" + "bindTime=" + bindTime + "\n" + "state=" + state + "\n" + "isPrimaryInstance=" + isPrimaryInstance + "\n" + "}";
    }

}