package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UnInstallAddonRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * 要卸载的组件名称
    */
    private String name;

    /**
    * 要卸载的组件实例名称。仅在允许多实例部署的组件中，用于指定要卸载的组件实例。通常不会使用到该字段
    */
    private String instanceName;

    public String getClusterID() {
        return clusterID;
    }

    public UnInstallAddonRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getName() {
        return name;
    }

    public UnInstallAddonRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public UnInstallAddonRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

}
