package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListFlowResponse extends BaseBceResponse {

    /**
    * 当前工作流列表。
    */
    private List<FlowListItem> flows;

    public List<FlowListItem> getFlows() {
        return flows;
    }

    public ListFlowResponse setFlows(List<FlowListItem> flows) {
        this.flows = flows;
        return this;
    }

    @Override
    public String toString() {
        return "ListFlowResponse{" + "flows=" + flows + "\n" + "}";
    }

}
