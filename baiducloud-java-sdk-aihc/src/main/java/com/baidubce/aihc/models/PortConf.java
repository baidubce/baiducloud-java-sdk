package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PortConf {
    /**
     * 必填。port名字，仅可选HTTP、GRPC、Metrics、Other，没有区别，名字表明端口用途，注：如果有Metrics端口则后端默认开启Prometheus服务
     */
    private String name;

    /**
     * 必填。端口号
     */
    private Integer port;

    /**
     * 选填。协议，可选http、tcp、udp，默认http。非http端口不生成网关路由
     */
    private String protocol;

    /**
     * 选填。网关路由前缀，默认按服务和端口自动生成
     */
    private String prefix;

    /**
     * 选填。网关路由重写路径，默认为/
     */
    private String rewrite;

    /**
     * 选填。Service上暴露的访问端口（复用BLB时即BLB监听端口），不填则与port相同。复用BLB（access.blbId）时不能与该BLB已有的监听端口重复
     */
    private Integer accessPort;

    /**
     * 选填。访问模式，取值为空字符串、API、Web。Web仅支持HTTP和v2托管网关，每个服务最多一个Web端口；升级时不能改变已有端口的访问模式。多角色服务的角色访问配置不支持Web模式
     */
    private String accessMode;

    public PortConf setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public PortConf setPort(Integer port) {
        this.port = port;
        return this;
    }

    public Integer getPort() {
        return this.port;
    }

    public PortConf setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public PortConf setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public PortConf setRewrite(String rewrite) {
        this.rewrite = rewrite;
        return this;
    }

    public String getRewrite() {
        return this.rewrite;
    }

    public PortConf setAccessPort(Integer accessPort) {
        this.accessPort = accessPort;
        return this;
    }

    public Integer getAccessPort() {
        return this.accessPort;
    }

    public PortConf setAccessMode(String accessMode) {
        this.accessMode = accessMode;
        return this;
    }

    public String getAccessMode() {
        return this.accessMode;
    }

    @Override
    public String toString() {
        return "PortConf{" + "name=" + name + "\n" + "port=" + port + "\n" + "protocol=" + protocol + "\n" + "prefix=" + prefix + "\n" + "rewrite=" + rewrite + "\n"
                + "accessPort=" + accessPort + "\n" + "accessMode=" + accessMode + "\n" + "}";
    }

}