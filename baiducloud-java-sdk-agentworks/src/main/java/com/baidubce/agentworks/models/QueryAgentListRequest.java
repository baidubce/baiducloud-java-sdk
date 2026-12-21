package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryAgentListRequest extends BaseBceRequest {

    /**
    * 名称最左前缀匹配。% 与 _ 会先被转义，传 % 时匹配字面字符，通常命中 0 条。
    */
    private String agentNamePrefix;

    /**
    * 等值过滤。不校验是否为已注册内核，传不存在的类型返回空列表。
    */
    private String harnessType;

    /**
    * 按状态过滤：creating、created、failed、deleting；空即不过滤。未知值返回空列表。
    */
    private String status;

    /**
    * 页码，默认 1；负数返回 400。
    */
    private Integer pageNo;

    /**
    * 每页条数，默认 20，上限 100；负数或超限返回 400。
    */
    private Integer pageSize;

    public String getAgentNamePrefix() {
        return agentNamePrefix;
    }

    public QueryAgentListRequest setAgentNamePrefix(String agentNamePrefix) {
        this.agentNamePrefix = agentNamePrefix;
        return this;
    }

    public String getHarnessType() {
        return harnessType;
    }

    public QueryAgentListRequest setHarnessType(String harnessType) {
        this.harnessType = harnessType;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public QueryAgentListRequest setStatus(String status) {
        this.status = status;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryAgentListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryAgentListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
