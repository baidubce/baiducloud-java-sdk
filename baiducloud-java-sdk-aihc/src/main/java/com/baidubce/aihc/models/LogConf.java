package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LogConf {
    /**
     * 选填。是否开启日志持久化，开启后将持久化容器标准输出日志
     */
    private Boolean persistent;

    public LogConf setPersistent(Boolean persistent) {
        this.persistent = persistent;
        return this;
    }

    public Boolean getPersistent() {
        return this.persistent;
    }

    @Override
    public String toString() {
        return "LogConf{" + "persistent=" + persistent + "\n" + "}";
    }

}