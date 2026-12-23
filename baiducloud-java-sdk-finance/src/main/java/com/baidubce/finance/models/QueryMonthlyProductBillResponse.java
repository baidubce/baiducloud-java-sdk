package com.baidubce.finance.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryMonthlyProductBillResponse extends BaseBceResponse {

    /**
    * 账单查询起始时间。按月查询返回当月起始日；按天区间查询返回所查区间起始日（yyyy-MM-dd）。
    */
    private String billBeginTime;

    /**
    * 账单查询结束时间。按月查询返回当月结束日；按天区间查询返回所查区间结束日（yyyy-MM-dd）。
    */
    private String billEndTime;

    /**
    * 财务圈子账户返回所属主账户 ID；其他账户返回当前账户 ID。
    */
    private String accountId;

    /**
    * 财务圈子账户返回所属主账户登录名；其他账户返回当前账户登录名。
    */
    private String loginName;

    /**
    * 财务圈子账户返回当前账户 ID；其他账户返回“/”。
    */
    private String subAccountId;

    /**
    * 财务圈子账户返回当前账户登录名；其他账户返回“/”。
    */
    private String subLoginName;

    /**
    * 财务圈子账户返回所在组织单元名称；其他账户返回“/”。
    */
    private String ouName;

    /**
    * data
    */
    private ProductMonthBillItem data;

    public String getBillBeginTime() {
        return billBeginTime;
    }

    public QueryMonthlyProductBillResponse setBillBeginTime(String billBeginTime) {
        this.billBeginTime = billBeginTime;
        return this;
    }

    public String getBillEndTime() {
        return billEndTime;
    }

    public QueryMonthlyProductBillResponse setBillEndTime(String billEndTime) {
        this.billEndTime = billEndTime;
        return this;
    }

    public String getAccountId() {
        return accountId;
    }

    public QueryMonthlyProductBillResponse setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    public String getLoginName() {
        return loginName;
    }

    public QueryMonthlyProductBillResponse setLoginName(String loginName) {
        this.loginName = loginName;
        return this;
    }

    public String getSubAccountId() {
        return subAccountId;
    }

    public QueryMonthlyProductBillResponse setSubAccountId(String subAccountId) {
        this.subAccountId = subAccountId;
        return this;
    }

    public String getSubLoginName() {
        return subLoginName;
    }

    public QueryMonthlyProductBillResponse setSubLoginName(String subLoginName) {
        this.subLoginName = subLoginName;
        return this;
    }

    public String getOuName() {
        return ouName;
    }

    public QueryMonthlyProductBillResponse setOuName(String ouName) {
        this.ouName = ouName;
        return this;
    }

    public ProductMonthBillItem getData() {
        return data;
    }

    public QueryMonthlyProductBillResponse setData(ProductMonthBillItem data) {
        this.data = data;
        return this;
    }

    @Override
    public String toString() {
        return "QueryMonthlyProductBillResponse{" + "billBeginTime=" + billBeginTime + "\n" + "billEndTime=" + billEndTime + "\n" + "accountId=" + accountId + "\n" + "loginName="
                + loginName + "\n" + "subAccountId=" + subAccountId + "\n" + "subLoginName=" + subLoginName + "\n" + "ouName=" + ouName + "\n" + "data=" + data + "\n" + "}";
    }

}
