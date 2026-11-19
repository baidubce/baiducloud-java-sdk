package com.baidubce.pfs.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AvailableMountServiceInfo {
    /**
     * 挂载服务 ID
     */
    private String mountTargetId;

    /**
     * 挂载服务名称
     */
    private String name;

    /**
     * 挂载服务状态
     */
    private Integer state;

    /**
     * 挂载服务所在子网 ID
     */
    private String subnetId;

    /**
     * 挂载服务版本号
     */
    private String versionNumber;

    /**
     * 挂载服务所在 VPC ID
     */
    private String vpcId;

    /**
     * 挂载服务所在可用区
     */
    private String zoneName;

    /**
     * 挂载服务已有的绑定关系列表
     */
    private List<MountTargetBindInfoItem> mountTargetBindList;

    public AvailableMountServiceInfo setMountTargetId(String mountTargetId) {
        this.mountTargetId = mountTargetId;
        return this;
    }

    public String getMountTargetId() {
        return this.mountTargetId;
    }

    public AvailableMountServiceInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public AvailableMountServiceInfo setState(Integer state) {
        this.state = state;
        return this;
    }

    public Integer getState() {
        return this.state;
    }

    public AvailableMountServiceInfo setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public AvailableMountServiceInfo setVersionNumber(String versionNumber) {
        this.versionNumber = versionNumber;
        return this;
    }

    public String getVersionNumber() {
        return this.versionNumber;
    }

    public AvailableMountServiceInfo setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public AvailableMountServiceInfo setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }

    public String getZoneName() {
        return this.zoneName;
    }

    public AvailableMountServiceInfo setMountTargetBindList(List<MountTargetBindInfoItem> mountTargetBindList) {
        this.mountTargetBindList = mountTargetBindList;
        return this;
    }

    public List<MountTargetBindInfoItem> getMountTargetBindList() {
        return this.mountTargetBindList;
    }

    @Override
    public String toString() {
        return "AvailableMountServiceInfo{" + "mountTargetId=" + mountTargetId + "\n" + "name=" + name + "\n" + "state=" + state + "\n" + "subnetId=" + subnetId + "\n"
                + "versionNumber=" + versionNumber + "\n" + "vpcId=" + vpcId + "\n" + "zoneName=" + zoneName + "\n" + "mountTargetBindList=" + mountTargetBindList + "\n" + "}";
    }

}