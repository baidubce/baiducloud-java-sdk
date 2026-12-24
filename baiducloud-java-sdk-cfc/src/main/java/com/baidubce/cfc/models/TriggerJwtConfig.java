package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerJwtConfig {
    /**
     * jwks
     */
    private TriggerJwks jwks;

    /**
     * 读取令牌的位置列表。
     */
    private List<TriggerTokenExtractor> tokenExtractors;

    /**
     * 需要转发的声明及其目标位置。
     */
    private List<TriggerClaimMapping> claimMapping;

    /**
     * 路径匹配模式，可取 all、whitelist 或 blacklist。
     */
    private String pathMatchMode;

    /**
     * 路径匹配规则列表。通配符只能用于路径末尾。
     */
    private List<String> pathPatterns;

    public TriggerJwtConfig setJwks(TriggerJwks jwks) {
        this.jwks = jwks;
        return this;
    }

    public TriggerJwks getJwks() {
        return this.jwks;
    }

    public TriggerJwtConfig setTokenExtractors(List<TriggerTokenExtractor> tokenExtractors) {
        this.tokenExtractors = tokenExtractors;
        return this;
    }

    public List<TriggerTokenExtractor> getTokenExtractors() {
        return this.tokenExtractors;
    }

    public TriggerJwtConfig setClaimMapping(List<TriggerClaimMapping> claimMapping) {
        this.claimMapping = claimMapping;
        return this;
    }

    public List<TriggerClaimMapping> getClaimMapping() {
        return this.claimMapping;
    }

    public TriggerJwtConfig setPathMatchMode(String pathMatchMode) {
        this.pathMatchMode = pathMatchMode;
        return this;
    }

    public String getPathMatchMode() {
        return this.pathMatchMode;
    }

    public TriggerJwtConfig setPathPatterns(List<String> pathPatterns) {
        this.pathPatterns = pathPatterns;
        return this;
    }

    public List<String> getPathPatterns() {
        return this.pathPatterns;
    }

    @Override
    public String toString() {
        return "TriggerJwtConfig{" + "jwks=" + jwks + "\n" + "tokenExtractors=" + tokenExtractors + "\n" + "claimMapping=" + claimMapping + "\n" + "pathMatchMode=" + pathMatchMode
                + "\n" + "pathPatterns=" + pathPatterns + "\n" + "}";
    }

}