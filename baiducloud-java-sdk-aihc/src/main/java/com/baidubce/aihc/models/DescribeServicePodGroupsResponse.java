package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServicePodGroupsResponse extends BaseBceResponse {

    /**
    * 请求唯一标识
    */
    private String requestId;

    /**
    * 资源池ID
    */
    private String resourcePoolId;

    /**
    * 资源池名称
    */
    private String resourcePoolName;

    /**
    * 队列
    */
    private String queueName;

    /**
    * 服务实例组列表
    */
    private List<InsGroupStatus> servicePodGroups;

    public String getRequestId() {
        return requestId;
    }

    public DescribeServicePodGroupsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getResourcePoolId() {
        return resourcePoolId;
    }

    public DescribeServicePodGroupsResponse setResourcePoolId(String resourcePoolId) {
        this.resourcePoolId = resourcePoolId;
        return this;
    }

    public String getResourcePoolName() {
        return resourcePoolName;
    }

    public DescribeServicePodGroupsResponse setResourcePoolName(String resourcePoolName) {
        this.resourcePoolName = resourcePoolName;
        return this;
    }

    public String getQueueName() {
        return queueName;
    }

    public DescribeServicePodGroupsResponse setQueueName(String queueName) {
        this.queueName = queueName;
        return this;
    }

    public List<InsGroupStatus> getServicePodGroups() {
        return servicePodGroups;
    }

    public DescribeServicePodGroupsResponse setServicePodGroups(List<InsGroupStatus> servicePodGroups) {
        this.servicePodGroups = servicePodGroups;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServicePodGroupsResponse{" + "requestId=" + requestId + "\n" + "resourcePoolId=" + resourcePoolId + "\n" + "resourcePoolName=" + resourcePoolName + "\n"
                + "queueName=" + queueName + "\n" + "servicePodGroups=" + servicePodGroups + "\n" + "}";
    }

}
