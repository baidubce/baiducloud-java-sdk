package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLogReduceSampleRequest extends BaseBceRequest {

    /**
    * 日志聚类任务 ID，即创建接口返回的 `result.id`
    */
    private String id;

    /**
    * 聚类模式，对应结果中的 `patterns[].pattern`。与 `patternRegexp` 二选一，至少传一个；只传 `pattern` 时由服务端按任务参数现算正则
    */
    private String pattern;

    /**
    * 反查原始日志用的正则，对应结果中的 `patterns[].pattern_regexp`。与 `pattern` 同时传时以 `patternRegexp` 为准
    */
    private String patternRegexp;

    /**
    * 起始时间，UTC 时间，ISO8601 格式，例如 `2026-08-26T05:13:38Z`，包含起始时间；不传时回退到聚类任务的时间范围
    */
    private String startDateTime;

    /**
    * 结束时间，UTC 时间，ISO8601 格式，例如 `2026-08-26T05:28:38Z`，不包含结束时间；不传时回退到聚类任务的时间范围
    */
    private String endDateTime;

    /**
    * 返回的样例条数，默认 20，最大 1000
    */
    private Integer limit;

    public String getId() {
        return id;
    }

    public DescribeLogReduceSampleRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getPattern() {
        return pattern;
    }

    public DescribeLogReduceSampleRequest setPattern(String pattern) {
        this.pattern = pattern;
        return this;
    }

    public String getPatternRegexp() {
        return patternRegexp;
    }

    public DescribeLogReduceSampleRequest setPatternRegexp(String patternRegexp) {
        this.patternRegexp = patternRegexp;
        return this;
    }

    public String getStartDateTime() {
        return startDateTime;
    }

    public DescribeLogReduceSampleRequest setStartDateTime(String startDateTime) {
        this.startDateTime = startDateTime;
        return this;
    }

    public String getEndDateTime() {
        return endDateTime;
    }

    public DescribeLogReduceSampleRequest setEndDateTime(String endDateTime) {
        this.endDateTime = endDateTime;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public DescribeLogReduceSampleRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

}
