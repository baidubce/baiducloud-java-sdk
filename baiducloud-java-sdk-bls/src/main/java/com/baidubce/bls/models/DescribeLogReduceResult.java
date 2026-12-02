package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLogReduceResult {
    /**
     * 任务状态：`Running` / `Finished` / `Failed`
     */
    private String status;

    /**
     * 任务耗时（毫秒），任务运行中表示已运行时长
     */
    private Long taken;

    /**
     * task
     */
    private LogPatternTask task;

    /**
     * 聚类结果，按 `event_num` 降序排列；非 `Finished` 时为空数组
     */
    private List<PatternResult> patterns;

    /**
     * profiling
     */
    private ReduceProfiling profiling;

    /**
     * 失败错误码，仅 `status=Failed` 时返回；结果过期时为 `SaveResultFailed`
     */
    private String errorCode;

    /**
     * 失败原因，仅 `status=Failed` 或结果过期时返回
     */
    private String errorMsg;

    public DescribeLogReduceResult setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public DescribeLogReduceResult setTaken(Long taken) {
        this.taken = taken;
        return this;
    }

    public Long getTaken() {
        return this.taken;
    }

    public DescribeLogReduceResult setTask(LogPatternTask task) {
        this.task = task;
        return this;
    }

    public LogPatternTask getTask() {
        return this.task;
    }

    public DescribeLogReduceResult setPatterns(List<PatternResult> patterns) {
        this.patterns = patterns;
        return this;
    }

    public List<PatternResult> getPatterns() {
        return this.patterns;
    }

    public DescribeLogReduceResult setProfiling(ReduceProfiling profiling) {
        this.profiling = profiling;
        return this;
    }

    public ReduceProfiling getProfiling() {
        return this.profiling;
    }

    public DescribeLogReduceResult setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public DescribeLogReduceResult setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    @Override
    public String toString() {
        return "DescribeLogReduceResult{" + "status=" + status + "\n" + "taken=" + taken + "\n" + "task=" + task + "\n" + "patterns=" + patterns + "\n" + "profiling=" + profiling
                + "\n" + "errorCode=" + errorCode + "\n" + "errorMsg=" + errorMsg + "\n" + "}";
    }

}