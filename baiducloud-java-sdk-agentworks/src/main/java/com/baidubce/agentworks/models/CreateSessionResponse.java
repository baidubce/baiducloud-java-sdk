package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateSessionResponse extends BaseBceResponse {

    /**
    * 会话 ID，受理后已落库，可查询或删除。
    */
    private String sessionId;

    /**
    * 首次受理返回 CREATING；幂等重放返回该会话当前状态。
    */
    private String status;

    /**
    * 会话总 TTL 到期时间，Unix 毫秒时间戳，不是初始化完成的预计时间。
    */
    private Long expireAt;

    /**
    * 是否复用了同一幂等键对应的既有会话。
    */
    private Boolean reused;

    public String getSessionId() {
        return sessionId;
    }

    public CreateSessionResponse setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public CreateSessionResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public Long getExpireAt() {
        return expireAt;
    }

    public CreateSessionResponse setExpireAt(Long expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public Boolean getReused() {
        return reused;
    }

    public CreateSessionResponse setReused(Boolean reused) {
        this.reused = reused;
        return this;
    }

    @Override
    public String toString() {
        return "CreateSessionResponse{" + "sessionId=" + sessionId + "\n" + "status=" + status + "\n" + "expireAt=" + expireAt + "\n" + "reused=" + reused + "\n" + "}";
    }

}
