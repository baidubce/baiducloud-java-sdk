package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReduceProfiling {
    /**
     * 任务总耗时（毫秒），与顶层 `taken` 同源
     */
    private Long takenMillis;

    /**
     * 取数（采样查询）耗时（毫秒）
     */
    private Long fetchMillis;

    /**
     * 聚类（训练、匹配、聚合）耗时（毫秒）
     */
    private Long reduceMillis;

    /**
     * 参与训练的行数
     */
    private Long trainRows;

    /**
     * 参与匹配的行数
     */
    private Long analyzedRows;

    /**
     * 成功匹配到模板的行数
     */
    private Long matchedRows;

    /**
     * 聚类覆盖率，即 `matchedRows / analyzedRows`，范围 0 到 1
     */
    private Double matchedRatio;

    /**
     * 模型中的模板总数，可能大于返回的 pattern 数（结果会被 `maxPatterns` 或 `minEventNum` 截断）
     */
    private Integer clusterCount;

    /**
     * 实际返回的 pattern 数
     */
    private Integer patternCount;

    /**
     * 是否因 `maxPatterns` 截断过
     */
    private Boolean truncated;

    /**
     * 本次实际生效的相似度阈值
     */
    private Double simTh;

    /**
     * 时间直方图的实际分桶粒度（毫秒）
     */
    private Long histIntervalMillis;

    /**
     * 聚类内部各阶段耗时明细，按总耗时降序排列
     */
    private List<ProfilingSection> sections;

    public ReduceProfiling setTakenMillis(Long takenMillis) {
        this.takenMillis = takenMillis;
        return this;
    }

    public Long getTakenMillis() {
        return this.takenMillis;
    }

    public ReduceProfiling setFetchMillis(Long fetchMillis) {
        this.fetchMillis = fetchMillis;
        return this;
    }

    public Long getFetchMillis() {
        return this.fetchMillis;
    }

    public ReduceProfiling setReduceMillis(Long reduceMillis) {
        this.reduceMillis = reduceMillis;
        return this;
    }

    public Long getReduceMillis() {
        return this.reduceMillis;
    }

    public ReduceProfiling setTrainRows(Long trainRows) {
        this.trainRows = trainRows;
        return this;
    }

    public Long getTrainRows() {
        return this.trainRows;
    }

    public ReduceProfiling setAnalyzedRows(Long analyzedRows) {
        this.analyzedRows = analyzedRows;
        return this;
    }

    public Long getAnalyzedRows() {
        return this.analyzedRows;
    }

    public ReduceProfiling setMatchedRows(Long matchedRows) {
        this.matchedRows = matchedRows;
        return this;
    }

    public Long getMatchedRows() {
        return this.matchedRows;
    }

    public ReduceProfiling setMatchedRatio(Double matchedRatio) {
        this.matchedRatio = matchedRatio;
        return this;
    }

    public Double getMatchedRatio() {
        return this.matchedRatio;
    }

    public ReduceProfiling setClusterCount(Integer clusterCount) {
        this.clusterCount = clusterCount;
        return this;
    }

    public Integer getClusterCount() {
        return this.clusterCount;
    }

    public ReduceProfiling setPatternCount(Integer patternCount) {
        this.patternCount = patternCount;
        return this;
    }

    public Integer getPatternCount() {
        return this.patternCount;
    }

    public ReduceProfiling setTruncated(Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public Boolean getTruncated() {
        return this.truncated;
    }

    public ReduceProfiling setSimTh(Double simTh) {
        this.simTh = simTh;
        return this;
    }

    public Double getSimTh() {
        return this.simTh;
    }

    public ReduceProfiling setHistIntervalMillis(Long histIntervalMillis) {
        this.histIntervalMillis = histIntervalMillis;
        return this;
    }

    public Long getHistIntervalMillis() {
        return this.histIntervalMillis;
    }

    public ReduceProfiling setSections(List<ProfilingSection> sections) {
        this.sections = sections;
        return this;
    }

    public List<ProfilingSection> getSections() {
        return this.sections;
    }

    @Override
    public String toString() {
        return "ReduceProfiling{" + "takenMillis=" + takenMillis + "\n" + "fetchMillis=" + fetchMillis + "\n" + "reduceMillis=" + reduceMillis + "\n" + "trainRows=" + trainRows
                + "\n" + "analyzedRows=" + analyzedRows + "\n" + "matchedRows=" + matchedRows + "\n" + "matchedRatio=" + matchedRatio + "\n" + "clusterCount=" + clusterCount
                + "\n" + "patternCount=" + patternCount + "\n" + "truncated=" + truncated + "\n" + "simTh=" + simTh + "\n" + "histIntervalMillis=" + histIntervalMillis + "\n"
                + "sections=" + sections + "\n" + "}";
    }

}