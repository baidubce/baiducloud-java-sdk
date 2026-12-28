package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceLogsRequest extends BaseBceRequest {

    /**
    * 服务ID
    */
    private String serviceId;

    /**
    * 实例ID，即拉取服务pod列表返回的instanceId
    */
    private String instanceId;

    /**
    * 日志的起始时间，RFC3339格式，例如：2026-03-20T01:40:35Z
    */
    private String startTime;

    /**
    * 日志的结束时间，RFC3339格式，例如：2026-03-27T01:40:35Z。不能早于startTime
    */
    private String endTime;

    /**
    * 关键字，按完整词匹配日志原文，不做子串匹配；例如keywords=probe匹配不到日志中的/ducc-sbx-probe-1。支持*和?通配符，但不能放在开头或结尾；至少包含一个字母或数字
    */
    private String keywords;

    /**
    * 按时间排序，asc或desc，默认desc
    */
    private String sort;

    /**
    * 返回的最大行数，不能为负数；不填、为0或大于100时按100返回
    */
    private Integer maxLines;

    /**
    * 分页标识。第一次请求不填；如果返回的nextMarker不为空，将其作为marker再次请求以获取后续日志，直到nextMarker为空
    */
    private String marker;

    public String getServiceId() {
        return serviceId;
    }

    public DescribeServiceLogsRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public DescribeServiceLogsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getStartTime() {
        return startTime;
    }

    public DescribeServiceLogsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public DescribeServiceLogsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getKeywords() {
        return keywords;
    }

    public DescribeServiceLogsRequest setKeywords(String keywords) {
        this.keywords = keywords;
        return this;
    }

    public String getSort() {
        return sort;
    }

    public DescribeServiceLogsRequest setSort(String sort) {
        this.sort = sort;
        return this;
    }

    public Integer getMaxLines() {
        return maxLines;
    }

    public DescribeServiceLogsRequest setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public DescribeServiceLogsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

}
