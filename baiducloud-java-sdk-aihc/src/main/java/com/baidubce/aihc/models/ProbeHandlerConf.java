package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProbeHandlerConf {
    /**
     * exec
     */
    private ExecAction exec;

    /**
     * httpGet
     */
    private HTTPGetAction httpGet;

    /**
     * tcpSocketAction
     */
    private TCPSocketAction tcpSocketAction;

    public ProbeHandlerConf setExec(ExecAction exec) {
        this.exec = exec;
        return this;
    }

    public ExecAction getExec() {
        return this.exec;
    }

    public ProbeHandlerConf setHttpGet(HTTPGetAction httpGet) {
        this.httpGet = httpGet;
        return this;
    }

    public HTTPGetAction getHttpGet() {
        return this.httpGet;
    }

    public ProbeHandlerConf setTcpSocketAction(TCPSocketAction tcpSocketAction) {
        this.tcpSocketAction = tcpSocketAction;
        return this;
    }

    public TCPSocketAction getTcpSocketAction() {
        return this.tcpSocketAction;
    }

    @Override
    public String toString() {
        return "ProbeHandlerConf{" + "exec=" + exec + "\n" + "httpGet=" + httpGet + "\n" + "tcpSocketAction=" + tcpSocketAction + "\n" + "}";
    }

}