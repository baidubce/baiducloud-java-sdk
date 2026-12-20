package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetOperationsDetailRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

    /**
    * actionId
    */
    @JsonIgnore
    private String actionId;

    /**
    * operationId
    */
    @JsonIgnore
    private String operationId;

    public String getClusterId() {
        return clusterId;
    }

    public GetOperationsDetailRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getActionId() {
        return actionId;
    }

    public GetOperationsDetailRequest setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

    public String getOperationId() {
        return operationId;
    }

    public GetOperationsDetailRequest setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }

}
