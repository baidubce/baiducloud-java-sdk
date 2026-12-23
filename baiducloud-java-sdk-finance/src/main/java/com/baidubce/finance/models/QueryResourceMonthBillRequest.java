package com.baidubce.finance.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryResourceMonthBillRequest extends BaseBceRequest {

    /**
    * month
    */
    @JsonIgnore
    private String month;

    /**
    * beginTime
    */
    @JsonIgnore
    private String beginTime;

    /**
    * endTime
    */
    @JsonIgnore
    private String endTime;

    /**
    * granularity
    */
    @JsonIgnore
    private String granularity;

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
    * queryAccountId
    */
    @JsonIgnore
    private String queryAccountId;

    /**
    * showControversial
    */
    @JsonIgnore
    private Boolean showControversial;

    /**
    * displaySystemUnit
    */
    @JsonIgnore
    private String displaySystemUnit;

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

    public QueryResourceMonthBillRequest setMonth(String month) {
        this.month = month;
        return this;
    }

    public String getBeginTime() {
        return beginTime;
    }

    public QueryResourceMonthBillRequest setBeginTime(String beginTime) {
        this.beginTime = beginTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public QueryResourceMonthBillRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getGranularity() {
        return granularity;
    }

    public QueryResourceMonthBillRequest setGranularity(String granularity) {
        this.granularity = granularity;
        return this;
    }

    public String getProductType() {
        return productType;
    }

    public QueryResourceMonthBillRequest setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getServiceType() {
        return serviceType;
    }

    public QueryResourceMonthBillRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public QueryResourceMonthBillRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getQueryAccountId() {
        return queryAccountId;
    }

    public QueryResourceMonthBillRequest setQueryAccountId(String queryAccountId) {
        this.queryAccountId = queryAccountId;
        return this;
    }

    public Boolean getShowControversial() {
        return showControversial;
    }

    public QueryResourceMonthBillRequest setShowControversial(Boolean showControversial) {
        this.showControversial = showControversial;
        return this;
    }

    public String getDisplaySystemUnit() {
        return displaySystemUnit;
    }

    public QueryResourceMonthBillRequest setDisplaySystemUnit(String displaySystemUnit) {
        this.displaySystemUnit = displaySystemUnit;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryResourceMonthBillRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryResourceMonthBillRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
