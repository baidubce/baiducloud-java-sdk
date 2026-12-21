package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryChatHistoryListResponse extends BaseBceResponse {

    /**
    * 记录状态：空串表示该会话不录制；RECORDED 表示可查；PURGED 表示已过保留期被清理。
    */
    private String historyStatus;

    /**
    * 记录列表，每项结构见 MessageResp。
    */
    @JsonProperty("list")
    private List<MessageResp> agentworksList;

    /**
    * 是否还有下一页。
    */
    private Boolean isTruncated;

    /**
    * 下一页游标。
    */
    private String nextMarker;

    public String getHistoryStatus() {
        return historyStatus;
    }

    public QueryChatHistoryListResponse setHistoryStatus(String historyStatus) {
        this.historyStatus = historyStatus;
        return this;
    }

    public List<MessageResp> getAgentworksList() {
        return agentworksList;
    }

    public QueryChatHistoryListResponse setAgentworksList(List<MessageResp> agentworksList) {
        this.agentworksList = agentworksList;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public QueryChatHistoryListResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public QueryChatHistoryListResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "QueryChatHistoryListResponse{" + "historyStatus=" + historyStatus + "\n" + "agentworksList=" + agentworksList + "\n" + "isTruncated=" + isTruncated + "\n"
                + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
