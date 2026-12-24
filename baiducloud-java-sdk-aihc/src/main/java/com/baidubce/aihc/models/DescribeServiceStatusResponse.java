package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceStatusResponse extends BaseBceResponse {

    /**
    * 服务的状态，map的key对应serviceId，value为应用的状态信息
    */
    private Map<String, ServiceBriefStat> service;

    /**
    * 唯一标识
    */
    private String requestId;

    public Map<String, ServiceBriefStat> getService() {
        return service;
    }

    public DescribeServiceStatusResponse setService(Map<String, ServiceBriefStat> service) {
        this.service = service;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeServiceStatusResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServiceStatusResponse{" + "service=" + service + "\n" + "requestId=" + requestId + "\n" + "}";
    }

}
