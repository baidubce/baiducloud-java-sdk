package com.baidubce.finance.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryChargeItemBillResponse extends BaseBceResponse {

    /**
    * 按月查询账单所属月份，格式yyyy-MM，例：2019-02
    */
    private String billMonth;

    /**
    * 按天查询账单所属时间区间最早时间，格式yyyy-MM-dd hh:mm:ss，例：2019-02-01 00:00:00
    */
    private String beginTime;

    /**
    * 按天查询账单所属时间区间最晚时间，格式yyyy-MM-dd hh:mm:ss，例：2019-02-01 00:00:00
    */
    private String endTime;

    /**
    * 当前账户不是财务圈子账户时，返回当前账户accountId；是财务圈子账户时，返回当前账户主账户的accountId
    */
    private String accountId;

    /**
    * 当前账户不是财务圈子账户时，返回当前账户的登录名；是财务圈子账户时，返回当前账户主账户的登录名
    */
    private String loginName;

    /**
    * 当前账户不是财务圈子账户时，返回\"/\"；是财务圈子账户时，返回当前账户的accountId
    */
    private String subAccountId;

    /**
    * 当前账户不是财务圈子账户时，返回\"/\"；是财务圈子账户时，返回当前账户的登录名
    */
    private String subLoginName;

    /**
    * 当前账户不是财务圈子账户时，返回\"/\"；是财务圈子账户时，返回当前账户所在组织单元的单元名
    */
    private String ouName;

    /**
    * 分页查询编号
    */
    private Integer pageNo;

    /**
    * 分页查询分页大小
    */
    private Integer pageSize;

    /**
    * 当前查询条件总条目
    */
    private Integer totalCount;

    /**
    * 资源计费项账单列表
    */
    private List<ResourceChargeItemBill> bills;

    public String getBillMonth() {
        return billMonth;
    }

    public QueryChargeItemBillResponse setBillMonth(String billMonth) {
        this.billMonth = billMonth;
        return this;
    }

    public String getBeginTime() {
        return beginTime;
    }

    public QueryChargeItemBillResponse setBeginTime(String beginTime) {
        this.beginTime = beginTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public QueryChargeItemBillResponse setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getAccountId() {
        return accountId;
    }

    public QueryChargeItemBillResponse setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    public String getLoginName() {
        return loginName;
    }

    public QueryChargeItemBillResponse setLoginName(String loginName) {
        this.loginName = loginName;
        return this;
    }

    public String getSubAccountId() {
        return subAccountId;
    }

    public QueryChargeItemBillResponse setSubAccountId(String subAccountId) {
        this.subAccountId = subAccountId;
        return this;
    }

    public String getSubLoginName() {
        return subLoginName;
    }

    public QueryChargeItemBillResponse setSubLoginName(String subLoginName) {
        this.subLoginName = subLoginName;
        return this;
    }

    public String getOuName() {
        return ouName;
    }

    public QueryChargeItemBillResponse setOuName(String ouName) {
        this.ouName = ouName;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryChargeItemBillResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryChargeItemBillResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public QueryChargeItemBillResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public List<ResourceChargeItemBill> getBills() {
        return bills;
    }

    public QueryChargeItemBillResponse setBills(List<ResourceChargeItemBill> bills) {
        this.bills = bills;
        return this;
    }

    @Override
    public String toString() {
        return "QueryChargeItemBillResponse{" + "billMonth=" + billMonth + "\n" + "beginTime=" + beginTime + "\n" + "endTime=" + endTime + "\n" + "accountId=" + accountId + "\n"
                + "loginName=" + loginName + "\n" + "subAccountId=" + subAccountId + "\n" + "subLoginName=" + subLoginName + "\n" + "ouName=" + ouName + "\n" + "pageNo=" + pageNo
                + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "bills=" + bills + "\n" + "}";
    }

}
