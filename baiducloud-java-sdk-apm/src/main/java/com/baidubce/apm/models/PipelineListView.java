package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PipelineListView {
    /**
     * 数据处理管道 ID。
     */
    private String id;

    /**
     * 数据处理管道名称。
     */
    private String name;

    /**
     * 执行状态为RUNNING / PAUSED / SUCCESS / FAILED / TERMINATED。
     */
    private String state;

    /**
     * 执行模式为CONTINUOUS / BACKFILL。
     */
    private String mode;

    /**
     * mode=BACKFILL 时返回。
     */
    private String beginTimestamp;

    /**
     * 结束时间，使用 UTC 时间。
     */
    private String endTimestamp;

    /**
     * 目标数据集信息。
     */
    private String datasetId;

    /**
     * 数据集名称。
     */
    private String datasetName;

    /**
     * 创建时间，使用 UTC 时间。
     */
    private String createdTimestamp;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    /**
     * 数据粒度。SPAN 表示按调用，TRACE 表示按链路。
     */
    private String granule;

    public PipelineListView setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public PipelineListView setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public PipelineListView setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public PipelineListView setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public PipelineListView setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getBeginTimestamp() {
        return this.beginTimestamp;
    }

    public PipelineListView setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return this.endTimestamp;
    }

    public PipelineListView setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getDatasetId() {
        return this.datasetId;
    }

    public PipelineListView setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }

    public String getDatasetName() {
        return this.datasetName;
    }

    public PipelineListView setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public PipelineListView setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public PipelineListView setGranule(String granule) {
        this.granule = granule;
        return this;
    }

    public String getGranule() {
        return this.granule;
    }

    @Override
    public String toString() {
        return "PipelineListView{" + "id=" + id + "\n" + "name=" + name + "\n" + "state=" + state + "\n" + "mode=" + mode + "\n" + "beginTimestamp=" + beginTimestamp + "\n"
                + "endTimestamp=" + endTimestamp + "\n" + "datasetId=" + datasetId + "\n" + "datasetName=" + datasetName + "\n" + "createdTimestamp=" + createdTimestamp + "\n"
                + "updatedTimestamp=" + updatedTimestamp + "\n" + "granule=" + granule + "\n" + "}";
    }

}