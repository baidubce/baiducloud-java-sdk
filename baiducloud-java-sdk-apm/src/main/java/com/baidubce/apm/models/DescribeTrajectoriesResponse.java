package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeTrajectoriesResponse extends BaseBceResponse {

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
    * 轨迹列表。采集到有效轨迹内容时，列表项的 trajectory 字段返回 ATIF 格式的轨迹对象，包含 Agent 信息、执行步骤和汇总指标。未采集到有效内容时省略该字段。
    */
    private List<TrajectoryView> trajectories;

    /**
    * 下一页游标，翻页时原样传给 marker。
    */
    private String nextMarker;

    /**
    * 是否还有下一页。
    */
    private Boolean isTruncated;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeTrajectoriesResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeTrajectoriesResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeTrajectoriesResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeTrajectoriesResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<TrajectoryView> getTrajectories() {
        return trajectories;
    }

    public DescribeTrajectoriesResponse setTrajectories(List<TrajectoryView> trajectories) {
        this.trajectories = trajectories;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public DescribeTrajectoriesResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public DescribeTrajectoriesResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeTrajectoriesResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "trajectories=" + trajectories + "\n" + "nextMarker=" + nextMarker + "\n" + "isTruncated=" + isTruncated + "\n" + "}";
    }

}
