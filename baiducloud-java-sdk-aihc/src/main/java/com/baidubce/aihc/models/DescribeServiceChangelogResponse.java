package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceChangelogResponse extends BaseBceResponse {

    /**
    * 变更ID
    */
    private String changeId;

    /**
    * 前一条变更记录
    */
    private String prev;

    /**
    * 变更类型，1:创建 2:更新 3:扩缩容 4:流量接入变更
    */
    private Integer changeType;

    /**
    * 变更简短描述
    */
    private String description;

    /**
    * 操作人
    */
    private String creator;

    /**
    * 变更创建时间
    */
    private Integer createdAt;

    /**
    * 变更配置快照，值为JSON字符串，不是对象，也不是ServiceConf。按需对字符串再做一次JSON解析；内容可能含镜像凭证或敏感配置，请勿直接记录或外传
    */
    private String snapshot;

    /**
    * 请求唯一标识
    */
    private String requestId;

    public String getChangeId() {
        return changeId;
    }

    public DescribeServiceChangelogResponse setChangeId(String changeId) {
        this.changeId = changeId;
        return this;
    }

    public String getPrev() {
        return prev;
    }

    public DescribeServiceChangelogResponse setPrev(String prev) {
        this.prev = prev;
        return this;
    }

    public Integer getChangeType() {
        return changeType;
    }

    public DescribeServiceChangelogResponse setChangeType(Integer changeType) {
        this.changeType = changeType;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeServiceChangelogResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreator() {
        return creator;
    }

    public DescribeServiceChangelogResponse setCreator(String creator) {
        this.creator = creator;
        return this;
    }

    public Integer getCreatedAt() {
        return createdAt;
    }

    public DescribeServiceChangelogResponse setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getSnapshot() {
        return snapshot;
    }

    public DescribeServiceChangelogResponse setSnapshot(String snapshot) {
        this.snapshot = snapshot;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeServiceChangelogResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServiceChangelogResponse{" + "changeId=" + changeId + "\n" + "prev=" + prev + "\n" + "changeType=" + changeType + "\n" + "description=" + description
                + "\n" + "creator=" + creator + "\n" + "createdAt=" + createdAt + "\n" + "snapshot=" + snapshot + "\n" + "requestId=" + requestId + "\n" + "}";
    }

}
