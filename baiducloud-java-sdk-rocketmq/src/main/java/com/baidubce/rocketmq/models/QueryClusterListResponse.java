package com.baidubce.rocketmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryClusterListResponse extends BaseBceResponse {

    /**
    * 批量获取列表的查询起始位置，由系统生成。
    */
    private String marker;

    /**
    * 每页包含的最大数量，最大数量通常不超过 1000，缺省值为 1000。
    */
    private String maxKeys;

    /**
    * `true` 表示后面还有数据，`false` 表示已经是最后一页。
    */
    private Boolean isTruncated;

    /**
    * 下一页请求所需传递的 `marker` 值；当 `isTruncated` 为 `false` 时，该值为 `null`。
    */
    private String nextMarker;

    /**
    * 请求 ID。
    */
    private String requestId;

    /**
    * 集群列表。
    */
    private List<Cluster> clusters;

    public String getMarker() {
        return marker;
    }

    public QueryClusterListResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public String getMaxKeys() {
        return maxKeys;
    }

    public QueryClusterListResponse setMaxKeys(String maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public QueryClusterListResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public QueryClusterListResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public QueryClusterListResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<Cluster> getClusters() {
        return clusters;
    }

    public QueryClusterListResponse setClusters(List<Cluster> clusters) {
        this.clusters = clusters;
        return this;
    }

    @Override
    public String toString() {
        return "QueryClusterListResponse{" + "marker=" + marker + "\n" + "maxKeys=" + maxKeys + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n"
                + "requestId=" + requestId + "\n" + "clusters=" + clusters + "\n" + "}";
    }

}
