package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAdminKubeconfigResponse extends BaseBceResponse {

    /**
    * kubeconfig 内容
    */
    private String kubeConfig;

    /**
    * Kubeconfig 类型，可选 [ internal, vpc, public ]，分别表示使用 BLB FloatingIP、使用 BLB VPCIP、使用 BLB EIP
    */
    private String kubeConfigType;

    /**
    * 请求 ID，问题定位提供该 ID
    */
    private String requestID;

    public String getKubeConfig() {
        return kubeConfig;
    }

    public GetAdminKubeconfigResponse setKubeConfig(String kubeConfig) {
        this.kubeConfig = kubeConfig;
        return this;
    }

    public String getKubeConfigType() {
        return kubeConfigType;
    }

    public GetAdminKubeconfigResponse setKubeConfigType(String kubeConfigType) {
        this.kubeConfigType = kubeConfigType;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public GetAdminKubeconfigResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "GetAdminKubeconfigResponse{" + "kubeConfig=" + kubeConfig + "\n" + "kubeConfigType=" + kubeConfigType + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
