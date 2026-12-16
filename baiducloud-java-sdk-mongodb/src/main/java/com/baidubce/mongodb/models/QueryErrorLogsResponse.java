package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryErrorLogsResponse extends BaseBceResponse {

    /**
    * 错误日志记录列表。
    */
    private List<ErrorLogRecord> result;

    /**
    * 是否还有后续数据。true 表示结果被截断，需继续分页查询。
    */
    private Boolean truncated;

    /**
    * 当前请求使用的分页游标。
    */
    private String marker;

    /**
    * 下一页分页游标；truncated 为 true 时用于下一次请求的 marker。
    */
    private String nextMarker;

    public List<ErrorLogRecord> getResult() {
        return result;
    }

    public QueryErrorLogsResponse setResult(List<ErrorLogRecord> result) {
        this.result = result;
        return this;
    }

    public Boolean getTruncated() {
        return truncated;
    }

    public QueryErrorLogsResponse setTruncated(Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public QueryErrorLogsResponse setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public QueryErrorLogsResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "QueryErrorLogsResponse{" + "result=" + result + "\n" + "truncated=" + truncated + "\n" + "marker=" + marker + "\n" + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
