package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAdminKubeconfigRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * type
    */
    @JsonIgnore
    private String type;

    public String getClusterID() {
        return clusterID;
    }

    public GetAdminKubeconfigRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getType() {
        return type;
    }

    public GetAdminKubeconfigRequest setType(String type) {
        this.type = type;
        return this;
    }

}
