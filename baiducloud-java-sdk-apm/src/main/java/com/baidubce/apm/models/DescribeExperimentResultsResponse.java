package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentResultsResponse extends BaseBceResponse {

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
    * 实验结果列表。
    */
    private List<ExperimentResult> experimentResults;

    /**
    * 下一页游标，翻页时原样传给 marker。
    */
    private String nextMarker;

    /**
    * 是否还有下一页。
    */
    private Boolean isTruncated;

    /**
    * 符合条件的总数。
    */
    private Long totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeExperimentResultsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeExperimentResultsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeExperimentResultsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeExperimentResultsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<ExperimentResult> getExperimentResults() {
        return experimentResults;
    }

    public DescribeExperimentResultsResponse setExperimentResults(List<ExperimentResult> experimentResults) {
        this.experimentResults = experimentResults;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public DescribeExperimentResultsResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public DescribeExperimentResultsResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public Long getTotalCount() {
        return totalCount;
    }

    public DescribeExperimentResultsResponse setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeExperimentResultsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "experimentResults=" + experimentResults + "\n" + "nextMarker=" + nextMarker + "\n" + "isTruncated=" + isTruncated + "\n" + "totalCount=" + totalCount + "\n"
                + "}";
    }

}
