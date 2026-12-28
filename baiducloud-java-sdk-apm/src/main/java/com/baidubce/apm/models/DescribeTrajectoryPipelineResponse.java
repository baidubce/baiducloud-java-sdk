package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeTrajectoryPipelineResponse extends BaseBceResponse {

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
    * trajectory采集任务状态，可选项为 RUNNING - 运行中 PAUSED - 暂停。
    */
    private String state;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeTrajectoryPipelineResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeTrajectoryPipelineResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeTrajectoryPipelineResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeTrajectoryPipelineResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeTrajectoryPipelineResponse setState(String state) {
        this.state = state;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeTrajectoryPipelineResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "state=" + state + "\n" + "}";
    }

}
