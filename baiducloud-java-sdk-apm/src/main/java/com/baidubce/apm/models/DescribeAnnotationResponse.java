package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationResponse extends BaseBceResponse {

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
    * annotation
    */
    private Annotation annotation;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAnnotationResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAnnotationResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAnnotationResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAnnotationResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public Annotation getAnnotation() {
        return annotation;
    }

    public DescribeAnnotationResponse setAnnotation(Annotation annotation) {
        this.annotation = annotation;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAnnotationResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "annotation="
                + annotation + "\n" + "}";
    }

}
