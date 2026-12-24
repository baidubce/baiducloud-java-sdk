package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupToken {
    /**
     * 网关认证Token，开启鉴权后调用时放在Authorization头里，是bearer token
     */
    private String serveless;

    /**
     * 网关的customer id
     */
    private String servelessId;

    /**
     * 内网访问Token，为空时不返回
     */
    private String internal;

    /**
     * 公网访问Token，为空时不返回
     */
    private String external;

    public GroupToken setServeless(String serveless) {
        this.serveless = serveless;
        return this;
    }

    public String getServeless() {
        return this.serveless;
    }

    public GroupToken setServelessId(String servelessId) {
        this.servelessId = servelessId;
        return this;
    }

    public String getServelessId() {
        return this.servelessId;
    }

    public GroupToken setInternal(String internal) {
        this.internal = internal;
        return this;
    }

    public String getInternal() {
        return this.internal;
    }

    public GroupToken setExternal(String external) {
        this.external = external;
        return this;
    }

    public String getExternal() {
        return this.external;
    }

    @Override
    public String toString() {
        return "GroupToken{" + "serveless=" + serveless + "\n" + "servelessId=" + servelessId + "\n" + "internal=" + internal + "\n" + "external=" + external + "\n" + "}";
    }

}