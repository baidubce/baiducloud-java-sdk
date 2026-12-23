package com.baidubce.finance.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryChargeItemBillRequest extends BaseBceRequest {

    /**
    * 按月查询账单所属月份，格式yyyy-MM，例：2019-02
    */
    private String billMonth;

    /**
    * 按天查询账单所属时间区间最早时间，格式yyyy-MM-dd，例：2019-02-01
    */
    private String beginTime;

    /**
    * 按天查询账单所属时间区间最晚时间，格式yyyy-MM-dd，例：2019-02-18。若按天查询参数非空，优先返回按天查询的结果；按天查询时间区间不支持跨月；按天查询可以查询今天截止上一小时的账单；
    */
    private String endTime;

    /**
    * 产品类型，例：BCC，BOS等
    */
    private String serviceType;

    /**
    * 查询账户ID，企业组织/虚商的主账户可以查询加入财务圈的子账户账单，其他查询场景会提示AccessDenied
    */
    private String queryAccountId;

    /**
    * 分页查询的页数，默认为1
    */
    private Integer pageNo;

    /**
    * 每页包含的最大数量，最大数量不超过100，缺省值为100。
    */
    private Integer pageSize;

    public String getBillMonth() {
        return billMonth;
    }

    public QueryChargeItemBillRequest setBillMonth(String billMonth) {
        this.billMonth = billMonth;
        return this;
    }

    public String getBeginTime() {
        return beginTime;
    }

    public QueryChargeItemBillRequest setBeginTime(String beginTime) {
        this.beginTime = beginTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public QueryChargeItemBillRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getServiceType() {
        return serviceType;
    }

    public QueryChargeItemBillRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }

    public String getQueryAccountId() {
        return queryAccountId;
    }

    public QueryChargeItemBillRequest setQueryAccountId(String queryAccountId) {
        this.queryAccountId = queryAccountId;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryChargeItemBillRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryChargeItemBillRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
