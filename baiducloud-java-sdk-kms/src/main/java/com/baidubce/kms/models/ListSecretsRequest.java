package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListSecretsRequest extends BaseBceRequest {

    /**
    * 页码，大于 0。
    */
    private Integer pageNo;

    /**
    * 每页条数，1–100。
    */
    private Integer pageSize;

    /**
    * 过滤条件列表。
    */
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
