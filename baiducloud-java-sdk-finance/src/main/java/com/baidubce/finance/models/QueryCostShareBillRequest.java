package com.baidubce.finance.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryCostShareBillRequest extends BaseBceRequest {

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
    * showDeductPrice
    */
    @JsonIgnore
    private Boolean showDeductPrice;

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

    public QueryCostShareBillRequest setMonth(String month) {
        this.month = month;
        return this;
    }

    public String getStartDay() {
        return startDay;
    }

    public QueryCostShareBillRequest setStartDay(String startDay) {
        this.startDay = startDay;
        return this;
    }

    public String getEndDay() {
        return endDay;
    }

    public QueryCostShareBillRequest setEndDay(String endDay) {
        this.endDay = endDay;
        return this;
    }

    public String getQueryAccountId() {
        return queryAccountId;
    }

    public QueryCostShareBillRequest setQueryAccountId(String queryAccountId) {
        this.queryAccountId = queryAccountId;
        return this;
    }

    public String getProductType() {
        return productType;
    }

    public QueryCostShareBillRequest setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getServiceType() {
        return serviceType;
    }

    public QueryCostShareBillRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public Boolean getShowDeductPrice() {
        return showDeductPrice;
    }

    public QueryCostShareBillRequest setShowDeductPrice(Boolean showDeductPrice) {
        this.showDeductPrice = showDeductPrice;
        return this;
    }

    public Boolean getShowControversial() {
        return showControversial;
    }

    public QueryCostShareBillRequest setShowControversial(Boolean showControversial) {
        this.showControversial = showControversial;
        return this;
    }

    public String getDisplaySystemUnit() {
        return displaySystemUnit;
    }

    public QueryCostShareBillRequest setDisplaySystemUnit(String displaySystemUnit) {
        this.displaySystemUnit = displaySystemUnit;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryCostShareBillRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryCostShareBillRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
