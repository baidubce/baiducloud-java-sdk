package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestartTheShardInstanceComponentRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * nodeId
    */
    @JsonIgnore
    private String nodeId;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public RestartTheShardInstanceComponentRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getNodeId() {
        return nodeId;
    }

    public RestartTheShardInstanceComponentRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

}
