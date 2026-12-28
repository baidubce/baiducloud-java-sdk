package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApmDescribeAlarmMetricsRequest extends BaseBceRequest {

    /**
    * locale
    */
    @JsonIgnore
    private String locale;

    /**
    * 报警事件 ID，可从 DescribeAlarms 的报警事件列表获取。
    */
    private String id;

    public String getLocale() {
        return locale;
    }

    public ApmDescribeAlarmMetricsRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }

    public String getId() {
        return id;
    }

    public ApmDescribeAlarmMetricsRequest setId(String id) {
        this.id = id;
        return this;
    }

}
