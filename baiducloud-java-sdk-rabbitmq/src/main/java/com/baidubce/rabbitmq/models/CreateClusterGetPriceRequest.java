package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateClusterGetPriceRequest extends BaseBceRequest {

    /**
    * 付费方式，区分大小写。`Postpaid` 表示后付费，`Prepaid` 表示预付费。
    */
    private String payment;

    /**
    * 预付费时,购买时长。按月可选 1～12、24 或 36 个月，按年可选 1～3 年。
    */
    private Integer timeLength;

    /**
    * 预付费时,购买时长单位。`month` 表示月，`year` 表示年。
    */
    private String timeUnit;

    /**
    * 节点规格名称，例如 `rabbitmq.c4.c2m4`。请选择当前账号在目标地域可用的规格。
    */
    private String nodeType;

    /**
    * 集群的 Broker 节点总数，取正奇数，例如 `1`、`3`、`5`。允许的节点数范围以目标地域的配置为准。
    */
    private Integer numberOfBrokerNodes;

    /**
    * 磁盘类型，不区分大小写，例如 `ssd` 或 `enhanced_ssd_pl1`。支持的类型以目标地域的配置为准。
    */
    private String storageType;

    /**
    * 每个节点的磁盘容量，单位为 GB。每个节点使用 1 块磁盘，容量至少为 100 GB，上限以目标地域的配置为准。
    */
    private Integer storageSize;

    public String getPayment() {
        return payment;
    }

    public CreateClusterGetPriceRequest setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public Integer getTimeLength() {
        return timeLength;
    }

    public CreateClusterGetPriceRequest setTimeLength(Integer timeLength) {
        this.timeLength = timeLength;
        return this;
    }

    public String getTimeUnit() {
        return timeUnit;
    }

    public CreateClusterGetPriceRequest setTimeUnit(String timeUnit) {
        this.timeUnit = timeUnit;
        return this;
    }

    public String getNodeType() {
        return nodeType;
    }

    public CreateClusterGetPriceRequest setNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }

    public Integer getNumberOfBrokerNodes() {
        return numberOfBrokerNodes;
    }

    public CreateClusterGetPriceRequest setNumberOfBrokerNodes(Integer numberOfBrokerNodes) {
        this.numberOfBrokerNodes = numberOfBrokerNodes;
        return this;
    }

    public String getStorageType() {
        return storageType;
    }

    public CreateClusterGetPriceRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }

    public Integer getStorageSize() {
        return storageSize;
    }

    public CreateClusterGetPriceRequest setStorageSize(Integer storageSize) {
        this.storageSize = storageSize;
        return this;
    }

}
