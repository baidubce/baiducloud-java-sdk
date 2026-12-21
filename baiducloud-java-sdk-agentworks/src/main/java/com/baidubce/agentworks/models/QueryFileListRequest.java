package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryFileListRequest extends BaseBceRequest {

    /**
    * 来源：agent_output 或 user_upload；空表示全部。
    */
    private String source;

    /**
    * 按 Agent 过滤。
    */
    private String agentId;

    /**
    * 按会话过滤。
    */
    private String sessionId;

    /**
    * 按文件 ID 精确匹配。
    */
    private String fileId;

    /**
    * 按文件名最左前缀匹配，不超过 255 字符。
    */
    private String name;

    /**
    * 页码，默认 1；负数返回 400。
    */
    private Integer pageNo;

    /**
    * 每页条数，默认 20，上限 100；负数或超限返回 400。
    */
    private Integer pageSize;

    public String getSource() {
        return source;
    }

    public QueryFileListRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getAgentId() {
        return agentId;
    }

    public QueryFileListRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getSessionId() {
        return sessionId;
    }

    public QueryFileListRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getFileId() {
        return fileId;
    }

    public QueryFileListRequest setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }

    public String getName() {
        return name;
    }

    public QueryFileListRequest setName(String name) {
        this.name = name;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public QueryFileListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public QueryFileListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
