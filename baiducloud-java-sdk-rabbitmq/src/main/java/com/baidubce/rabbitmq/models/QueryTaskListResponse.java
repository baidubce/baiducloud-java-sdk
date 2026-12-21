package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTaskListResponse extends BaseBceResponse {

    /**
    * 本页起始任务 ID。首个请求省略 `marker` 时，此字段不返回。
    */
    private String marker;

    /**
    * 是否还有下一页。
    */
    private Boolean isTruncated;

    /**
    * 下一页第一条记录的任务 ID，仅在 `isTruncated` 为 `true` 时返回。
    */
    private String nextMarker;

    /**
    * 本次请求的每页数量上限。
    */
    private Integer maxKeys;

    /**
    * 当前页的任务列表。没有匹配的记录时返回空数组。
    */
    private List<Object> actions;

    public String getMarker() {
        return marker;
    }

    public QueryTaskListResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public QueryTaskListResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public QueryTaskListResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public QueryTaskListResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public List<Object> getActions() {
        return actions;
    }

    public QueryTaskListResponse setActions(List<Object> actions) {
        this.actions = actions;
        return this;
    }

    @Override
    public String toString() {
        return "QueryTaskListResponse{" + "marker=" + marker + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "maxKeys=" + maxKeys + "\n"
                + "actions=" + actions + "\n" + "}";
    }

}
