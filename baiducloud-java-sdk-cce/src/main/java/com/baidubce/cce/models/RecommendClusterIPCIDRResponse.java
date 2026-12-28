package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RecommendClusterIPCIDRResponse extends BaseBceResponse {

    /**
    * 错误信息。
    */
    private String errMsg;

    /**
    * 请求是否成功。
    */
    private Boolean isSuccess;

    /**
    * 字符串列表，元素类型为 String。推荐 Cluster IP 网段。
    */
    private List<String> recommendedClusterIPCIDRs;

    /**
    * 字符串列表，元素类型为 String。推荐 Cluster IP 网段 IPv6。
    */
    private List<String> recommendedClusterIPCIDRIPv6s;

    /**
    * 请求 ID，用于问题定位。
    */
    private String requestID;

    public String getErrMsg() {
        return errMsg;
    }

    public RecommendClusterIPCIDRResponse setErrMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }

    public Boolean getIsSuccess() {
        return isSuccess;
    }

    public RecommendClusterIPCIDRResponse setIsSuccess(Boolean isSuccess) {
        this.isSuccess = isSuccess;
        return this;
    }

    public List<String> getRecommendedClusterIPCIDRs() {
        return recommendedClusterIPCIDRs;
    }

    public RecommendClusterIPCIDRResponse setRecommendedClusterIPCIDRs(List<String> recommendedClusterIPCIDRs) {
        this.recommendedClusterIPCIDRs = recommendedClusterIPCIDRs;
        return this;
    }

    public List<String> getRecommendedClusterIPCIDRIPv6s() {
        return recommendedClusterIPCIDRIPv6s;
    }

    public RecommendClusterIPCIDRResponse setRecommendedClusterIPCIDRIPv6s(List<String> recommendedClusterIPCIDRIPv6s) {
        this.recommendedClusterIPCIDRIPv6s = recommendedClusterIPCIDRIPv6s;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public RecommendClusterIPCIDRResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "RecommendClusterIPCIDRResponse{" + "errMsg=" + errMsg + "\n" + "isSuccess=" + isSuccess + "\n" + "recommendedClusterIPCIDRs=" + recommendedClusterIPCIDRs + "\n"
                + "recommendedClusterIPCIDRIPv6s=" + recommendedClusterIPCIDRIPv6s + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
