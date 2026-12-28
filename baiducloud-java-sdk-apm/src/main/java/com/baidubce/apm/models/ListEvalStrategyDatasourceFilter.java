package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListEvalStrategyDatasourceFilter {
    /**
     * 按数据粒度筛选，选填，可选项为 TRACE - 单轮对话 SESSION - 多轮会话。
     */
    private String granule;

    public ListEvalStrategyDatasourceFilter setGranule(String granule) {
        this.granule = granule;
        return this;
    }

    public String getGranule() {
        return this.granule;
    }

    @Override
    public String toString() {
        return "ListEvalStrategyDatasourceFilter{" + "granule=" + granule + "\n" + "}";
    }

}