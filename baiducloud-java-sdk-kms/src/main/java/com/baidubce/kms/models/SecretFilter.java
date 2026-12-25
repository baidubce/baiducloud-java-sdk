package com.baidubce.kms.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecretFilter {
    /**
     * `SecretType`、`SecretId`、`SecretName` 或 `SecretStatus`
     */
    private String keywordType;

    /**
     * 过滤值列表
     */
    private List<String> keyword;

    public SecretFilter setKeywordType(String keywordType) {
        this.keywordType = keywordType;
        return this;
    }

    public String getKeywordType() {
        return this.keywordType;
    }

    public SecretFilter setKeyword(List<String> keyword) {
        this.keyword = keyword;
        return this;
    }

    public List<String> getKeyword() {
        return this.keyword;
    }

    @Override
    public String toString() {
        return "SecretFilter{" + "keywordType=" + keywordType + "\n" + "keyword=" + keyword + "\n" + "}";
    }

}