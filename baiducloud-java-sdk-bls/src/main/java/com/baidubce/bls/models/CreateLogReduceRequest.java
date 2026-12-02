package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateLogReduceRequest extends BaseBceRequest {

    /**
    * 日志组名称，默认 `default`
    */
    private String project;

    /**
    * 日志集名称
    */
    private String logstoreName;

    /**
    * 日志流名称，只支持一个，不传表示不限日志流
    */
    private String logStreamName;

    /**
    * 检索语句，只取竖线之前的 match 部分用于采样。不以 `match` 开头时由服务端补上 `match `；不传或传纯 `select` 语句时等价于 `match *`
    */
    private String query;

    /**
    * 参与聚类的字段，多个字段按一个空格拼接成一行文本后聚类。不传或为空时默认 `["@raw"]`，即聚类整条日志原文。`@raw` 不能与其他字段同时出现
    */
    private List<String> sourceFields;

    /**
    * 分组字段，先按取值分组再分别聚类，最多 3 个
    */
    private List<String> aggFields;

    /**
    * 起始时间，UTC 时间，ISO8601 格式，例如 `2026-08-26T05:13:38.000Z`，包含起始时间
    */
    private String from;

    /**
    * 结束时间，UTC 时间，ISO8601 格式，不包含结束时间，必须晚于 `from`
    */
    private String to;

    /**
    * 聚类模型参数，全部可选，结构见 [ReduceParams](./创建日志聚类任务-模型.md#ReduceParams)
    */
    private Object params;

    public String getProject() {
        return project;
    }

    public CreateLogReduceRequest setProject(String project) {
        this.project = project;
        return this;
    }

    public String getLogstoreName() {
        return logstoreName;
    }

    public CreateLogReduceRequest setLogstoreName(String logstoreName) {
        this.logstoreName = logstoreName;
        return this;
    }

    public String getLogStreamName() {
        return logStreamName;
    }

    public CreateLogReduceRequest setLogStreamName(String logStreamName) {
        this.logStreamName = logStreamName;
        return this;
    }

    public String getQuery() {
        return query;
    }

    public CreateLogReduceRequest setQuery(String query) {
        this.query = query;
        return this;
    }

    public List<String> getSourceFields() {
        return sourceFields;
    }

    public CreateLogReduceRequest setSourceFields(List<String> sourceFields) {
        this.sourceFields = sourceFields;
        return this;
    }

    public List<String> getAggFields() {
        return aggFields;
    }

    public CreateLogReduceRequest setAggFields(List<String> aggFields) {
        this.aggFields = aggFields;
        return this;
    }

    public String getFrom() {
        return from;
    }

    public CreateLogReduceRequest setFrom(String from) {
        this.from = from;
        return this;
    }

    public String getTo() {
        return to;
    }

    public CreateLogReduceRequest setTo(String to) {
        this.to = to;
        return this;
    }

    public Object getParams() {
        return params;
    }

    public CreateLogReduceRequest setParams(Object params) {
        this.params = params;
        return this;
    }

}
