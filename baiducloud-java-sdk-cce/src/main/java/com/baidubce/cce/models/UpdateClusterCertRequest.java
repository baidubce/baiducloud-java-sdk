package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateClusterCertRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * configureAPIServerCertSAN
    */
    private ConfigureAPIServerCertSAN configureAPIServerCertSAN;

    public String getClusterID() {
        return clusterID;
    }

    public UpdateClusterCertRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public ConfigureAPIServerCertSAN getConfigureAPIServerCertSAN() {
        return configureAPIServerCertSAN;
    }

    public UpdateClusterCertRequest setConfigureAPIServerCertSAN(ConfigureAPIServerCertSAN configureAPIServerCertSAN) {
        this.configureAPIServerCertSAN = configureAPIServerCertSAN;
        return this;
    }

}
