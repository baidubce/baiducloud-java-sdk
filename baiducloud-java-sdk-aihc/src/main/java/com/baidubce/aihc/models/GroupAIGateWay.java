package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupAIGateWay {
    /**
     * 访问地址的基路径，格式为/g-xxxxxxxxxxxx/
     */
    private String basePath;

    /**
     * tokens
     */
    private GroupToken tokens;

    public GroupAIGateWay setBasePath(String basePath) {
        this.basePath = basePath;
        return this;
    }

    public String getBasePath() {
        return this.basePath;
    }

    public GroupAIGateWay setTokens(GroupToken tokens) {
        this.tokens = tokens;
        return this;
    }

    public GroupToken getTokens() {
        return this.tokens;
    }

    @Override
    public String toString() {
        return "GroupAIGateWay{" + "basePath=" + basePath + "\n" + "tokens=" + tokens + "\n" + "}";
    }

}