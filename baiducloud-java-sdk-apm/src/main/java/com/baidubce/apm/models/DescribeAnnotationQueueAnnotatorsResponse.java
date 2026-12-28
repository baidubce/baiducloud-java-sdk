package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueueAnnotatorsResponse extends BaseBceResponse {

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
    * 取本队列每个已完成项的最近一次提交人，按 IAM 用户 ID 去重，按最近提交时间倒序排列 一次返回全部标注人，不分页。队列中没有标注人时返回 []。
    */
    private List<Annotators> annotators;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAnnotationQueueAnnotatorsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAnnotationQueueAnnotatorsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAnnotationQueueAnnotatorsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAnnotationQueueAnnotatorsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<Annotators> getAnnotators() {
        return annotators;
    }

    public DescribeAnnotationQueueAnnotatorsResponse setAnnotators(List<Annotators> annotators) {
        this.annotators = annotators;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAnnotationQueueAnnotatorsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "annotators=" + annotators + "\n" + "}";
    }

}
