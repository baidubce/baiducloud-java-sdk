package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateMirrorSessionResponse extends BaseBceResponse {

    /**
    * 流量镜像会话实例ID
    */
    private String trafficMirrorSessionId;

    public String getTrafficMirrorSessionId() {
        return trafficMirrorSessionId;
    }

    public CreateMirrorSessionResponse setTrafficMirrorSessionId(String trafficMirrorSessionId) {
        this.trafficMirrorSessionId = trafficMirrorSessionId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateMirrorSessionResponse{" + "trafficMirrorSessionId=" + trafficMirrorSessionId + "\n" + "}";
    }

}
