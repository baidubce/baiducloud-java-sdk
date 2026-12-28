package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLLMSessionTracesResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 失败时返回的错误说明。
    */
    private String message;

    /**
    * 失败时返回的请求 ID，可用于排查问题。
    */
    private String requestId;

    /**
    * 当前页的 Trace，按时间升序排列。
    */
    private List<LLMSessionTraceItem> traces;

    /**
    * 是否还有下一页。为 true 时使用 nextMarker 继续查询。
    */
    private Boolean isTruncated;

    /**
    * 下一页游标。没有下一页时无需使用。
    */
    private String nextMarker;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeLLMSessionTracesResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeLLMSessionTracesResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeLLMSessionTracesResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeLLMSessionTracesResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<LLMSessionTraceItem> getTraces() {
        return traces;
    }

    public DescribeLLMSessionTracesResponse setTraces(List<LLMSessionTraceItem> traces) {
        this.traces = traces;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public DescribeLLMSessionTracesResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public DescribeLLMSessionTracesResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeLLMSessionTracesResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "traces=" + traces + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
