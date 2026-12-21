package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryModelListRequest extends BaseBceRequest {

    /**
    * 按来源过滤：STARPOINT 或 CUSTOM_ENDPOINT；非法值返回 400。
    */
    private String source;

    /**
    * 模型名称最左前缀匹配。
    */
    private String modelNamePrefix;

    /**
    * 页码，默认 1；负数返回 400。
    */
    private Integer pageNo;

    /**
    * 每页条数，默认 20，上限 100；负数或超限返回 400。
    */
    private Integer pageSize;

    public String getSource() {
        return source;
    }

    public QueryModelListRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getModelNamePrefix() {
        return modelNamePrefix;
    }

    public QueryModelListRequest setModelNamePrefix(String modelNamePrefix) {
        this.modelNamePrefix = modelNamePrefix;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryModelListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryModelListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
