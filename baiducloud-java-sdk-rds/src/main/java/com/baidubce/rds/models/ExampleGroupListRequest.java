package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExampleGroupListRequest extends BaseBceRequest {

    /**
    * manner
    */
    @JsonIgnore
    private String manner;

    /**
    * order
    */
    @JsonIgnore
    private String order;

    /**
    * orderBy
    */
    @JsonIgnore
    private String orderBy;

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

    /**
    * filterMapStr
    */
    @JsonIgnore
    private String filterMapStr;

    /**
    * daysToExpiration
    */
    @JsonIgnore
    private String daysToExpiration;

    public String getManner() {
        return manner;
    }

    public ExampleGroupListRequest setManner(String manner) {
        this.manner = manner;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public ExampleGroupListRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public ExampleGroupListRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public ExampleGroupListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public ExampleGroupListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getFilterMapStr() {
        return filterMapStr;
    }

    public ExampleGroupListRequest setFilterMapStr(String filterMapStr) {
        this.filterMapStr = filterMapStr;
        return this;
    }

    public String getDaysToExpiration() {
        return daysToExpiration;
    }

    public ExampleGroupListRequest setDaysToExpiration(String daysToExpiration) {
        this.daysToExpiration = daysToExpiration;
        return this;
    }

}
