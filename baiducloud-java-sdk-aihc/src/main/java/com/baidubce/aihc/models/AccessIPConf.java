package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccessIPConf {
    /**
     * 内网ip
     */
    private String internal;

    /**
     * 外网ip
     */
    private String external;

    public AccessIPConf setInternal(String internal) {
        this.internal = internal;
        return this;
    }

    public String getInternal() {
        return this.internal;
    }

    public AccessIPConf setExternal(String external) {
        this.external = external;
        return this;
    }

    public String getExternal() {
        return this.external;
    }

    @Override
    public String toString() {
        return "AccessIPConf{" + "internal=" + internal + "\n" + "external=" + external + "\n" + "}";
    }

}