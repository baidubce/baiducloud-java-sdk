package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Token {
    /**
     * 网关认证Token,新/老网关开启鉴权后需要使用的鉴权信息authorization，是bearer token
     */
    private String serveless;

    /**
     * 网关的customer id
     */
    private String servelessId;

    /**
     * 内网访问Token；未提供时可能为空字符串
     */
    private String internal;

    /**
     * 外网访问Token；未提供时可能为空字符串
     */
    private String external;

    public Token setServeless(String serveless) {
        this.serveless = serveless;
        return this;
    }

    public String getServeless() {
        return this.serveless;
    }

    public Token setServelessId(String servelessId) {
        this.servelessId = servelessId;
        return this;
    }

    public String getServelessId() {
        return this.servelessId;
    }

    public Token setInternal(String internal) {
        this.internal = internal;
        return this;
    }

    public String getInternal() {
        return this.internal;
    }

    public Token setExternal(String external) {
        this.external = external;
        return this;
    }

    public String getExternal() {
        return this.external;
    }

    @Override
    public String toString() {
        return "Token{" + "serveless=" + serveless + "\n" + "servelessId=" + servelessId + "\n" + "internal=" + internal + "\n" + "external=" + external + "\n" + "}";
    }

}