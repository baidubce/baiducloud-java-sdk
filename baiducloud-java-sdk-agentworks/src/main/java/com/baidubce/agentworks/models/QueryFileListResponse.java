package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryFileListResponse extends BaseBceResponse {

    /**
    * 总条数。
    */
    private Long total;

    /**
    * 本页实际条数。
    */
    private Integer size;

    /**
    * 文件列表，每项结构见 FileBriefResp。
    */
    @JsonProperty("list")
    private List<FileBriefResp> agentworksList;

    public Long getTotal() {
        return total;
    }

    public QueryFileListResponse setTotal(Long total) {
        this.total = total;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public QueryFileListResponse setSize(Integer size) {
        this.size = size;
        return this;
    }

    public List<FileBriefResp> getAgentworksList() {
        return agentworksList;
    }

    public QueryFileListResponse setAgentworksList(List<FileBriefResp> agentworksList) {
        this.agentworksList = agentworksList;
        return this;
    }

    @Override
    public String toString() {
        return "QueryFileListResponse{" + "total=" + total + "\n" + "size=" + size + "\n" + "agentworksList=" + agentworksList + "\n" + "}";
    }

}
