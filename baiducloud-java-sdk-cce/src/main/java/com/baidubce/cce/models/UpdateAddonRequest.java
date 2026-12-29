package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAddonRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * 要更新的组件名称
    */
    private String name;

    /**
    * 要更新的组件实例名称。仅在允许多实例部署的组件中，用于指定要更新的组件实例。通常不会使用到该字段
    */
    private String instanceName;

    /**
    * 要更新的部署参数
    */
    private String params;

    public String getClusterID() {
        return clusterID;
    }

    public UpdateAddonRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateAddonRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public UpdateAddonRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getParams() {
        return params;
    }

    public UpdateAddonRequest setParams(String params) {
        this.params = params;
        return this;
    }

}
