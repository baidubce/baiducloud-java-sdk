package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryMcpListRequest extends BaseBceRequest {

    /**
    * 名称最左前缀匹配。
    */
    private String namePrefix;

    /**
    * 按类型过滤：REMOTE 或 LOCAL。
    */
    private String serverType;

    /**
    * 页码，默认 1；负数返回 400。
    */
    private Integer pageNo;

    /**
    * 每页条数，默认 20，上限 100；负数或超限返回 400。
    */
    private Integer pageSize;

    public String getNamePrefix() {
        return namePrefix;
    }

    public QueryMcpListRequest setNamePrefix(String namePrefix) {
        this.namePrefix = namePrefix;
        return this;
    }

    public String getServerType() {
        return serverType;
    }

    public QueryMcpListRequest setServerType(String serverType) {
        this.serverType = serverType;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryMcpListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryMcpListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
