package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryParameterTemplateDetailsRequest extends BaseBceRequest {

    /**
    * templateId
    */
    @JsonIgnore
    private String templateId;

    public String getTemplateId() {
        return templateId;
    }

    public QueryParameterTemplateDetailsRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }

}
