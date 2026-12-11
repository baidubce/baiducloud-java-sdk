package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteTrafficImageSessionRequest extends BaseBceRequest {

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

    public String getTrafficMirrorSessionId() {
        return trafficMirrorSessionId;
    }

    public DeleteTrafficImageSessionRequest setTrafficMirrorSessionId(String trafficMirrorSessionId) {
        this.trafficMirrorSessionId = trafficMirrorSessionId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public DeleteTrafficImageSessionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

}
