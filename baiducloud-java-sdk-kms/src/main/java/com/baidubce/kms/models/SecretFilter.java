package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** 凭据列表过滤条件。 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecretFilter {

    /**
     * {@code SecretType}、{@code SecretId}、{@code SecretName} 或 {@code SecretStatus}。
     */
    @JsonProperty("keywordType")
    private String keywordType;

    /**
     * 过滤值列表。{@code SecretType} 支持 {@code Generic}、{@code RDS}、{@code BCC}；{@code SecretStatus} 支持 {@code Enabled}、{@code Disabled}、{@code PendingDeletion}。
     */
    @JsonProperty("keyword")
    private List<String> keyword;

    public String getKeywordType() {
        return keywordType;
    }

    public SecretFilter setKeywordType(String keywordType) {
        this.keywordType = keywordType;
        return this;
    }

    public List<String> getKeyword() {
        return keyword;
    }

    public SecretFilter setKeyword(List<String> keyword) {
        this.keyword = keyword;
        return this;
    }
}
