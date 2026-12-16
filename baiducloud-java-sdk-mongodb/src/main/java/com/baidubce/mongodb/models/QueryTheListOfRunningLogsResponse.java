package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTheListOfRunningLogsResponse extends BaseBceResponse {

    /**
    * 由运行日志文件组成的数组
    */
    private List<LogFile> logs;

    public List<LogFile> getLogs() {
        return logs;
    }

    public QueryTheListOfRunningLogsResponse setLogs(List<LogFile> logs) {
        this.logs = logs;
        return this;
    }

    @Override
    public String toString() {
        return "QueryTheListOfRunningLogsResponse{" + "logs=" + logs + "\n" + "}";
    }

}
