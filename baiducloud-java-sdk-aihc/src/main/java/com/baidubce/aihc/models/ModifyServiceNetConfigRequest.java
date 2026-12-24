package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModifyServiceNetConfigRequest extends BaseBceRequest {

    /**
    * serviceId
    */
    @JsonIgnore
    private String serviceId;

    /**
    * publicAccess
    */
    @JsonIgnore
    private Boolean publicAccess;

    /**
    * eip
    */
    @JsonIgnore
    private String eip;

    public String getServiceId() {
        return serviceId;
    }

    public ModifyServiceNetConfigRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public Boolean getPublicAccess() {
        return publicAccess;
    }

    public ModifyServiceNetConfigRequest setPublicAccess(Boolean publicAccess) {
        this.publicAccess = publicAccess;
        return this;
    }

    public String getEip() {
        return eip;
    }

    public ModifyServiceNetConfigRequest setEip(String eip) {
        this.eip = eip;
        return this;
    }

}
