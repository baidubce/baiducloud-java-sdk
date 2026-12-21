package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SessionBriefResp {
    /**
     * 会话 ID。
     */
    private String sessionId;

    /**
     * 会话标题，尚未生成时为空串。
     */
    private String title;

    /**
     * 所属 Agent 资源 ID（ag- 前缀），建会话时记录。
     */
    private String agentId;

    /**
     * 会话归属的员工标识。
     */
    private String actorId;

    /**
     * NORMAL 或 DEBUG。
     */
    private String sessionType;

    /**
     * CREATING、RUNNING、PAUSED、HIBERNATED、PROVISIONING、FAILED、ENDED。判断是否结束须同时检查 ended。
     */
    private String status;

    /**
     * 结束原因，活跃会话为空串。取值见「查询会话列表」的结束原因表。
     */
    private String endReason;

    /**
     * 是否已结束或已回收。
     */
    private Boolean ended;

    /**
     * 会话创建时快照的 Agent 定义版本。
     */
    private Long specVersion;

    /**
     * 聊天记录录制状态：空串表示未录制，RECORDED 表示可查。
     */
    private String historyStatus;

    /**
     * 创建时间，RFC3339 UTC。
     */
    private String createTime;

    /**
     * 最后活跃时间，RFC3339 UTC，可用于计算空闲时长。
     */
    private String lastActiveTime;

    /**
     * 当前状态的调度截止时间，不代表会话总 TTL。
     */
    private String expireTime;

    /**
     * 内核类型。
     */
    private String harnessType;

    /**
     * 会话所用的沙箱平台。
     */
    private String sandboxPlatform;

    public SessionBriefResp setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public SessionBriefResp setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public SessionBriefResp setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getAgentId() {
        return this.agentId;
    }

    public SessionBriefResp setActorId(String actorId) {
        this.actorId = actorId;
        return this;
    }

    public String getActorId() {
        return this.actorId;
    }

    public SessionBriefResp setSessionType(String sessionType) {
        this.sessionType = sessionType;
        return this;
    }

    public String getSessionType() {
        return this.sessionType;
    }

    public SessionBriefResp setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public SessionBriefResp setEndReason(String endReason) {
        this.endReason = endReason;
        return this;
    }

    public String getEndReason() {
        return this.endReason;
    }

    public SessionBriefResp setEnded(Boolean ended) {
        this.ended = ended;
        return this;
    }

    public Boolean getEnded() {
        return this.ended;
    }

    public SessionBriefResp setSpecVersion(Long specVersion) {
        this.specVersion = specVersion;
        return this;
    }

    public Long getSpecVersion() {
        return this.specVersion;
    }

    public SessionBriefResp setHistoryStatus(String historyStatus) {
        this.historyStatus = historyStatus;
        return this;
    }

    public String getHistoryStatus() {
        return this.historyStatus;
    }

    public SessionBriefResp setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public SessionBriefResp setLastActiveTime(String lastActiveTime) {
        this.lastActiveTime = lastActiveTime;
        return this;
    }

    public String getLastActiveTime() {
        return this.lastActiveTime;
    }

    public SessionBriefResp setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    public SessionBriefResp setHarnessType(String harnessType) {
        this.harnessType = harnessType;
        return this;
    }

    public String getHarnessType() {
        return this.harnessType;
    }

    public SessionBriefResp setSandboxPlatform(String sandboxPlatform) {
        this.sandboxPlatform = sandboxPlatform;
        return this;
    }

    public String getSandboxPlatform() {
        return this.sandboxPlatform;
    }

    @Override
    public String toString() {
        return "SessionBriefResp{" + "sessionId=" + sessionId + "\n" + "title=" + title + "\n" + "agentId=" + agentId + "\n" + "actorId=" + actorId + "\n" + "sessionType="
                + sessionType + "\n" + "status=" + status + "\n" + "endReason=" + endReason + "\n" + "ended=" + ended + "\n" + "specVersion=" + specVersion + "\n"
                + "historyStatus=" + historyStatus + "\n" + "createTime=" + createTime + "\n" + "lastActiveTime=" + lastActiveTime + "\n" + "expireTime=" + expireTime + "\n"
                + "harnessType=" + harnessType + "\n" + "sandboxPlatform=" + sandboxPlatform + "\n" + "}";
    }

}