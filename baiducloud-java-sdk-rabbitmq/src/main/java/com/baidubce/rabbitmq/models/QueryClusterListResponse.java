package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryClusterListResponse extends BaseBceResponse {

    /**
    * 请求中传入的起始集群 ID。首次查询未传入时省略。
    */
    private String marker;

    /**
    * 是否还有下一页。`true` 表示有下一页，`false` 表示已到末页。
    */
    private Boolean isTruncated;

    /**
    * 下一页第一条记录的集群 ID。仅在 `isTruncated` 为 `true` 时返回。
    */
    private String nextMarker;

    /**
    * 本次查询的每页数量上限。当前页实际返回数量为 `clusters` 数组长度。
    */
    private Integer maxKeys;

    /**
    * 当前页的集群列表，每个元素的字段如下表所示。
    */
    private List<Object> clusters;

    public String getMarker() {
        return marker;
    }

    public QueryClusterListResponse setMarker(String marker) {
        this.marker = marker;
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

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public QueryClusterListResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public List<Object> getClusters() {
        return clusters;
    }

    public QueryClusterListResponse setClusters(List<Object> clusters) {
        this.clusters = clusters;
        return this;
    }

    @Override
    public String toString() {
        return "QueryClusterListResponse{" + "marker=" + marker + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "maxKeys=" + maxKeys + "\n"
                + "clusters=" + clusters + "\n" + "}";
    }

}
