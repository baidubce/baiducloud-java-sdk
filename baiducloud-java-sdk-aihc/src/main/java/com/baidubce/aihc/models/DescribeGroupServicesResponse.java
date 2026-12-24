package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeGroupServicesResponse extends BaseBceResponse {

    /**
    * 唯一标识请求，用于日志排查
    */
    private String requestId;

    /**
    * 符合条件的服务组总数
    */
    private Integer totalCount;

    /**
    * 本次请求的页码
    */
    private Integer pageNumber;

    /**
    * 本次请求的每页条数
    */
    private Integer pageSize;

    /**
    * 服务组列表
    */
    private List<ServiceGroupBrief> serviceGroups;

    public String getRequestId() {
        return requestId;
    }

    public DescribeGroupServicesResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeGroupServicesResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public DescribeGroupServicesResponse setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeGroupServicesResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public List<ServiceGroupBrief> getServiceGroups() {
        return serviceGroups;
    }

    public DescribeGroupServicesResponse setServiceGroups(List<ServiceGroupBrief> serviceGroups) {
        this.serviceGroups = serviceGroups;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeGroupServicesResponse{" + "requestId=" + requestId + "\n" + "totalCount=" + totalCount + "\n" + "pageNumber=" + pageNumber + "\n" + "pageSize=" + pageSize
                + "\n" + "serviceGroups=" + serviceGroups + "\n" + "}";
    }

}
