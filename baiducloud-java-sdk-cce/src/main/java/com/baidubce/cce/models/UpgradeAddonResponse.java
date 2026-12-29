package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpgradeAddonResponse extends BaseBceResponse {

    /**
    * 请求 ID，问题定位提供该 ID
    */
    private String requestID;

    /**
    * 错误代码，仅在请求失败时存在
    */
    private String code;

    /**
    * 错误信息，仅在请求失败时存在
    */
    private String message;

    public String getRequestID() {
        return requestID;
    }

    public UpgradeAddonResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    public String getCode() {
        return code;
    }

    public UpgradeAddonResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public UpgradeAddonResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    @Override
    public String toString() {
        return "UpgradeAddonResponse{" + "requestID=" + requestID + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "}";
    }

}
