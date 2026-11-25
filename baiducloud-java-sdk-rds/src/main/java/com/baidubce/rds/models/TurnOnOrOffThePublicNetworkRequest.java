package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TurnOnOrOffThePublicNetworkRequest extends BaseBceRequest {

    /**
    * sourceAppId
    */
    @JsonIgnore
    private String sourceAppId;

    /**
    * roGroupId
    */
    @JsonIgnore
    private String roGroupId;

    /**
    * 是否开启状态，true：开启，false：关闭
    */
    private Boolean publiclyAccessible;

    public String getSourceAppId() {
        return sourceAppId;
    }

    public TurnOnOrOffThePublicNetworkRequest setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public String getRoGroupId() {
        return roGroupId;
    }

    public TurnOnOrOffThePublicNetworkRequest setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

    public Boolean getPubliclyAccessible() {
        return publiclyAccessible;
    }

    public TurnOnOrOffThePublicNetworkRequest setPubliclyAccessible(Boolean publiclyAccessible) {
        this.publiclyAccessible = publiclyAccessible;
        return this;
    }

}
