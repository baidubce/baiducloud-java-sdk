package com.baidubce.finance.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryCostSplitBillResponse extends BaseBceResponse {

    /**
    * 按月查询时的账单所属月份，格式为 yyyy-MM。
    */
    private String billMonth;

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
    * 当前页码。
    */
    private Integer pageNo;

    /**
    * 每页最大条数。
    */
    private Integer pageSize;

    /**
    * 符合查询条件的总条数。
    */
    private Integer totalCount;

    /**
    * 成本拆分明细，包含源资源和拆分后的实例信息。
    */
    private List<SplitBill> bills;

    public String getBillMonth() {
        return billMonth;
    }

    public QueryCostSplitBillResponse setBillMonth(String billMonth) {
        this.billMonth = billMonth;
        return this;
    }

    public String getAccountId() {
        return accountId;
    }

    public QueryCostSplitBillResponse setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    public String getLoginName() {
        return loginName;
    }

    public QueryCostSplitBillResponse setLoginName(String loginName) {
        this.loginName = loginName;
        return this;
    }

    public String getSubAccountId() {
        return subAccountId;
    }

    public QueryCostSplitBillResponse setSubAccountId(String subAccountId) {
        this.subAccountId = subAccountId;
        return this;
    }

    public String getSubLoginName() {
        return subLoginName;
    }

    public QueryCostSplitBillResponse setSubLoginName(String subLoginName) {
        this.subLoginName = subLoginName;
        return this;
    }

    public String getOuName() {
        return ouName;
    }

    public QueryCostSplitBillResponse setOuName(String ouName) {
        this.ouName = ouName;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryCostSplitBillResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryCostSplitBillResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public QueryCostSplitBillResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public List<SplitBill> getBills() {
        return bills;
    }

    public QueryCostSplitBillResponse setBills(List<SplitBill> bills) {
        this.bills = bills;
        return this;
    }

    @Override
    public String toString() {
        return "QueryCostSplitBillResponse{" + "billMonth=" + billMonth + "\n" + "accountId=" + accountId + "\n" + "loginName=" + loginName + "\n" + "subAccountId=" + subAccountId
                + "\n" + "subLoginName=" + subLoginName + "\n" + "ouName=" + ouName + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount
                + "\n" + "bills=" + bills + "\n" + "}";
    }

}
