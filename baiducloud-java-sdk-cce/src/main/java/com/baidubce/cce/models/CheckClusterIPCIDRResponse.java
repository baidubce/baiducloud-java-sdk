package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckClusterIPCIDRResponse extends BaseBceResponse {

    /**
    * 错误信息。
    */
    private String errMsg;

    /**
    * 是否存在网段冲突。
    */
    private Boolean isConflict;

    /**
    * 请求 ID，用于问题定位。
    */
    private String requestID;

    public String getErrMsg() {
        return errMsg;
    }

    public CheckClusterIPCIDRResponse setErrMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }

    public Boolean getIsConflict() {
        return isConflict;
    }

    public CheckClusterIPCIDRResponse setIsConflict(Boolean isConflict) {
        this.isConflict = isConflict;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public CheckClusterIPCIDRResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "CheckClusterIPCIDRResponse{" + "errMsg=" + errMsg + "\n" + "isConflict=" + isConflict + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
