package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalResultDataSource {
    /**
     * 数据来源，可选项为 TRACE - 链路 TRAJECTORY - 轨迹 LOG - 日志 DATASET - 数据集。
     */
    private String source;

    /**
     * 数据粒度，可选项为 TRACE - 单轮对话 SESSION - 多轮会话。
     */
    private String granule;

    public EvalResultDataSource setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public EvalResultDataSource setGranule(String granule) {
        this.granule = granule;
        return this;
    }

    public String getGranule() {
        return this.granule;
    }

    @Override
    public String toString() {
        return "EvalResultDataSource{" + "source=" + source + "\n" + "granule=" + granule + "\n" + "}";
    }

}