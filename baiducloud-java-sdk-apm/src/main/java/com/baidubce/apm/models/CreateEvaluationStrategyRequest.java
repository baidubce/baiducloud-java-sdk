package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateEvaluationStrategyRequest extends BaseBceRequest {

    /**
    * 策略名称，最多128个字符，不能包含控制字符，首尾不能有空格，同一APM实例下唯一。
    */
    private String name;

    /**
    * 策略描述。
    */
    private String description;

    /**
    * datasource
    */
    private EvalDatasource datasource;

    /**
    * 绑定的评估器，1~20个，不能重复。
    */
    private List<EvaluatorReference> evaluators;

    public String getName() {
        return name;
    }

    public CreateEvaluationStrategyRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateEvaluationStrategyRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public EvalDatasource getDatasource() {
        return datasource;
    }

    public CreateEvaluationStrategyRequest setDatasource(EvalDatasource datasource) {
        this.datasource = datasource;
        return this;
    }

    public List<EvaluatorReference> getEvaluators() {
        return evaluators;
    }

    public CreateEvaluationStrategyRequest setEvaluators(List<EvaluatorReference> evaluators) {
        this.evaluators = evaluators;
        return this;
    }

}
