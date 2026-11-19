package com.baidubce.pfs.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceAvailableVersionsRequest extends BaseBceRequest {

    /**
    * 实例类型
    */
    private String instanceType;

    /**
    * 实例所在 VPC 的 ID，支持短 ID 或长 ID
    */
    private String vpcId;

    public String getInstanceType() {
        return instanceType;
    }

    public InstanceAvailableVersionsRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    public String getVpcId() {
        return vpcId;
    }

    public InstanceAvailableVersionsRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

}
