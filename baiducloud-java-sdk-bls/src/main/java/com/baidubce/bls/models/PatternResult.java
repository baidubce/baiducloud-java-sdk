package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PatternResult {
    /**
     * 本次聚类任务的模型 ID
     */
    @JsonProperty("model_id")
    private String modelId;

    /**
     * 分组聚类时的分组取值；未设置 `aggFields` 时为空串
     */
    @JsonProperty("label_concat")
    private String labelConcat;

    /**
     * 模式 ID，同一 `model_id` 与 `label_concat` 下唯一
     */
    @JsonProperty("pattern_id")
    private String patternId;

    /**
     * 聚类模式（模板），变量位为 `<*>` 或 `<NUM>`、`<IP>` 等掩码占位符
     */
    private String pattern;

    /**
     * 反查原始日志用的正则，可用于获取日志聚类样例日志
     */
    @JsonProperty("pattern_regexp")
    private String patternRegexp;

    /**
     * 该模式下的一条原始日志样例
     */
    @JsonProperty("data_sample")
    private String dataSample;

    /**
     * 该模式下的日志条数
     */
    @JsonProperty("event_num")
    private Long eventNum;

    /**
     * 该模式下最早日志时间（毫秒时间戳）
     */
    @JsonProperty("earliest_ts")
    private Long earliestTs;

    /**
     * 该模式下最晚日志时间（毫秒时间戳）
     */
    @JsonProperty("latest_ts")
    private Long latestTs;

    /**
     * 时间直方图，按 `key` 从小到大排列；`enableHist=false` 时不返回
     */
    private List<Bucket> hist;

    /**
     * varSummary
     */
    @JsonProperty("var_summary")
    private VarSummary varSummary;

    public PatternResult setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }

    public String getModelId() {
        return this.modelId;
    }

    public PatternResult setLabelConcat(String labelConcat) {
        this.labelConcat = labelConcat;
        return this;
    }

    public String getLabelConcat() {
        return this.labelConcat;
    }

    public PatternResult setPatternId(String patternId) {
        this.patternId = patternId;
        return this;
    }

    public String getPatternId() {
        return this.patternId;
    }

    public PatternResult setPattern(String pattern) {
        this.pattern = pattern;
        return this;
    }

    public String getPattern() {
        return this.pattern;
    }

    public PatternResult setPatternRegexp(String patternRegexp) {
        this.patternRegexp = patternRegexp;
        return this;
    }

    public String getPatternRegexp() {
        return this.patternRegexp;
    }

    public PatternResult setDataSample(String dataSample) {
        this.dataSample = dataSample;
        return this;
    }

    public String getDataSample() {
        return this.dataSample;
    }

    public PatternResult setEventNum(Long eventNum) {
        this.eventNum = eventNum;
        return this;
    }

    public Long getEventNum() {
        return this.eventNum;
    }

    public PatternResult setEarliestTs(Long earliestTs) {
        this.earliestTs = earliestTs;
        return this;
    }

    public Long getEarliestTs() {
        return this.earliestTs;
    }

    public PatternResult setLatestTs(Long latestTs) {
        this.latestTs = latestTs;
        return this;
    }

    public Long getLatestTs() {
        return this.latestTs;
    }

    public PatternResult setHist(List<Bucket> hist) {
        this.hist = hist;
        return this;
    }

    public List<Bucket> getHist() {
        return this.hist;
    }

    public PatternResult setVarSummary(VarSummary varSummary) {
        this.varSummary = varSummary;
        return this;
    }

    public VarSummary getVarSummary() {
        return this.varSummary;
    }

    @Override
    public String toString() {
        return "PatternResult{" + "modelId=" + modelId + "\n" + "labelConcat=" + labelConcat + "\n" + "patternId=" + patternId + "\n" + "pattern=" + pattern + "\n"
                + "patternRegexp=" + patternRegexp + "\n" + "dataSample=" + dataSample + "\n" + "eventNum=" + eventNum + "\n" + "earliestTs=" + earliestTs + "\n" + "latestTs="
                + latestTs + "\n" + "hist=" + hist + "\n" + "varSummary=" + varSummary + "\n" + "}";
    }

}