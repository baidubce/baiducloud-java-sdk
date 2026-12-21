package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuerySessionListResponse extends BaseBceResponse {

    /**
    * 满足全部筛选条件的总条数。
    */
    private Long total;

    /**
    * 本页实际条数。
    */
    private Integer size;

    /**
    * 会话列表，每项结构见 SessionBriefResp。
    */
    @JsonProperty("list")
    private List<SessionBriefResp> agentworksList;

    public Long getTotal() {
        return total;
    }

    public QuerySessionListResponse setTotal(Long total) {
        this.total = total;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public QuerySessionListResponse setSize(Integer size) {
        this.size = size;
        return this;
    }

    public List<SessionBriefResp> getAgentworksList() {
        return agentworksList;
    }

    public QuerySessionListResponse setAgentworksList(List<SessionBriefResp> agentworksList) {
        this.agentworksList = agentworksList;
        return this;
    }

    @Override
    public String toString() {
        return "QuerySessionListResponse{" + "total=" + total + "\n" + "size=" + size + "\n" + "agentworksList=" + agentworksList + "\n" + "}";
    }

}
