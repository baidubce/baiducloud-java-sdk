package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeScoreConfigsResponse extends BaseBceResponse {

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
    * 匹配的评分项配置列表。
    */
    private List<ScoreConfig> configs;

    /**
    * 页码，从 1 开始。
    */
    private Integer pageNo;

    /**
    * 每页条数。
    */
    private Integer pageSize;

    /**
    * 当前可见且满足全部筛选条件的配置数，按分页前的结果计算。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeScoreConfigsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeScoreConfigsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeScoreConfigsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeScoreConfigsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<ScoreConfig> getConfigs() {
        return configs;
    }

    public DescribeScoreConfigsResponse setConfigs(List<ScoreConfig> configs) {
        this.configs = configs;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeScoreConfigsResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeScoreConfigsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeScoreConfigsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeScoreConfigsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "configs="
                + configs + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
