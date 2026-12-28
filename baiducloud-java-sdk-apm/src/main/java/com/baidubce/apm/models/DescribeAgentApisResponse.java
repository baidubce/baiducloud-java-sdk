package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAgentApisResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

    /**
    * 当前页的 Agent 服务。
    */
    private List<AgentApiInfo> agents;

    /**
    * 页码，从 1 开始。
    */
    private Integer pageNo;

    /**
    * 每页返回数量，范围为 1 至 100。
    */
    private Integer pageSize;

    /**
    * 符合条件的服务总数。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAgentApisResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAgentApisResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAgentApisResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAgentApisResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<AgentApiInfo> getAgents() {
        return agents;
    }

    public DescribeAgentApisResponse setAgents(List<AgentApiInfo> agents) {
        this.agents = agents;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeAgentApisResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeAgentApisResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeAgentApisResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAgentApisResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "agents="
                + agents + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
