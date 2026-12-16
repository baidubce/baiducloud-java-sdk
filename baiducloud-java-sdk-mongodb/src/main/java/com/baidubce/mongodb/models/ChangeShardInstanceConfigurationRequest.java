package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeShardInstanceConfigurationRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * nodeId
    */
    @JsonIgnore
    private String nodeId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * cpu核数。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer nodeCpuCount;

    /**
    * 内存大小，单位GB。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer nodeMemoryCapacity;

    /**
    * 磁盘大小，单位GB，每1G递增。当组件类型为Shard时，需要传此参数。当组件类型为Mongos时，不需要传此参数。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer nodeStorage;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ChangeShardInstanceConfigurationRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getNodeId() {
        return nodeId;
    }

    public ChangeShardInstanceConfigurationRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public ChangeShardInstanceConfigurationRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public Integer getNodeCpuCount() {
        return nodeCpuCount;
    }

    public ChangeShardInstanceConfigurationRequest setNodeCpuCount(Integer nodeCpuCount) {
        this.nodeCpuCount = nodeCpuCount;
        return this;
    }

    public Integer getNodeMemoryCapacity() {
        return nodeMemoryCapacity;
    }

    public ChangeShardInstanceConfigurationRequest setNodeMemoryCapacity(Integer nodeMemoryCapacity) {
        this.nodeMemoryCapacity = nodeMemoryCapacity;
        return this;
    }

    public Integer getNodeStorage() {
        return nodeStorage;
    }

    public ChangeShardInstanceConfigurationRequest setNodeStorage(Integer nodeStorage) {
        this.nodeStorage = nodeStorage;
        return this;
    }

}
