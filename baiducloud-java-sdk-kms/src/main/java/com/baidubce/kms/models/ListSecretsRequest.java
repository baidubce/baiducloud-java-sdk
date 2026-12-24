package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListSecretsRequest extends BaseBceRequest {

    /**
    * 页码，大于 0，CLI 默认 1。
    */
    private Integer pageNo;

    /**
    * 每页条数，1–100，CLI 默认 10。
    */
    private Integer pageSize;

    /**
    * 过滤条件列表。
    */
    private List<Object> filters;

    /**
    * `SecretType`、`SecretId`、`SecretName` 或 `SecretStatus`。
    */
    @JsonProperty("filters[].keywordType")
    private String filtersKeywordType;

    /**
    * 过滤值列表。`SecretType` 支持 `Generic`、`RDS`、`BCC`；`SecretStatus` 支持 `Enabled`、`Disabled`、`PendingDeletion`。
    */
    @JsonProperty("filters[].keyword")
    private List<String> filtersKeyword;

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

    public List<Object> getFilters() {
        return filters;
    }

    public ListSecretsRequest setFilters(List<Object> filters) {
        this.filters = filters;
        return this;
    }

    public String getFiltersKeywordType() {
        return filtersKeywordType;
    }

    public ListSecretsRequest setFiltersKeywordType(String filtersKeywordType) {
        this.filtersKeywordType = filtersKeywordType;
        return this;
    }

    public List<String> getFiltersKeyword() {
        return filtersKeyword;
    }

    public ListSecretsRequest setFiltersKeyword(List<String> filtersKeyword) {
        this.filtersKeyword = filtersKeyword;
        return this;
    }

}
