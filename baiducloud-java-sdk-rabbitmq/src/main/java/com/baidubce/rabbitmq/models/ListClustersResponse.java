package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListClustersResponse extends BaseBceResponse {

    /**
    * 本次请求传入的分页游标。请求中省略 `marker` 时不返回。
    */
    private String marker;

    /**
    * 是否还有下一页。为 `false` 时结束翻页。
    */
    private Boolean isTruncated;

    /**
    * 下一页的分页游标，仅在 `isTruncated` 为 `true` 时返回。
    */
    private String nextMarker;

    /**
    * 本次请求指定的每页数量上限，未指定时为 `1000`。
    */
    private Integer maxKeys;

    /**
    * 当前页的集群列表。没有匹配的集群时返回空数组。
    */
    private List<Cluster> clusters;

    public String getMarker() {
        return marker;
    }

    public ListClustersResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public ListClustersResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListClustersResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public ListClustersResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public List<Cluster> getClusters() {
        return clusters;
    }

    public ListClustersResponse setClusters(List<Cluster> clusters) {
        this.clusters = clusters;
        return this;
    }

    @Override
    public String toString() {
        return "ListClustersResponse{" + "marker=" + marker + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "maxKeys=" + maxKeys + "\n"
                + "clusters=" + clusters + "\n" + "}";
    }

}
