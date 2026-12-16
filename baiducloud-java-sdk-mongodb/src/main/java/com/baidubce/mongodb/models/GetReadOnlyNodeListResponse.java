package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetReadOnlyNodeListResponse extends BaseBceResponse {

    /**
    * 组件列表
    */
    private List<Object> readOnlyList;

    /**
    * 组件ID，即副本集的replicaSet
    */
    @JsonProperty("+compId")
    private String plusCompId;

    /**
    * 指定组件的节点列表
    */
    @JsonProperty("+nodeIds")
    private List<String> plusNodeIds;

    public List<Object> getReadOnlyList() {
        return readOnlyList;
    }

    public GetReadOnlyNodeListResponse setReadOnlyList(List<Object> readOnlyList) {
        this.readOnlyList = readOnlyList;
        return this;
    }

    public String getPlusCompId() {
        return plusCompId;
    }

    public GetReadOnlyNodeListResponse setPlusCompId(String plusCompId) {
        this.plusCompId = plusCompId;
        return this;
    }

    public List<String> getPlusNodeIds() {
        return plusNodeIds;
    }

    public GetReadOnlyNodeListResponse setPlusNodeIds(List<String> plusNodeIds) {
        this.plusNodeIds = plusNodeIds;
        return this;
    }

    @Override
    public String toString() {
        return "GetReadOnlyNodeListResponse{" + "readOnlyList=" + readOnlyList + "\n" + "plusCompId=" + plusCompId + "\n" + "plusNodeIds=" + plusNodeIds + "\n" + "}";
    }

}
