package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEvaluationStrategyRequest extends BaseBceRequest {

    /**
    * 评估策略 ID。
    */
    private String id;

    /**
    * datasource
    */
    private Datasource datasource;

    public String getId() {
        return id;
    }

    public UpdateEvaluationStrategyRequest setId(String id) {
        this.id = id;
        return this;
    }

    public Datasource getDatasource() {
        return datasource;
    }

    public UpdateEvaluationStrategyRequest setDatasource(Datasource datasource) {
        this.datasource = datasource;
        return this;
    }

}
