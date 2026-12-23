package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListSecretsRequest extends BaseBceRequest {

    /**
     * 页码，大于 0，CLI 默认 1。
     */
    @JsonProperty("pageNo")
    private Integer pageNo;

    /**
     * 每页条数，1–100，CLI 默认 10。
     */
    @JsonProperty("pageSize")
    private Integer pageSize;

    /**
     * 凭据过滤条件。
     */
    @JsonProperty("filters")
    private List<SecretFilter> filters;

    public Integer getPageNo() {
        return pageNo;
    }

    public ListSecretsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public ListSecretsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public List<SecretFilter> getFilters() {
        return filters;
    }

    public ListSecretsRequest setFilters(List<SecretFilter> filters) {
        this.filters = filters;
        return this;
    }
}
