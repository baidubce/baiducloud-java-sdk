package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class NFSConfig {
    /**
     * 必填。NFS服务器地址
     */
    private String server;

    /**
     * 选填。NFS源路径，须为绝对路径；空值归一为/，不允许NUL字符
     */
    private String path;

    public NFSConfig setServer(String server) {
        this.server = server;
        return this;
    }

    public String getServer() {
        return this.server;
    }

    public NFSConfig setPath(String path) {
        this.path = path;
        return this;
    }

    public String getPath() {
        return this.path;
    }

    @Override
    public String toString() {
        return "NFSConfig{" + "server=" + server + "\n" + "path=" + path + "\n" + "}";
    }

}