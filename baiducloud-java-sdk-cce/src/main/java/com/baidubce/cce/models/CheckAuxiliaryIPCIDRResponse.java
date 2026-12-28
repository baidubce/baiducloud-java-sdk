package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckAuxiliaryIPCIDRResponse extends BaseBceResponse {

    /**
    * 错误信息。
    */
    private String errMsg;

    /**
    * 是否存在冲突。
    */
    private Boolean isConflict;

    /**
    * 请求 ID，用于问题定位。
    */
    private String requestID;

    /**
    * 启用 DataPath V2 时使用，用于判断是否为辅助网段。
    */
    private Boolean isAuxiliary;

    public String getErrMsg() {
        return errMsg;
    }

    public CheckAuxiliaryIPCIDRResponse setErrMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }

    public Boolean getIsConflict() {
        return isConflict;
    }

    public CheckAuxiliaryIPCIDRResponse setIsConflict(Boolean isConflict) {
        this.isConflict = isConflict;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public CheckAuxiliaryIPCIDRResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    public Boolean getIsAuxiliary() {
        return isAuxiliary;
    }

    public CheckAuxiliaryIPCIDRResponse setIsAuxiliary(Boolean isAuxiliary) {
        this.isAuxiliary = isAuxiliary;
        return this;
    }

    @Override
    public String toString() {
        return "CheckAuxiliaryIPCIDRResponse{" + "errMsg=" + errMsg + "\n" + "isConflict=" + isConflict + "\n" + "requestID=" + requestID + "\n" + "isAuxiliary=" + isAuxiliary
                + "\n" + "}";
    }

}
