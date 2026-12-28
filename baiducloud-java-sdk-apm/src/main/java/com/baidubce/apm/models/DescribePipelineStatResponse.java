package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribePipelineStatResponse extends BaseBceResponse {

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
    * 输入行数。
    */
    private Long totalInputRows;

    /**
    * 写入行数。
    */
    private Long totalOutputRows;

    /**
    * 总处理数据量（字节）。
    */
    private Long totalOutputBytes;

    /**
    * 平均耗时（毫秒）。
    */
    private Long avgDurationMs;

    public Boolean getSuccess() {
        return success;
    }

    public DescribePipelineStatResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribePipelineStatResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribePipelineStatResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribePipelineStatResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public Long getTotalInputRows() {
        return totalInputRows;
    }

    public DescribePipelineStatResponse setTotalInputRows(Long totalInputRows) {
        this.totalInputRows = totalInputRows;
        return this;
    }

    public Long getTotalOutputRows() {
        return totalOutputRows;
    }

    public DescribePipelineStatResponse setTotalOutputRows(Long totalOutputRows) {
        this.totalOutputRows = totalOutputRows;
        return this;
    }

    public Long getTotalOutputBytes() {
        return totalOutputBytes;
    }

    public DescribePipelineStatResponse setTotalOutputBytes(Long totalOutputBytes) {
        this.totalOutputBytes = totalOutputBytes;
        return this;
    }

    public Long getAvgDurationMs() {
        return avgDurationMs;
    }

    public DescribePipelineStatResponse setAvgDurationMs(Long avgDurationMs) {
        this.avgDurationMs = avgDurationMs;
        return this;
    }

    @Override
    public String toString() {
        return "DescribePipelineStatResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "totalInputRows=" + totalInputRows + "\n" + "totalOutputRows=" + totalOutputRows + "\n" + "totalOutputBytes=" + totalOutputBytes + "\n" + "avgDurationMs="
                + avgDurationMs + "\n" + "}";
    }

}
