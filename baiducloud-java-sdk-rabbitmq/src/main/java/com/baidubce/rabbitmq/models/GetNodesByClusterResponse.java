package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetNodesByClusterResponse extends BaseBceResponse {

    /**
    * 本页起始节点 ID。首个请求省略 `marker` 时，此字段不返回。
    */
    private String marker;

    /**
    * 是否还有下一页。
    */
    private Boolean isTruncated;

    /**
    * 下一页第一条记录的节点 ID，仅在 `isTruncated` 为 `true` 时返回。
    */
    private String nextMarker;

    /**
    * 本次请求的每页数量上限。
    */
    private Integer maxKeys;

    /**
    * 当前页的节点列表。没有匹配的记录时返回空数组。
    */
    private List<Object> nodes;

    public String getMarker() {
        return marker;
    }

    public GetNodesByClusterResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public GetNodesByClusterResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public GetNodesByClusterResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public GetNodesByClusterResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public List<Object> getNodes() {
        return nodes;
    }

    public GetNodesByClusterResponse setNodes(List<Object> nodes) {
        this.nodes = nodes;
        return this;
    }

    @Override
    public String toString() {
        return "GetNodesByClusterResponse{" + "marker=" + marker + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "maxKeys=" + maxKeys + "\n"
                + "nodes=" + nodes + "\n" + "}";
    }

}
