package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LifecycleHandlerConf {
    /**
     * exec
     */
    private ExecAction exec;

    /**
     * httpGet
     */
    private HTTPGetAction httpGet;

    /**
     * tcpSocket
     */
    private TCPSocketAction tcpSocket;

    /**
     * 选填。等待的秒数，exec、httpGet、tcpSocket、sleepSec有且仅能有一个
     */
    private Integer sleepSec;

    public LifecycleHandlerConf setExec(ExecAction exec) {
        this.exec = exec;
        return this;
    }

    public ExecAction getExec() {
        return this.exec;
    }

    public LifecycleHandlerConf setHttpGet(HTTPGetAction httpGet) {
        this.httpGet = httpGet;
        return this;
    }

    public HTTPGetAction getHttpGet() {
        return this.httpGet;
    }

    public LifecycleHandlerConf setTcpSocket(TCPSocketAction tcpSocket) {
        this.tcpSocket = tcpSocket;
        return this;
    }

    public TCPSocketAction getTcpSocket() {
        return this.tcpSocket;
    }

    public LifecycleHandlerConf setSleepSec(Integer sleepSec) {
        this.sleepSec = sleepSec;
        return this;
    }

    public Integer getSleepSec() {
        return this.sleepSec;
    }

    @Override
    public String toString() {
        return "LifecycleHandlerConf{" + "exec=" + exec + "\n" + "httpGet=" + httpGet + "\n" + "tcpSocket=" + tcpSocket + "\n" + "sleepSec=" + sleepSec + "\n" + "}";
    }

}