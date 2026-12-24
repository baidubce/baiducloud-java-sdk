package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TCPSocketAction {
    /**
     * 必填。探针的调用端口号
     */
    private Integer port;

    public TCPSocketAction setPort(Integer port) {
        this.port = port;
        return this;
    }

    public Integer getPort() {
        return this.port;
    }

    @Override
    public String toString() {
        return "TCPSocketAction{" + "port=" + port + "\n" + "}";
    }

}