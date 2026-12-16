package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryParameterTemplateApplicationRecordsRequest extends BaseBceRequest {

    /**
    * templateId
    */
    @JsonIgnore
    private String templateId;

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

    public String getTemplateId() {
        return templateId;
    }

    public QueryParameterTemplateApplicationRecordsRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryParameterTemplateApplicationRecordsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryParameterTemplateApplicationRecordsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
