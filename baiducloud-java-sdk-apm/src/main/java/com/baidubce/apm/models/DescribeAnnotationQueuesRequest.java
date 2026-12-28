package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueuesRequest extends BaseBceRequest {

    /**
    * 按队列 ID 精确筛选。
    */
    private String queueId;

    /**
    * 按队列名称部分匹配。省略或传空字符串时不限名称，与队列 ID、评分项筛选同时生效。
    */
    private String name;

    /**
    * 队列绑定任意一个所选评分项即命中。省略或传 [] 不限评分项。
    */
    private List<String> scoreConfigIds;

    /**
    * updatedTimestamp（默认，配置更新时间）、completedCount（已标注数）或 pendingCount（待标注数）。
    */
    private String orderBy;

    /**
    * asc 升序，desc 降序（默认）。同值按 queueId 升序，排序后分页。
    */
    private String order;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量，取值[1, 100]。
    */
    private Integer pageSize;

    public String getQueueId() {
        return queueId;
    }

    public DescribeAnnotationQueuesRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeAnnotationQueuesRequest setName(String name) {
        this.name = name;
        return this;
    }

    public List<String> getScoreConfigIds() {
        return scoreConfigIds;
    }

    public DescribeAnnotationQueuesRequest setScoreConfigIds(List<String> scoreConfigIds) {
        this.scoreConfigIds = scoreConfigIds;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeAnnotationQueuesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeAnnotationQueuesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeAnnotationQueuesRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeAnnotationQueuesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
