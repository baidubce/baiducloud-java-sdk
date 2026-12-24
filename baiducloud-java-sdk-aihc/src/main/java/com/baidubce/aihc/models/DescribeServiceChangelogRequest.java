package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceChangelogRequest extends BaseBceRequest {

    /**
    * changeId
    */
    @JsonIgnore
    private String changeId;

    public String getChangeId() {
        return changeId;
    }

    public DescribeServiceChangelogRequest setChangeId(String changeId) {
        this.changeId = changeId;
        return this;
    }

}
