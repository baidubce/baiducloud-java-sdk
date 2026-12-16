package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddShardSetInstanceComponentRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * 组件CPU规格。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer nodeCpuCount;

    /**
    * 组件内存规格，单位GB[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer nodeMemoryCapacity;

    /**
    * 组件存储空间，单位GB。新增Shard组件时该参数必填。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer nodeStorage;

    /**
    * 组件类型。[取值参考](/doc/MONGODB/s/7jwvy6oxh#nodetype)
    */
    private String nodeType;

    /**
    * 创建组件个数, 目前仅支持一次创建一个。默认值：1
    */
    private Integer purchaseCount;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public AddShardSetInstanceComponentRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public AddShardSetInstanceComponentRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public Integer getNodeCpuCount() {
        return nodeCpuCount;
    }

    public AddShardSetInstanceComponentRequest setNodeCpuCount(Integer nodeCpuCount) {
        this.nodeCpuCount = nodeCpuCount;
        return this;
    }

    public Integer getNodeMemoryCapacity() {
        return nodeMemoryCapacity;
    }

    public AddShardSetInstanceComponentRequest setNodeMemoryCapacity(Integer nodeMemoryCapacity) {
        this.nodeMemoryCapacity = nodeMemoryCapacity;
        return this;
    }

    public Integer getNodeStorage() {
        return nodeStorage;
    }

    public AddShardSetInstanceComponentRequest setNodeStorage(Integer nodeStorage) {
        this.nodeStorage = nodeStorage;
        return this;
    }

    public String getNodeType() {
        return nodeType;
    }

    public AddShardSetInstanceComponentRequest setNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }

    public Integer getPurchaseCount() {
        return purchaseCount;
    }

    public AddShardSetInstanceComponentRequest setPurchaseCount(Integer purchaseCount) {
        this.purchaseCount = purchaseCount;
        return this;
    }

}
