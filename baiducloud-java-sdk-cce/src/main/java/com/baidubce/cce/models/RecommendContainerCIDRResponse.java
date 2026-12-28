package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RecommendContainerCIDRResponse extends BaseBceResponse {

    /**
    * 错误信息。
    */
    private String errMsg;

    /**
    * 请求是否成功。
    */
    private Boolean isSuccess;

    /**
    * 字符串列表，元素类型为 String。推荐容器网段。
    */
    private List<String> recommendedContainerCIDRs;

    /**
    * 字符串列表，元素类型为 String。推荐容器网段 IPv6。
    */
    private List<String> recommendedContainerCIDRIPv6s;

    /**
    * 请求 ID，用于问题定位。
    */
    private String requestID;

    public String getErrMsg() {
        return errMsg;
    }

    public RecommendContainerCIDRResponse setErrMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }

    public Boolean getIsSuccess() {
        return isSuccess;
    }

    public RecommendContainerCIDRResponse setIsSuccess(Boolean isSuccess) {
        this.isSuccess = isSuccess;
        return this;
    }

    public List<String> getRecommendedContainerCIDRs() {
        return recommendedContainerCIDRs;
    }

    public RecommendContainerCIDRResponse setRecommendedContainerCIDRs(List<String> recommendedContainerCIDRs) {
        this.recommendedContainerCIDRs = recommendedContainerCIDRs;
        return this;
    }

    public List<String> getRecommendedContainerCIDRIPv6s() {
        return recommendedContainerCIDRIPv6s;
    }

    public RecommendContainerCIDRResponse setRecommendedContainerCIDRIPv6s(List<String> recommendedContainerCIDRIPv6s) {
        this.recommendedContainerCIDRIPv6s = recommendedContainerCIDRIPv6s;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public RecommendContainerCIDRResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "RecommendContainerCIDRResponse{" + "errMsg=" + errMsg + "\n" + "isSuccess=" + isSuccess + "\n" + "recommendedContainerCIDRs=" + recommendedContainerCIDRs + "\n"
                + "recommendedContainerCIDRIPv6s=" + recommendedContainerCIDRIPv6s + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
