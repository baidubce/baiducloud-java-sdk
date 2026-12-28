package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreatePipelineReq {
    /**
     * 数据处理管道名称。
     */
    private String name;

    /**
     * 过滤粒度，必填 SPAN 粒度为trace中任意span命中则命中 TRACE 粒度为trace需要命中。
     */
    private String granule;

    /**
     * 按应用名称过滤，选填，留空表示全部应用。
     */
    private List<String> serviceNames;

    /**
     * 按 BLS 检索语法过滤，选填，留空表示不过滤。
     */
    private String query;

    /**
     * 执行模式，必填，可选项为 CONTINUOUS - 持续执行 BACKFILL - 历史回溯。
     */
    private String mode;

    /**
     * mode=BACKFILL 时必填，UTC 时间。
     */
    private String beginTimestamp;

    /**
     * mode=BACKFILL 时必填，UTC 时间。
     */
    private String endTimestamp;

    /**
     * columnMapping
     */
    private Mapping columnMapping;

    public CreatePipelineReq setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public CreatePipelineReq setGranule(String granule) {
        this.granule = granule;
        return this;
    }

    public String getGranule() {
        return this.granule;
    }

    public CreatePipelineReq setServiceNames(List<String> serviceNames) {
        this.serviceNames = serviceNames;
        return this;
    }

    public List<String> getServiceNames() {
        return this.serviceNames;
    }

    public CreatePipelineReq setQuery(String query) {
        this.query = query;
        return this;
    }

    public String getQuery() {
        return this.query;
    }

    public CreatePipelineReq setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public CreatePipelineReq setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getBeginTimestamp() {
        return this.beginTimestamp;
    }

    public CreatePipelineReq setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return this.endTimestamp;
    }

    public CreatePipelineReq setColumnMapping(Mapping columnMapping) {
        this.columnMapping = columnMapping;
        return this;
    }

    public Mapping getColumnMapping() {
        return this.columnMapping;
    }

    @Override
    public String toString() {
        return "CreatePipelineReq{" + "name=" + name + "\n" + "granule=" + granule + "\n" + "serviceNames=" + serviceNames + "\n" + "query=" + query + "\n" + "mode=" + mode + "\n"
                + "beginTimestamp=" + beginTimestamp + "\n" + "endTimestamp=" + endTimestamp + "\n" + "columnMapping=" + columnMapping + "\n" + "}";
    }

}