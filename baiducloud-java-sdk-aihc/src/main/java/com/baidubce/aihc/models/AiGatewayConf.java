package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AiGatewayConf {
    /**
     * 必填。是否开启鉴权；本接口不更新此字段，保留原值，如需修改请到控制台「调用信息」切换Token
     */
    private Boolean enableAuth;

    /**
     * 必填。实例Id
     */
    private String aigwId;

    /**
     * 选填。网关实例名称
     */
    private String aigwName;

    /**
     * 必填。负载均衡策略，round-robin：轮训，least-conn：最小连接数、random：随机
     */
    private String strategy;

    /**
     * 必填。网关版本，v2：目前支持的稳定版本
     */
    private String version;

    /**
     * 选填。网关协议，控制台固定传http；本接口不更新此字段，保留原值；目前不影响路由
     */
    private String protocol;

    public AiGatewayConf setEnableAuth(Boolean enableAuth) {
        this.enableAuth = enableAuth;
        return this;
    }

    public Boolean getEnableAuth() {
        return this.enableAuth;
    }

    public AiGatewayConf setAigwId(String aigwId) {
        this.aigwId = aigwId;
        return this;
    }

    public String getAigwId() {
        return this.aigwId;
    }

    public AiGatewayConf setAigwName(String aigwName) {
        this.aigwName = aigwName;
        return this;
    }

    public String getAigwName() {
        return this.aigwName;
    }

    public AiGatewayConf setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public String getStrategy() {
        return this.strategy;
    }

    public AiGatewayConf setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getVersion() {
        return this.version;
    }

    public AiGatewayConf setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getProtocol() {
        return this.protocol;
    }

    @Override
    public String toString() {
        return "AiGatewayConf{" + "enableAuth=" + enableAuth + "\n" + "aigwId=" + aigwId + "\n" + "aigwName=" + aigwName + "\n" + "strategy=" + strategy + "\n" + "version="
                + version + "\n" + "protocol=" + protocol + "\n" + "}";
    }

}