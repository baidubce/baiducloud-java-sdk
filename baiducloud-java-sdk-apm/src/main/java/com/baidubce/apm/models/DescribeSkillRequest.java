package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeSkillRequest extends BaseBceRequest {

    /**
    * Skill ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeSkillRequest setId(String id) {
        this.id = id;
        return this;
    }

}
