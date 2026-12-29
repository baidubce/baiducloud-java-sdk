package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateClusterDiskEncrypRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * configureKMSEncryption
    */
    private ConfigureKMSEncryption configureKMSEncryption;

    public String getClusterID() {
        return clusterID;
    }

    public UpdateClusterDiskEncrypRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public ConfigureKMSEncryption getConfigureKMSEncryption() {
        return configureKMSEncryption;
    }

    public UpdateClusterDiskEncrypRequest setConfigureKMSEncryption(ConfigureKMSEncryption configureKMSEncryption) {
        this.configureKMSEncryption = configureKMSEncryption;
        return this;
    }

}
