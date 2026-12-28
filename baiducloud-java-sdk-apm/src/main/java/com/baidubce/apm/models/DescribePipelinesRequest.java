package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribePipelinesRequest extends BaseBceRequest {

    /**
    * 按任务名称模糊筛选。
    */
    private String name;

    /**
    * 按目标数据集名称筛选。
    */
    private String datasetName;

    /**
    * 按执行模式筛选，可选项为 CONTINUOUS - 持续执行 BACKFILL - 历史回溯。
    */
    private String mode;

    /**
    * 按执行状态筛选，可选项为 RUNNING - 运行中 PAUSED - 暂停 SUCCESS - 已完成 FAILED - 失败 TERMINATED - 终止。
    */
    private String state;

    /**
    * 排序字段，可选项为 createdTimestamp - 创建时间（默认） updatedTimestamp - 更新时间。
    */
    private String orderBy;

    /**
    * 排序方向，可选项为 asc - 升序 desc - 降序（默认）。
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

    public String getName() {
        return name;
    }

    public DescribePipelinesRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public DescribePipelinesRequest setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }

    public String getMode() {
        return mode;
    }

    public DescribePipelinesRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribePipelinesRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribePipelinesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribePipelinesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribePipelinesRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribePipelinesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
