package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTaskDetailRequest extends BaseBceRequest {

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

    public String getClusterId() {
        return clusterId;
    }

    public QueryTaskDetailRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getActionId() {
        return actionId;
    }

    public QueryTaskDetailRequest setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

}
