package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryParameterListRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * keyword
    */
    @JsonIgnore
    private String keyword;

    public String getInstanceId() {
        return instanceId;
    }

    public QueryParameterListRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getKeyword() {
        return keyword;
    }

    public QueryParameterListRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }

}
