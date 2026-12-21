package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryASingleSessionResponse extends BaseBceResponse {

    /**
    * 会话 ID。
    */
    private String sessionId;

    /**
    * 会话归属的员工标识。
    */
    private String actorId;

    /**
    * 当前会话状态，含义同「查询会话列表」。
    */
    private String status;

    /**
    * 是否已结束，true 时不能继续对话。
    */
    private Boolean ended;

    /**
    * 结束原因，未结束时省略。
    */
    private String endReason;

    /**
    * 会话标题，尚无消息时为空串。
    */
    private String title;

    /**
    * 会话总 TTL 到期时间，Unix 毫秒时间戳。
    */
    private Long expireAt;

    /**
    * 会话创建时快照的 Agent 定义版本。
    */
    private Long specVersion;

    /**
    * 会话使用的定义版本是否已落后于 Agent 当前版本。
    */
    private Boolean stale;

    public String getSessionId() {
        return sessionId;
    }

    public QueryASingleSessionResponse setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getActorId() {
        return actorId;
    }

    public QueryASingleSessionResponse setActorId(String actorId) {
        this.actorId = actorId;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public QueryASingleSessionResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public Boolean getEnded() {
        return ended;
    }

    public QueryASingleSessionResponse setEnded(Boolean ended) {
        this.ended = ended;
        return this;
    }

    public String getEndReason() {
        return endReason;
    }

    public QueryASingleSessionResponse setEndReason(String endReason) {
        this.endReason = endReason;
        return this;
    }

    public String getTitle() {
        return title;
    }

    public QueryASingleSessionResponse setTitle(String title) {
        this.title = title;
        return this;
    }

    public Long getExpireAt() {
        return expireAt;
    }

    public QueryASingleSessionResponse setExpireAt(Long expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public Long getSpecVersion() {
        return specVersion;
    }

    public QueryASingleSessionResponse setSpecVersion(Long specVersion) {
        this.specVersion = specVersion;
        return this;
    }

    public Boolean getStale() {
        return stale;
    }

    public QueryASingleSessionResponse setStale(Boolean stale) {
        this.stale = stale;
        return this;
    }

    @Override
    public String toString() {
        return "QueryASingleSessionResponse{" + "sessionId=" + sessionId + "\n" + "actorId=" + actorId + "\n" + "status=" + status + "\n" + "ended=" + ended + "\n" + "endReason="
                + endReason + "\n" + "title=" + title + "\n" + "expireAt=" + expireAt + "\n" + "specVersion=" + specVersion + "\n" + "stale=" + stale + "\n" + "}";
    }

}
