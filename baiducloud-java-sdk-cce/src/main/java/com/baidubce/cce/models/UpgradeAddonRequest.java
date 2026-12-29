package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpgradeAddonRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * 要升级的组件名称
    */
    private String name;

    /**
    * 升级的目标版本。通常不会使用到该字段，目标版本由后台自动决定
    */
    private String targetVersion;

    /**
    * 要升级的组件实例名称。仅在允许多实例部署的组件中，用于指定要升级的组件实例。通常不会使用到该字段
    */
    private String instanceName;

    /**
    * 要在升级时同时更新的参数。通常不会使用到该字段
    */
    private String params;

    public String getClusterID() {
        return clusterID;
    }

    public UpgradeAddonRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpgradeAddonRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getTargetVersion() {
        return targetVersion;
    }

    public UpgradeAddonRequest setTargetVersion(String targetVersion) {
        this.targetVersion = targetVersion;
        return this;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public UpgradeAddonRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getParams() {
        return params;
    }

    public UpgradeAddonRequest setParams(String params) {
        this.params = params;
        return this;
    }

}
