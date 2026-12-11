package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StartMirrorSessionRequest extends BaseBceRequest {

    /**
    * trafficMirrorSessionId
    */
    @JsonIgnore
    private String trafficMirrorSessionId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * action
    */
    @JsonIgnore
    private String action;

    public String getTrafficMirrorSessionId() {
        return trafficMirrorSessionId;
    }

    public StartMirrorSessionRequest setTrafficMirrorSessionId(String trafficMirrorSessionId) {
        this.trafficMirrorSessionId = trafficMirrorSessionId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public StartMirrorSessionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getAction() {
        return action;
    }

    public StartMirrorSessionRequest setAction(String action) {
        this.action = action;
        return this;
    }

}
