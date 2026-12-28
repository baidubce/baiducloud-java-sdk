package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluatorTagsResponse extends BaseBceResponse {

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
    * 标签列表，按评估器数量降序，数量相同按标签名称升序。
    */
    private List<EvaluatorTag> tags;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量。
    */
    private Integer pageSize;

    /**
    * 总数量。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluatorTagsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluatorTagsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluatorTagsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluatorTagsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<EvaluatorTag> getTags() {
        return tags;
    }

    public DescribeEvaluatorTagsResponse setTags(List<EvaluatorTag> tags) {
        this.tags = tags;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluatorTagsResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluatorTagsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeEvaluatorTagsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluatorTagsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "tags="
                + tags + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
