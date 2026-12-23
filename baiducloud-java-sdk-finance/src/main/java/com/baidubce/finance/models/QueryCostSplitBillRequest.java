package com.baidubce.finance.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryCostSplitBillRequest extends BaseBceRequest {

    /**
    * month
    */
    @JsonIgnore
    private String month;

    /**
    * startDay
    */
    @JsonIgnore
    private String startDay;

    /**
    * endDay
    */
    @JsonIgnore
    private String endDay;

    /**
    * queryAccountId
    */
    @JsonIgnore
    private String queryAccountId;

    /**
    * productType
    */
    @JsonIgnore
    private String productType;

    /**
    * serviceType
    */
    @JsonIgnore
    private String serviceType;

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * pageNo
    */
    @JsonIgnore
    private Integer pageNo;

    /**
    * pageSize
    */
    @JsonIgnore
    private Integer pageSize;

    public String getMonth() {
        return month;
    }

    public QueryCostSplitBillRequest setMonth(String month) {
        this.month = month;
        return this;
    }

    public String getStartDay() {
        return startDay;
    }

    public QueryCostSplitBillRequest setStartDay(String startDay) {
        this.startDay = startDay;
        return this;
    }

    public String getEndDay() {
        return endDay;
    }

    public QueryCostSplitBillRequest setEndDay(String endDay) {
        this.endDay = endDay;
        return this;
    }

    public String getQueryAccountId() {
        return queryAccountId;
    }

    public QueryCostSplitBillRequest setQueryAccountId(String queryAccountId) {
        this.queryAccountId = queryAccountId;
        return this;
    }

    public String getProductType() {
        return productType;
    }

    public QueryCostSplitBillRequest setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getServiceType() {
        return serviceType;
    }

    public QueryCostSplitBillRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public QueryCostSplitBillRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryCostSplitBillRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryCostSplitBillRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
