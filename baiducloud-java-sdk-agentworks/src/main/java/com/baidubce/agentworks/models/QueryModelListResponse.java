package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryModelListResponse extends BaseBceResponse {

    /**
    * 当前页模型列表，每项结构见 ModelItem。
    */
    private List<ModelItem> models;

    /**
    * 总条数。
    */
    private Long total;

    /**
    * 本页实际条数。
    */
    private Integer size;

    public List<ModelItem> getModels() {
        return models;
    }

    public QueryModelListResponse setModels(List<ModelItem> models) {
        this.models = models;
        return this;
    }

    public Long getTotal() {
        return total;
    }

    public QueryModelListResponse setTotal(Long total) {
        this.total = total;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public QueryModelListResponse setSize(Integer size) {
        this.size = size;
        return this;
    }

    @Override
    public String toString() {
        return "QueryModelListResponse{" + "models=" + models + "\n" + "total=" + total + "\n" + "size=" + size + "\n" + "}";
    }

}
