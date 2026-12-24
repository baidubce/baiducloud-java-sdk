package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AIGateWay {
    /**
     * 访问地址的基路径，包括/auth/s-example-06/ V1版本网关和/s-example-06/ V2版本网关两种格式
     */
    private String basePath;

    /**
     * tokens
     */
    private Token tokens;

    public AIGateWay setBasePath(String basePath) {
        this.basePath = basePath;
        return this;
    }

    public String getBasePath() {
        return this.basePath;
    }

    public AIGateWay setTokens(Token tokens) {
        this.tokens = tokens;
        return this;
    }

    public Token getTokens() {
        return this.tokens;
    }

    @Override
    public String toString() {
        return "AIGateWay{" + "basePath=" + basePath + "\n" + "tokens=" + tokens + "\n" + "}";
    }

}