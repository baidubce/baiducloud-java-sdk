package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteAnalysisPathRequest extends BaseBceRequest {

    /**
    * pathId
    */
    @JsonIgnore
    private String pathId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    public String getPathId() {
        return pathId;
    }

    public DeleteAnalysisPathRequest setPathId(String pathId) {
        this.pathId = pathId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public DeleteAnalysisPathRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

}
