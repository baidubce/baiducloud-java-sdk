package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClusterPage {
    /**
     * 集群模糊查询字段，可选 [ clusterName, clusterID ]
     */
    private String keywordType;

    /**
     * 查询关键词
     */
    private String keyword;

    /**
     * 集群查询排序字段，可选 [ clusterName, clusterID, createdAt ]
     */
    private String orderBy;

    /**
     * 排序方式，可选 [ ASC, DESC ]
     */
    private String order;

    /**
     * 页码
     */
    private Integer pageNo;

    /**
     * 单页结果数
     */
    private Integer pageSize;

    /**
     * 集群总数量
     */
    private Integer totalCount;

    /**
     * 查询到的集群列表
     */
    private List<Cluster> clusterList;

    public ClusterPage setKeywordType(String keywordType) {
        this.keywordType = keywordType;
        return this;
    }

    public String getKeywordType() {
        return this.keywordType;
    }

    public ClusterPage setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public ClusterPage setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrderBy() {
        return this.orderBy;
    }

    public ClusterPage setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getOrder() {
        return this.order;
    }

    public ClusterPage setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageNo() {
        return this.pageNo;
    }

    public ClusterPage setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public ClusterPage setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ClusterPage setClusterList(List<Cluster> clusterList) {
        this.clusterList = clusterList;
        return this;
    }

    public List<Cluster> getClusterList() {
        return this.clusterList;
    }

    @Override
    public String toString() {
        return "ClusterPage{" + "keywordType=" + keywordType + "\n" + "keyword=" + keyword + "\n" + "orderBy=" + orderBy + "\n" + "order=" + order + "\n" + "pageNo=" + pageNo
                + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "clusterList=" + clusterList + "\n" + "}";
    }

}