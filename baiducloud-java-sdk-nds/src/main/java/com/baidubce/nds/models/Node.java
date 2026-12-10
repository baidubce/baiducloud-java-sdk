package com.baidubce.nds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Node {
    /**
     * 节点资源ID
     */
    private String id;

    /**
     * 节点资源类型
     */
    private String resourceType;

    /**
     * 节点状态级别，<br/>取值：`SUCCESS`（正常）、`FAILED`（失败）、`UNKNOWN`（错误）
     */
    private String nodeStatus;

    /**
     * 节点详细信息
     */
    private String data;

    public Node setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public Node setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public String getResourceType() {
        return this.resourceType;
    }

    public Node setNodeStatus(String nodeStatus) {
        this.nodeStatus = nodeStatus;
        return this;
    }

    public String getNodeStatus() {
        return this.nodeStatus;
    }

    public Node setData(String data) {
        this.data = data;
        return this;
    }

    public String getData() {
        return this.data;
    }

    @Override
    public String toString() {
        return "Node{" + "id=" + id + "\n" + "resourceType=" + resourceType + "\n" + "nodeStatus=" + nodeStatus + "\n" + "data=" + data + "\n" + "}";
    }

}