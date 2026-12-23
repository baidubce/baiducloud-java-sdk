package com.baidubce.finance.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryMonthlyProductBillRequest extends BaseBceRequest {

    /**
    * billMonth
    */
    @JsonIgnore
    private String billMonth;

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
    * serviceType
    */
    @JsonIgnore
    private String serviceType;

    /**
    * productType
    */
    @JsonIgnore
    private String productType;

    /**
    * queryAccountId
    */
    @JsonIgnore
    private String queryAccountId;

    public String getBillMonth() {
        return billMonth;
    }

    public QueryMonthlyProductBillRequest setBillMonth(String billMonth) {
        this.billMonth = billMonth;
        return this;
    }

    public String getStartDay() {
        return startDay;
    }

    public QueryMonthlyProductBillRequest setStartDay(String startDay) {
        this.startDay = startDay;
        return this;
    }

    public String getEndDay() {
        return endDay;
    }

    public QueryMonthlyProductBillRequest setEndDay(String endDay) {
        this.endDay = endDay;
        return this;
    }

    public String getServiceType() {
        return serviceType;
    }

    public QueryMonthlyProductBillRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getProductType() {
        return productType;
    }

    public QueryMonthlyProductBillRequest setProductType(String productType) {
        this.productType = productType;
        return this;
    }

    public String getQueryAccountId() {
        return queryAccountId;
    }

    public QueryMonthlyProductBillRequest setQueryAccountId(String queryAccountId) {
        this.queryAccountId = queryAccountId;
        return this;
    }

}
