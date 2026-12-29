package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateClusterDeleteProtecRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * 是否打开或关闭集群删除保护，true 为打开，false 为关闭
    */
    private Boolean forbidDelete;

    public String getClusterID() {
        return clusterID;
    }

    public UpdateClusterDeleteProtecRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public Boolean getForbidDelete() {
        return forbidDelete;
    }

    public UpdateClusterDeleteProtecRequest setForbidDelete(Boolean forbidDelete) {
        this.forbidDelete = forbidDelete;
        return this;
    }

}
