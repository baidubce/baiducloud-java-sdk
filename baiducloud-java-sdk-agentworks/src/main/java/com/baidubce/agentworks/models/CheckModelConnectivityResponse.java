package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckModelConnectivityResponse extends BaseBceResponse {

    /**
    * 检测结果：NONE（未检测）、OK（连通）、AUTH_FAILED（凭据被拒）、TIMEOUT（超时）、UNREACHABLE（不可达）。
    */
    private String connectivity;

    public String getConnectivity() {
        return connectivity;
    }

    public CheckModelConnectivityResponse setConnectivity(String connectivity) {
        this.connectivity = connectivity;
        return this;
    }

    @Override
    public String toString() {
        return "CheckModelConnectivityResponse{" + "connectivity=" + connectivity + "\n" + "}";
    }

}
