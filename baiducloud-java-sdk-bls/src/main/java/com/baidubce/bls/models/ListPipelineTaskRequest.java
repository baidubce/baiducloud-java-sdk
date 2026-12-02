package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListPipelineTaskRequest extends BaseBceRequest {

    /**
    * 按源端日志组精确匹配。源端未填日志组时按 `default` 参与匹配。不传表示不过滤
    */
    private String project;

    /**
    * 按任务名称模糊匹配，名称包含该字符串即命中。不传表示不过滤
    */
    private String pipelineNamePattern;

    /**
    * 按任务 ID 模糊匹配，ID 包含该字符串即命中。不传表示不过滤
    */
    private String pipelineIdPattern;

    /**
    * 按源端日志集名称模糊匹配，任一源端的日志集名称包含该字符串即命中。不传表示不过滤
    */
    private String logStoreNamePattern;

    /**
    * 按任务状态精确匹配，取值与响应中的 `state` 一致，为 `SCHEDULING`、`RUNNING`、`STOPPED`、`FINISHED`。不传表示不过滤。大小写敏感，传其他值时结果为空
    */
    private String state;

    /**
    * 排序方向，只允许 `asc`、`desc`。不传时为 `desc`
    */
    private String order;

    /**
    * 排序字段，只允许 `createdTime`、`updatedTime`、`name`。不传时为 `updatedTime`
    */
    private String orderBy;

    /**
    * 页码，从 1 开始。不传或小于等于 0 时为 1
    */
    private Integer pageNo;

    /**
    * 每页条数。不传或小于等于 0 时为 10。代码没有上限
    */
    private Integer pageSize;

    public String getProject() {
        return project;
    }

    public ListPipelineTaskRequest setProject(String project) {
        this.project = project;
        return this;
    }

    public String getPipelineNamePattern() {
        return pipelineNamePattern;
    }

    public ListPipelineTaskRequest setPipelineNamePattern(String pipelineNamePattern) {
        this.pipelineNamePattern = pipelineNamePattern;
        return this;
    }

    public String getPipelineIdPattern() {
        return pipelineIdPattern;
    }

    public ListPipelineTaskRequest setPipelineIdPattern(String pipelineIdPattern) {
        this.pipelineIdPattern = pipelineIdPattern;
        return this;
    }

    public String getLogStoreNamePattern() {
        return logStoreNamePattern;
    }

    public ListPipelineTaskRequest setLogStoreNamePattern(String logStoreNamePattern) {
        this.logStoreNamePattern = logStoreNamePattern;
        return this;
    }

    public String getState() {
        return state;
    }

    public ListPipelineTaskRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public ListPipelineTaskRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public ListPipelineTaskRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public ListPipelineTaskRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public ListPipelineTaskRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
