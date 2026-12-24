package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTriggerResponse extends BaseBceResponse {

    /**
    * relation
    */
    @JsonProperty("Relation")
    private Relation relation;

    public Relation getRelation() {
        return relation;
    }

    public UpdateTriggerResponse setRelation(Relation relation) {
        this.relation = relation;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateTriggerResponse{" + "relation=" + relation + "\n" + "}";
    }

}
