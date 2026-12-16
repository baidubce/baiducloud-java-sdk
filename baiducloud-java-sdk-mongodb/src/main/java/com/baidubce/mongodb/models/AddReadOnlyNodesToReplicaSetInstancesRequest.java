package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddReadOnlyNodesToReplicaSetInstancesRequest extends BaseBceRequest {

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
    * 只读节点添加个数。待添加只读节点个数加上该实例已有只读节点个数不能超过5个
    */
    private Integer readonlyNodeNum;

    /**
    * subnet
    */
    private SubnetModel subnet;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public AddReadOnlyNodesToReplicaSetInstancesRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public AddReadOnlyNodesToReplicaSetInstancesRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public Integer getReadonlyNodeNum() {
        return readonlyNodeNum;
    }

    public AddReadOnlyNodesToReplicaSetInstancesRequest setReadonlyNodeNum(Integer readonlyNodeNum) {
        this.readonlyNodeNum = readonlyNodeNum;
        return this;
    }

    public SubnetModel getSubnet() {
        return subnet;
    }

    public AddReadOnlyNodesToReplicaSetInstancesRequest setSubnet(SubnetModel subnet) {
        this.subnet = subnet;
        return this;
    }

}
