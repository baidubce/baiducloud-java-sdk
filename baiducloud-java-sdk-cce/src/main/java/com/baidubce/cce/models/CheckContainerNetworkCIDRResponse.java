package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckContainerNetworkCIDRResponse extends BaseBceResponse {

    /**
    * clusterIPCIDRConflict
    */
    private ClusterIPCIDRConflict clusterIPCIDRConflict;

    /**
    * containerCIDRConflict
    */
    private ContainerCIDRConflict containerCIDRConflict;

    /**
    * 错误信息。
    */
    private String errMsg;

    /**
    * 是否存在网段冲突。
    */
    private Boolean isConflict;

    /**
    * 最大节点数量。
    */
    private Integer maxNodeNum;

    /**
    * 请求 ID，用于问题定位。
    */
    private String requestID;

    public ClusterIPCIDRConflict getClusterIPCIDRConflict() {
        return clusterIPCIDRConflict;
    }

    public CheckContainerNetworkCIDRResponse setClusterIPCIDRConflict(ClusterIPCIDRConflict clusterIPCIDRConflict) {
        this.clusterIPCIDRConflict = clusterIPCIDRConflict;
        return this;
    }

    public ContainerCIDRConflict getContainerCIDRConflict() {
        return containerCIDRConflict;
    }

    public CheckContainerNetworkCIDRResponse setContainerCIDRConflict(ContainerCIDRConflict containerCIDRConflict) {
        this.containerCIDRConflict = containerCIDRConflict;
        return this;
    }

    public String getErrMsg() {
        return errMsg;
    }

    public CheckContainerNetworkCIDRResponse setErrMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }

    public Boolean getIsConflict() {
        return isConflict;
    }

    public CheckContainerNetworkCIDRResponse setIsConflict(Boolean isConflict) {
        this.isConflict = isConflict;
        return this;
    }

    public Integer getMaxNodeNum() {
        return maxNodeNum;
    }

    public CheckContainerNetworkCIDRResponse setMaxNodeNum(Integer maxNodeNum) {
        this.maxNodeNum = maxNodeNum;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public CheckContainerNetworkCIDRResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "CheckContainerNetworkCIDRResponse{" + "clusterIPCIDRConflict=" + clusterIPCIDRConflict + "\n" + "containerCIDRConflict=" + containerCIDRConflict + "\n" + "errMsg="
                + errMsg + "\n" + "isConflict=" + isConflict + "\n" + "maxNodeNum=" + maxNodeNum + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
