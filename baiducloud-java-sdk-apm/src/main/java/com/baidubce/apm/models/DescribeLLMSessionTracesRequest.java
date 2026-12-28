package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLLMSessionTracesRequest extends BaseBceRequest {

    /**
    * 查询开始时间，UTC，精确到秒，例如 2026-12-01T08:00:00Z。
    */
    private String beginDatetime;

    /**
    * 查询结束时间，UTC，格式与 beginDatetime 相同。建议晚于开始时间。
    */
    private String endDatetime;

    /**
    * 会话 ID，取自会话列表返回的 sessionId。本接口的请求字段以大写 ID 结尾。
    */
    private String sessionID;

    /**
    * 翻页游标。首页省略，后续页传入前一页返回的 nextMarker，并保持时间和筛选条件不变。
    */
    private String marker;

    public String getBeginDatetime() {
        return beginDatetime;
    }

    public DescribeLLMSessionTracesRequest setBeginDatetime(String beginDatetime) {
        this.beginDatetime = beginDatetime;
        return this;
    }

    public String getEndDatetime() {
        return endDatetime;
    }

    public DescribeLLMSessionTracesRequest setEndDatetime(String endDatetime) {
        this.endDatetime = endDatetime;
        return this;
    }

    public String getSessionID() {
        return sessionID;
    }

    public DescribeLLMSessionTracesRequest setSessionID(String sessionID) {
        this.sessionID = sessionID;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public DescribeLLMSessionTracesRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

}
