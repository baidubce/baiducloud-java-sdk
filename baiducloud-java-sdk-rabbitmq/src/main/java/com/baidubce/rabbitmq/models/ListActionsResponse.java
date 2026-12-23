package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListActionsResponse extends BaseBceResponse {

    /**
    * 本次请求传入的分页游标。请求中省略 `marker` 时不返回。
    */
    private String marker;

    /**
    * 是否还有下一页。为 `false` 时结束翻页。
    */
    private Boolean isTruncated;

    /**
    * 下一页的分页游标，仅在 `isTruncated` 为 `true` 时返回。
    */
    private String nextMarker;

    /**
    * 本次请求指定的每页数量上限，未指定时为 `1000`。
    */
    private Integer maxKeys;

    /**
    * 当前页的任务列表。没有匹配的记录时返回空数组。
    */
    private List<Action> actions;

    public String getMarker() {
        return marker;
    }

    public ListActionsResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Boolean getIsTruncated() {
        return isTruncated;
    }

    public ListActionsResponse setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListActionsResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public ListActionsResponse setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public List<Action> getActions() {
        return actions;
    }

    public ListActionsResponse setActions(List<Action> actions) {
        this.actions = actions;
        return this;
    }

    @Override
    public String toString() {
        return "ListActionsResponse{" + "marker=" + marker + "\n" + "isTruncated=" + isTruncated + "\n" + "nextMarker=" + nextMarker + "\n" + "maxKeys=" + maxKeys + "\n"
                + "actions=" + actions + "\n" + "}";
    }

}
