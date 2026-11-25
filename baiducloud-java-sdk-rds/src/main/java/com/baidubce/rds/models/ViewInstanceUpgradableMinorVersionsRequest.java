package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ViewInstanceUpgradableMinorVersionsRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * locale
    */
    @JsonIgnore
    private String locale;

    public String getInstanceId() {
        return instanceId;
    }

    public ViewInstanceUpgradableMinorVersionsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getLocale() {
        return locale;
    }

    public ViewInstanceUpgradableMinorVersionsRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }

}
