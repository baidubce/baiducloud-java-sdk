package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HTTPGetAction {
    /**
     * 必填。探针的调用路径
     */
    private String path;

    /**
     * 必填。探针的调用端口号
     */
    private Integer port;

    public HTTPGetAction setPath(String path) {
        this.path = path;
        return this;
    }

    public String getPath() {
        return this.path;
    }

    public HTTPGetAction setPort(Integer port) {
        this.port = port;
        return this;
    }

    public Integer getPort() {
        return this.port;
    }

    @Override
    public String toString() {
        return "HTTPGetAction{" + "path=" + path + "\n" + "port=" + port + "\n" + "}";
    }

}