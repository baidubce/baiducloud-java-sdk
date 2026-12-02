package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateLogReduceResult {
    /**
     * 聚类任务 ID，用于查询任务结果与样例日志
     */
    private String id;

    public CreateLogReduceResult setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return "CreateLogReduceResult{" + "id=" + id + "\n" + "}";
    }

}