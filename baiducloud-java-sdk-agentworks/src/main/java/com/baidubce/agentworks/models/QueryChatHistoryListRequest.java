package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryChatHistoryListRequest extends BaseBceRequest {

    /**
    * 会话 ID。
    */
    private String sessionId;

    /**
    * 上一页返回的 nextMarker，首页不传。
    */
    private String marker;

    /**
    * 单页条数，1~200，默认 50。
    */
    private Integer maxKeys;

    /**
    * asc 或 desc，默认 desc（从最新开始）。
    */
    private String order;

    /**
    * 只返回指定类型，不传表示全部。可选值见下方记录类型表。
    */
    private List<String> kinds;

    public String getSessionId() {
        return sessionId;
    }

    public QueryChatHistoryListRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public QueryChatHistoryListRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public QueryChatHistoryListRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public QueryChatHistoryListRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public List<String> getKinds() {
        return kinds;
    }

    public QueryChatHistoryListRequest setKinds(List<String> kinds) {
        this.kinds = kinds;
        return this;
    }

}
