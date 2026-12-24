package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServicePodsResponse extends BaseBceResponse {

    /**
    * 请求唯一标识
    */
    private String requestId;

    /**
    * 实例列表
    */
    private List<InsInfo> pods;

    public String getRequestId() {
        return requestId;
    }

    public DescribeServicePodsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<InsInfo> getPods() {
        return pods;
    }

    public DescribeServicePodsResponse setPods(List<InsInfo> pods) {
        this.pods = pods;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServicePodsResponse{" + "requestId=" + requestId + "\n" + "pods=" + pods + "\n" + "}";
    }

}
