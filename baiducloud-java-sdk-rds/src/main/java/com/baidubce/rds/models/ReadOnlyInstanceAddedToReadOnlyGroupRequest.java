package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReadOnlyInstanceAddedToReadOnlyGroupRequest extends BaseBceRequest {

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
    * 要加入的只读实例列表 其中readReplica字段： 1）appId String 只读实例ID 2）weight Int 权重
    */
    private List<AppList> readReplicaList;

    public String getSourceAppId() {
        return sourceAppId;
    }

    public ReadOnlyInstanceAddedToReadOnlyGroupRequest setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public String getRoGroupId() {
        return roGroupId;
    }

    public ReadOnlyInstanceAddedToReadOnlyGroupRequest setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

    public List<AppList> getReadReplicaList() {
        return readReplicaList;
    }

    public ReadOnlyInstanceAddedToReadOnlyGroupRequest setReadReplicaList(List<AppList> readReplicaList) {
        this.readReplicaList = readReplicaList;
        return this;
    }

}
