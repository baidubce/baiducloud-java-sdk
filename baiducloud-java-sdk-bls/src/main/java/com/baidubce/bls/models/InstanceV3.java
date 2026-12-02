package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceV3 {
    /**
     * 主机 ID
     */
    private String instanceID;

    public InstanceV3 setInstanceID(String instanceID) {
        this.instanceID = instanceID;
        return this;
    }

    public String getInstanceID() {
        return this.instanceID;
    }

    @Override
    public String toString() {
        return "InstanceV3{" + "instanceID=" + instanceID + "\n" + "}";
    }

}