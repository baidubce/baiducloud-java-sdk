package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class WebDomainConf {
    /**
     * 公网域名
     */
    private String external;

    /**
     * 内网域名
     */
    private String internal;

    public WebDomainConf setExternal(String external) {
        this.external = external;
        return this;
    }

    public String getExternal() {
        return this.external;
    }

    public WebDomainConf setInternal(String internal) {
        this.internal = internal;
        return this;
    }

    public String getInternal() {
        return this.internal;
    }

    @Override
    public String toString() {
        return "WebDomainConf{" + "external=" + external + "\n" + "internal=" + internal + "\n" + "}";
    }

}