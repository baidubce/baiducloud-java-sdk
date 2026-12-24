package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupAiGatewayConf {
    /**
     * 必填。AI网关实例ID，网关须处于运行中
     */
    private String aigwId;

    /**
     * 选填。是否开启鉴权，默认false
     */
    private Boolean enableAuth;

    /**
     * 选填。负载均衡策略，round-robin：轮询，least-conn：最小连接数，random：随机
     */
    private String strategy;

    /**
     * 无需填写。网关实例名称，由后端填写
     */
    private String aigwName;

    /**
     * 无需填写。网关版本，后端固定为v2
     */
    private String version;

    /**
     * 选填。后端只保存并原样返回，目前不影响路由
     */
    private String protocol;

    public GroupAiGatewayConf setAigwId(String aigwId) {
        this.aigwId = aigwId;
        return this;
    }

    public String getAigwId() {
        return this.aigwId;
    }

    public GroupAiGatewayConf setEnableAuth(Boolean enableAuth) {
        this.enableAuth = enableAuth;
        return this;
    }

    public Boolean getEnableAuth() {
        return this.enableAuth;
    }

    public GroupAiGatewayConf setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public String getStrategy() {
        return this.strategy;
    }

    public GroupAiGatewayConf setAigwName(String aigwName) {
        this.aigwName = aigwName;
        return this;
    }

    public String getAigwName() {
        return this.aigwName;
    }

    public GroupAiGatewayConf setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getVersion() {
        return this.version;
    }

    public GroupAiGatewayConf setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getProtocol() {
        return this.protocol;
    }

    @Override
    public String toString() {
        return "GroupAiGatewayConf{" + "aigwId=" + aigwId + "\n" + "enableAuth=" + enableAuth + "\n" + "strategy=" + strategy + "\n" + "aigwName=" + aigwName + "\n" + "version="
                + version + "\n" + "protocol=" + protocol + "\n" + "}";
    }

}