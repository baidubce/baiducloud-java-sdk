package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetComponentStatusV2Response extends BaseBceResponse {

    /**
    * 请求 ID，问题定位提供该 ID
    */
    private String requestID;

    /**
    * 组件查询结果。每个数组元素是一个组件的查询结果
    */
    private List<AddOnInfo> items;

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

    public GetComponentStatusV2Response setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    public List<AddOnInfo> getItems() {
        return items;
    }

    public GetComponentStatusV2Response setItems(List<AddOnInfo> items) {
        this.items = items;
        return this;
    }

    public String getCode() {
        return code;
    }

    public GetComponentStatusV2Response setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public GetComponentStatusV2Response setMessage(String message) {
        this.message = message;
        return this;
    }

    @Override
    public String toString() {
        return "GetComponentStatusV2Response{" + "requestID=" + requestID + "\n" + "items=" + items + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "}";
    }

}
