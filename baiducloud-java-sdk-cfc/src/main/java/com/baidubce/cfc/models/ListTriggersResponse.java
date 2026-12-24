package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListTriggersResponse extends BaseBceResponse {

    /**
    * 触发器关系列表。各项的 Data 结构取决于 Source。
    */
    @JsonProperty("Relation")
    private List<Relation> relation;

    public List<Relation> getRelation() {
        return relation;
    }

    public ListTriggersResponse setRelation(List<Relation> relation) {
        this.relation = relation;
        return this;
    }

    @Override
    public String toString() {
        return "ListTriggersResponse{" + "relation=" + relation + "\n" + "}";
    }

}
