package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerBearerConfig {
    /**
     * 允许的 Bearer 令牌列表，支持 1 至 20 项。
     */
    private List<TriggerBearerToken> tokens;

    /**
     * 路径匹配模式，可取 all、whitelist 或 blacklist。
     */
    private String pathMatchMode;

    /**
     * 路径匹配规则列表。通配符只能用于路径末尾。
     */
    private List<String> pathPatterns;

    public TriggerBearerConfig setTokens(List<TriggerBearerToken> tokens) {
        this.tokens = tokens;
        return this;
    }

    public List<TriggerBearerToken> getTokens() {
        return this.tokens;
    }

    public TriggerBearerConfig setPathMatchMode(String pathMatchMode) {
        this.pathMatchMode = pathMatchMode;
        return this;
    }

    public String getPathMatchMode() {
        return this.pathMatchMode;
    }

    public TriggerBearerConfig setPathPatterns(List<String> pathPatterns) {
        this.pathPatterns = pathPatterns;
        return this;
    }

    public List<String> getPathPatterns() {
        return this.pathPatterns;
    }

    @Override
    public String toString() {
        return "TriggerBearerConfig{" + "tokens=" + tokens + "\n" + "pathMatchMode=" + pathMatchMode + "\n" + "pathPatterns=" + pathPatterns + "\n" + "}";
    }

}