package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReadOnlyInstanceLeavesReadOnlyGroupRequest extends BaseBceRequest {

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
    * 要离开的只读实例ID列表 ,多个逗号分隔
    */
    private List<String> readReplicaList;

    public String getSourceAppId() {
        return sourceAppId;
    }

    public ReadOnlyInstanceLeavesReadOnlyGroupRequest setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public String getRoGroupId() {
        return roGroupId;
    }

    public ReadOnlyInstanceLeavesReadOnlyGroupRequest setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

    public List<String> getReadReplicaList() {
        return readReplicaList;
    }

    public ReadOnlyInstanceLeavesReadOnlyGroupRequest setReadReplicaList(List<String> readReplicaList) {
        this.readReplicaList = readReplicaList;
        return this;
    }

}
