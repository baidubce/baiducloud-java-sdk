package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListSecretsResponse extends BaseBceResponse {

    /**
     * 返回页号，对应请求中的 {@code pageNo}。
     */
    @JsonProperty("pageNumber")
    private Integer pageNumber;

    /**
     * 页面大小。
     */
    @JsonProperty("pageSize")
    private Integer pageSize;

    /**
     * 凭据总数。
     */
    @JsonProperty("totalCount")
    private Integer totalCount;

    /**
     * 当前页的凭据列表。
     */
    @JsonProperty("secretsList")
    private List<SecretSummary> secretsList;

    public Integer getPageNumber() {
        return pageNumber;
    }

    public ListSecretsResponse setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public ListSecretsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public ListSecretsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public List<SecretSummary> getSecretsList() {
        return secretsList;
    }

    public ListSecretsResponse setSecretsList(List<SecretSummary> secretsList) {
        this.secretsList = secretsList;
        return this;
    }
}
