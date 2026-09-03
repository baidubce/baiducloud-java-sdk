package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateTriggerResponse extends BaseBceResponse {

    /**
    * 触发器关系信息
    */
    @JsonProperty("Relation")
    private Map<String, String> relation;

    public Map<String, String> getRelation() {
        return relation;
    }

    public CreateTriggerResponse setRelation(Map<String, String> relation) {
        this.relation = relation;
        return this;
    }

    @Override
    public String toString() {
        return "CreateTriggerResponse{" + "relation=" + relation + "\n" + "}";
    }

}
