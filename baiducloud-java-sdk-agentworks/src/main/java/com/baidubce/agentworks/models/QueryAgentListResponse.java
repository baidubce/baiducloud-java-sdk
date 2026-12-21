package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryAgentListResponse extends BaseBceResponse {

    /**
    * 满足筛选条件的总条数。
    */
    private Long total;

    /**
    * 本页实际条数。
    */
    private Integer size;

    /**
    * 列表项数组。
    */
    @JsonProperty("list")
    private List<DefBriefResp> agentworksList;

    public Long getTotal() {
        return total;
    }

    public QueryAgentListResponse setTotal(Long total) {
        this.total = total;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public QueryAgentListResponse setSize(Integer size) {
        this.size = size;
        return this;
    }

    public List<DefBriefResp> getAgentworksList() {
        return agentworksList;
    }

    public QueryAgentListResponse setAgentworksList(List<DefBriefResp> agentworksList) {
        this.agentworksList = agentworksList;
        return this;
    }

    @Override
    public String toString() {
        return "QueryAgentListResponse{" + "total=" + total + "\n" + "size=" + size + "\n" + "agentworksList=" + agentworksList + "\n" + "}";
    }

}
