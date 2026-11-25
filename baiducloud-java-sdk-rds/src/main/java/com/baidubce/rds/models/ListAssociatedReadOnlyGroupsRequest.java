package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListAssociatedReadOnlyGroupsRequest extends BaseBceRequest {

    /**
    * sourceAppId
    */
    @JsonIgnore
    private String sourceAppId;

    public String getSourceAppId() {
        return sourceAppId;
    }

    public ListAssociatedReadOnlyGroupsRequest setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

}
