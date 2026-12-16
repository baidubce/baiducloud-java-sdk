package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeTheInstanceConfigurationOfTheReplicaSetRequest extends BaseBceRequest {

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
    * cpu规格。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%89%AF%E6%9C%AC%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer dbInstanceCpuCount;

    /**
    * 内存规格，单位GB。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%89%AF%E6%9C%AC%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer dbInstanceMemoryCapacity;

    /**
    * 存储规格，单位GB。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%89%AF%E6%9C%AC%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer dbInstanceStorage;

    /**
    * 节点数，如您希望转换节点架构，可按需设置值为2或3。更多信息请参考[帮助文档](https://cloud.baidu.com/doc/MONGODB/s/Zkdqu45ej)
    */
    private Integer votingMemberNum;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ChangeTheInstanceConfigurationOfTheReplicaSetRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public ChangeTheInstanceConfigurationOfTheReplicaSetRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public Integer getDbInstanceCpuCount() {
        return dbInstanceCpuCount;
    }

    public ChangeTheInstanceConfigurationOfTheReplicaSetRequest setDbInstanceCpuCount(Integer dbInstanceCpuCount) {
        this.dbInstanceCpuCount = dbInstanceCpuCount;
        return this;
    }

    public Integer getDbInstanceMemoryCapacity() {
        return dbInstanceMemoryCapacity;
    }

    public ChangeTheInstanceConfigurationOfTheReplicaSetRequest setDbInstanceMemoryCapacity(Integer dbInstanceMemoryCapacity) {
        this.dbInstanceMemoryCapacity = dbInstanceMemoryCapacity;
        return this;
    }

    public Integer getDbInstanceStorage() {
        return dbInstanceStorage;
    }

    public ChangeTheInstanceConfigurationOfTheReplicaSetRequest setDbInstanceStorage(Integer dbInstanceStorage) {
        this.dbInstanceStorage = dbInstanceStorage;
        return this;
    }

    public Integer getVotingMemberNum() {
        return votingMemberNum;
    }

    public ChangeTheInstanceConfigurationOfTheReplicaSetRequest setVotingMemberNum(Integer votingMemberNum) {
        this.votingMemberNum = votingMemberNum;
        return this;
    }

}
