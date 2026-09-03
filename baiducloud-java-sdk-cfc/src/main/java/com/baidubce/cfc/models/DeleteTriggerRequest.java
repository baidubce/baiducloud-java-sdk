package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteTriggerRequest extends BaseBceRequest {

    /**
    * target
    */
    @JsonIgnore
    private String target;

    /**
    * source
    */
    @JsonIgnore
    private String source;

    /**
    * relationId
    */
    @JsonIgnore
    private String relationId;

    public String getTarget() {
        return target;
    }

    public DeleteTriggerRequest setTarget(String target) {
        this.target = target;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DeleteTriggerRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getRelationId() {
        return relationId;
    }

    public DeleteTriggerRequest setRelationId(String relationId) {
        this.relationId = relationId;
        return this;
    }

}
