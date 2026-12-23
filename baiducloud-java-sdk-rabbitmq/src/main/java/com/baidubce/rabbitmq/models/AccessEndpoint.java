package com.baidubce.rabbitmq.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccessEndpoint {
    /**
     * 传输方式。`PLAINTEXT` 表示明文传输，`SSL` 表示加密传输，`SSL_TWO_WAY` 表示双向认证。若集群详情中显示 `SSL_ONE_WAY`，本接口返回 `SSL`。
     */
    private String encryptionInTransit;

    /**
     * 客户端连接地址，格式为 `域名:端口`。域名尚未生成时返回空字符串，请稍后重新查询。
     */
    private String endpoint;

    /**
     * 消息协议，例如 `AMQP_0_9_1`。
     */
    private String messagingProtocol;

    /**
     * 认证方式，例如 `SASL_PLAIN`。
     */
    private String authenticationMode;

    public AccessEndpoint setEncryptionInTransit(String encryptionInTransit) {
        this.encryptionInTransit = encryptionInTransit;
        return this;
    }

    public String getEncryptionInTransit() {
        return this.encryptionInTransit;
    }

    public AccessEndpoint setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public AccessEndpoint setMessagingProtocol(String messagingProtocol) {
        this.messagingProtocol = messagingProtocol;
        return this;
    }

    public String getMessagingProtocol() {
        return this.messagingProtocol;
    }

    public AccessEndpoint setAuthenticationMode(String authenticationMode) {
        this.authenticationMode = authenticationMode;
        return this;
    }

    public String getAuthenticationMode() {
        return this.authenticationMode;
    }

    @Override
    public String toString() {
        return "AccessEndpoint{" + "encryptionInTransit=" + encryptionInTransit + "\n" + "endpoint=" + endpoint + "\n" + "messagingProtocol=" + messagingProtocol + "\n"
                + "authenticationMode=" + authenticationMode + "\n" + "}";
    }

}