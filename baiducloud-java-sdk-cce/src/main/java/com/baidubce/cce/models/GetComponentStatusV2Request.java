package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetComponentStatusV2Request extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * addons
    */
    @JsonIgnore
    private String addons;

    public String getClusterID() {
        return clusterID;
    }

    public GetComponentStatusV2Request setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getAddons() {
        return addons;
    }

    public GetComponentStatusV2Request setAddons(String addons) {
        this.addons = addons;
        return this;
    }

}
