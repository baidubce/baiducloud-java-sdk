package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstallAddonRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * 要安装的组件名称
    */
    private String name;

    /**
    * 组件安装参数。每个组件需要的参数不同，请参照【附录】部分。部分组件不需要设置安装参数
    */
    private String params;

    /**
    * 要指定安装的组件版本。通常不需要设置该参数
    */
    private String version;

    public String getClusterID() {
        return clusterID;
    }

    public InstallAddonRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getName() {
        return name;
    }

    public InstallAddonRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getParams() {
        return params;
    }

    public InstallAddonRequest setParams(String params) {
        this.params = params;
        return this;
    }

    public String getVersion() {
        return version;
    }

    public InstallAddonRequest setVersion(String version) {
        this.version = version;
        return this;
    }

}
