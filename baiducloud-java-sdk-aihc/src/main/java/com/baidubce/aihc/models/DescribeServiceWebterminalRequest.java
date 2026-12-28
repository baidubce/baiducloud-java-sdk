package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceWebterminalRequest extends BaseBceRequest {

    /**
    * 服务ID
    */
    private String serviceId;

    /**
    * 实例ID，即拉取服务pod列表返回的instanceId
    */
    private String instanceId;

    /**
    * 自运维资源池传资源池ID（示例：cce-example），全托管资源池传aihc-serverless，此时resourcePoolType须传serverless
    */
    private String resourcePoolId;

    /**
    * 服务所属队列，自运维资源池填队列名称，全托管资源池填队列ID
    */
    private String queue;

    /**
    * 资源池类型，取值为""、serverless、public。全托管资源池（resourcePoolId为aihc-serverless）必须传serverless，不传会按自运维资源池处理并返回错误；自运维资源池传空字符串或不传；public预留字段暂未使用
    */
    private String resourcePoolType;

    /**
    * 终端使用的shell，bash或sh，默认bash
    */
    private String commandType;

    /**
    * 连接超时，仅在建立连接时使用，单位秒，不填或为0时默认30，取值范围30～9999
    */
    private Integer handshakeTimeoutSecond;

    /**
    * 心跳超时，单位秒，不填或为0时默认900，取值范围30～3600
    */
    private Integer pingTimeoutSecond;

    public String getServiceId() {
        return serviceId;
    }

    public DescribeServiceWebterminalRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public DescribeServiceWebterminalRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getResourcePoolId() {
        return resourcePoolId;
    }

    public DescribeServiceWebterminalRequest setResourcePoolId(String resourcePoolId) {
        this.resourcePoolId = resourcePoolId;
        return this;
    }

    public String getQueue() {
        return queue;
    }

    public DescribeServiceWebterminalRequest setQueue(String queue) {
        this.queue = queue;
        return this;
    }

    public String getResourcePoolType() {
        return resourcePoolType;
    }

    public DescribeServiceWebterminalRequest setResourcePoolType(String resourcePoolType) {
        this.resourcePoolType = resourcePoolType;
        return this;
    }

    public String getCommandType() {
        return commandType;
    }

    public DescribeServiceWebterminalRequest setCommandType(String commandType) {
        this.commandType = commandType;
        return this;
    }

    public Integer getHandshakeTimeoutSecond() {
        return handshakeTimeoutSecond;
    }

    public DescribeServiceWebterminalRequest setHandshakeTimeoutSecond(Integer handshakeTimeoutSecond) {
        this.handshakeTimeoutSecond = handshakeTimeoutSecond;
        return this;
    }

    public Integer getPingTimeoutSecond() {
        return pingTimeoutSecond;
    }

    public DescribeServiceWebterminalRequest setPingTimeoutSecond(Integer pingTimeoutSecond) {
        this.pingTimeoutSecond = pingTimeoutSecond;
        return this;
    }

}
