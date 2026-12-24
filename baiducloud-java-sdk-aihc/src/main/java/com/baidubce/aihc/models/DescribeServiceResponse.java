package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceResponse extends BaseBceResponse {

    /**
    * service
    */
    private ServiceConf service;

    /**
    * status
    */
    private ServiceStatus status;

    /**
    * 实例信息。当前普通OpenAPI详情不填充该列表，实际可返回null；空列表也可能序列化为[]。不要据此判断服务没有实例，实例列表请调用DescribeServicePods接口查询
    */
    private List<InsInfo> instances;

    /**
    * 创建人
    */
    private String creator;

    /**
    * 创建时间
    */
    private Integer createdAt;

    /**
    * 更新时间
    */
    private Integer updatedAt;

    /**
    * 请求Id
    */
    private String requestId;

    public ServiceConf getService() {
        return service;
    }

    public DescribeServiceResponse setService(ServiceConf service) {
        this.service = service;
        return this;
    }

    public ServiceStatus getStatus() {
        return status;
    }

    public DescribeServiceResponse setStatus(ServiceStatus status) {
        this.status = status;
        return this;
    }

    public List<InsInfo> getInstances() {
        return instances;
    }

    public DescribeServiceResponse setInstances(List<InsInfo> instances) {
        this.instances = instances;
        return this;
    }

    public String getCreator() {
        return creator;
    }

    public DescribeServiceResponse setCreator(String creator) {
        this.creator = creator;
        return this;
    }

    public Integer getCreatedAt() {
        return createdAt;
    }

    public DescribeServiceResponse setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getUpdatedAt() {
        return updatedAt;
    }

    public DescribeServiceResponse setUpdatedAt(Integer updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeServiceResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServiceResponse{" + "service=" + service + "\n" + "status=" + status + "\n" + "instances=" + instances + "\n" + "creator=" + creator + "\n" + "createdAt="
                + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "requestId=" + requestId + "\n" + "}";
    }

}
