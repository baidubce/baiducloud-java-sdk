package com.baidubce.finance.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryResourceMonthBillResponse extends BaseBceResponse {

    /**
    * 按月查询账单所属月份，格式yyyy-MM，例：2019-02
    */
    private String billMonth;

    /**
    * 按天查询账单所属时间区间最早时间，格式yyyy-MM-dd，例：2019-02-01
    */
    private String beginTime;

    /**
    * 按天查询账单所属时间区间最晚时间，格式yyyy-MM-dd，例：2019-02-18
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
    * 资源月账单列表
    */
    private List<ResourceMonthInstanceBill> bills;

    public String getBillMonth() {
        return billMonth;
    }

    public QueryResourceMonthBillResponse setBillMonth(String billMonth) {
        this.billMonth = billMonth;
        return this;
    }

    public String getBeginTime() {
        return beginTime;
    }

    public QueryResourceMonthBillResponse setBeginTime(String beginTime) {
        this.beginTime = beginTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public QueryResourceMonthBillResponse setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getAccountId() {
        return accountId;
    }

    public QueryResourceMonthBillResponse setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    public String getLoginName() {
        return loginName;
    }

    public QueryResourceMonthBillResponse setLoginName(String loginName) {
        this.loginName = loginName;
        return this;
    }

    public String getSubAccountId() {
        return subAccountId;
    }

    public QueryResourceMonthBillResponse setSubAccountId(String subAccountId) {
        this.subAccountId = subAccountId;
        return this;
    }

    public String getSubLoginName() {
        return subLoginName;
    }

    public QueryResourceMonthBillResponse setSubLoginName(String subLoginName) {
        this.subLoginName = subLoginName;
        return this;
    }

    public String getOuName() {
        return ouName;
    }

    public QueryResourceMonthBillResponse setOuName(String ouName) {
        this.ouName = ouName;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryResourceMonthBillResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryResourceMonthBillResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public QueryResourceMonthBillResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public List<ResourceMonthInstanceBill> getBills() {
        return bills;
    }

    public QueryResourceMonthBillResponse setBills(List<ResourceMonthInstanceBill> bills) {
        this.bills = bills;
        return this;
    }

    @Override
    public String toString() {
        return "QueryResourceMonthBillResponse{" + "billMonth=" + billMonth + "\n" + "beginTime=" + beginTime + "\n" + "endTime=" + endTime + "\n" + "accountId=" + accountId
                + "\n" + "loginName=" + loginName + "\n" + "subAccountId=" + subAccountId + "\n" + "subLoginName=" + subLoginName + "\n" + "ouName=" + ouName + "\n" + "pageNo="
                + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "bills=" + bills + "\n" + "}";
    }

}
