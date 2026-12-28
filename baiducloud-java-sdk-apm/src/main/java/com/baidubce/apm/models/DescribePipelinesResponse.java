package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribePipelinesResponse extends BaseBceResponse {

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
    * 数据处理管道列表。
    */
    private List<PipelineListView> pipelines;

    /**
    * 页码，从 1 开始。
    */
    private Integer pageNo;

    /**
    * 每页条数。
    */
    private Integer pageSize;

    /**
    * 符合条件的总数。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribePipelinesResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribePipelinesResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribePipelinesResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribePipelinesResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<PipelineListView> getPipelines() {
        return pipelines;
    }

    public DescribePipelinesResponse setPipelines(List<PipelineListView> pipelines) {
        this.pipelines = pipelines;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribePipelinesResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribePipelinesResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribePipelinesResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribePipelinesResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "pipelines="
                + pipelines + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
