package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryAuditLogRecordsResponse extends BaseBceResponse {

    /**
    * 审计日志记录列表
    */
    private List<String> logs;

    /**
    * 操作名称
    */
    @JsonProperty("logs[].opName")
    private String logsOpName;

    /**
    * 数据库名称
    */
    @JsonProperty("logs[].dbName")
    private String logsDbName;

    /**
    * 集合名称
    */
    @JsonProperty("logs[].collName")
    private String logsCollName;

    /**
    * 操作用户名
    */
    @JsonProperty("logs[].userName")
    private String logsUserName;

    /**
    * 操作详情
    */
    @JsonProperty("logs[].opDetail")
    private String logsOpDetail;

    /**
    * 来源 IP
    */
    @JsonProperty("logs[].remoteIp")
    private String logsRemoteIp;

    /**
    * 操作时间
    */
    @JsonProperty("logs[].opTime")
    private String logsOpTime;

    /**
    * 列统计数据（用于前端筛选展示）
    */
    private List<String> columnStatistics;

    public List<String> getLogs() {
        return logs;
    }

    public QueryAuditLogRecordsResponse setLogs(List<String> logs) {
        this.logs = logs;
        return this;
    }

    public String getLogsOpName() {
        return logsOpName;
    }

    public QueryAuditLogRecordsResponse setLogsOpName(String logsOpName) {
        this.logsOpName = logsOpName;
        return this;
    }

    public String getLogsDbName() {
        return logsDbName;
    }

    public QueryAuditLogRecordsResponse setLogsDbName(String logsDbName) {
        this.logsDbName = logsDbName;
        return this;
    }

    public String getLogsCollName() {
        return logsCollName;
    }

    public QueryAuditLogRecordsResponse setLogsCollName(String logsCollName) {
        this.logsCollName = logsCollName;
        return this;
    }

    public String getLogsUserName() {
        return logsUserName;
    }

    public QueryAuditLogRecordsResponse setLogsUserName(String logsUserName) {
        this.logsUserName = logsUserName;
        return this;
    }

    public String getLogsOpDetail() {
        return logsOpDetail;
    }

    public QueryAuditLogRecordsResponse setLogsOpDetail(String logsOpDetail) {
        this.logsOpDetail = logsOpDetail;
        return this;
    }

    public String getLogsRemoteIp() {
        return logsRemoteIp;
    }

    public QueryAuditLogRecordsResponse setLogsRemoteIp(String logsRemoteIp) {
        this.logsRemoteIp = logsRemoteIp;
        return this;
    }

    public String getLogsOpTime() {
        return logsOpTime;
    }

    public QueryAuditLogRecordsResponse setLogsOpTime(String logsOpTime) {
        this.logsOpTime = logsOpTime;
        return this;
    }

    public List<String> getColumnStatistics() {
        return columnStatistics;
    }

    public QueryAuditLogRecordsResponse setColumnStatistics(List<String> columnStatistics) {
        this.columnStatistics = columnStatistics;
        return this;
    }

    @Override
    public String toString() {
        return "QueryAuditLogRecordsResponse{" + "logs=" + logs + "\n" + "logsOpName=" + logsOpName + "\n" + "logsDbName=" + logsDbName + "\n" + "logsCollName=" + logsCollName
                + "\n" + "logsUserName=" + logsUserName + "\n" + "logsOpDetail=" + logsOpDetail + "\n" + "logsRemoteIp=" + logsRemoteIp + "\n" + "logsOpTime=" + logsOpTime + "\n"
                + "columnStatistics=" + columnStatistics + "\n" + "}";
    }

}
