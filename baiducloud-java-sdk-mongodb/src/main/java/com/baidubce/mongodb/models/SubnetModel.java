package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubnetModel {
    /**
     * 
     */
    private String zoneName;

    /**
     * 
     */
    private String subnetId;

    public SubnetModel setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }

    public String getZoneName() {
        return this.zoneName;
    }

    public SubnetModel setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    @Override
    public String toString() {
        return "SubnetModel{" + "zoneName=" + zoneName + "\n" + "subnetId=" + subnetId + "\n" + "}";
    }

}