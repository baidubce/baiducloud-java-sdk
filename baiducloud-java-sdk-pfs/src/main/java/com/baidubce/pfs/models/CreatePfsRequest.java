package com.baidubce.pfs.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreatePfsRequest extends BaseBceRequest {

    /**
    * 实例名称<br>• 长度为1~128个英文或中文字符。<br>• 必须以大小字母或中文开头。<br>• 可以包含数字、中文、半角冒号（:）、下划线（_）或者短划线（-）
    */
    private String name;

    /**
    * 可选类型包括：base、basic、baseX、plus、plus2、plusl2X、plusl3_p1
    */
    private String instanceType;

    /**
    * 购买文件系统存储容量大小，详情见容量限制表（单位GB）。plusl3_p1类型不用传（无起步要求，弹性扩缩容），其他类型必传。
    */
    private Integer capacity;

    /**
    * plusl3_p1类型所在可用区。plusl3_p1类型必传，其他类型不用传。
    */
    private String zone;

    /**
    * 子网短ID。plusl3_p1类型不用传，其他类型必传。
    */
    private String subnetId;

    /**
    * 实例描述
    */
    private String description;

    /**
    * 实例标签
    */
    private List<Tag> tags;

    /**
    * 资源所属资源分组 ID，格式通常为 RESG- 开头；不传或为空时使用默认分组
    */
    private String resourceGroupId;

    /**
    * 指定的后端 instance 版本号
    */
    private String versionNumber;

    /**
    * 创建实例时绑定的挂载服务配置列表
    */
    private List<MountTargetBindConfig> mountTargetBinds;

    public String getName() {
        return name;
    }

    public CreatePfsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getInstanceType() {
        return instanceType;
    }

    public CreatePfsRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public CreatePfsRequest setCapacity(Integer capacity) {
        this.capacity = capacity;
        return this;
    }

    public String getZone() {
        return zone;
    }

    public CreatePfsRequest setZone(String zone) {
        this.zone = zone;
        return this;
    }

    public String getSubnetId() {
        return subnetId;
    }

    public CreatePfsRequest setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreatePfsRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public CreatePfsRequest setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public String getResourceGroupId() {
        return resourceGroupId;
    }

    public CreatePfsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }

    public String getVersionNumber() {
        return versionNumber;
    }

    public CreatePfsRequest setVersionNumber(String versionNumber) {
        this.versionNumber = versionNumber;
        return this;
    }

    public List<MountTargetBindConfig> getMountTargetBinds() {
        return mountTargetBinds;
    }

    public CreatePfsRequest setMountTargetBinds(List<MountTargetBindConfig> mountTargetBinds) {
        this.mountTargetBinds = mountTargetBinds;
        return this;
    }

}
