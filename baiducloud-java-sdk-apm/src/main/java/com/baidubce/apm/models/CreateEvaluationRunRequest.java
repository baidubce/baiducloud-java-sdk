package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateEvaluationRunRequest extends BaseBceRequest {

    /**
    * 任务名称，最多128个字符，不能包含控制字符，首尾不能有空格，同一APM实例下唯一。
    */
    private String name;

    /**
    * 当前用户默认APM实例下的策略。
    */
    private String evaluationStrategyId;

    /**
    * 绑定评估器中存在LLM_AS_A_JUDGE时必填。引用可访问的LLM API。
    */
    private String llmApiId;

    /**
    * runStrategy
    */
    private EvalRunStrategy runStrategy;

    public String getName() {
        return name;
    }

    public CreateEvaluationRunRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getEvaluationStrategyId() {
        return evaluationStrategyId;
    }

    public CreateEvaluationRunRequest setEvaluationStrategyId(String evaluationStrategyId) {
        this.evaluationStrategyId = evaluationStrategyId;
        return this;
    }

    public String getLlmApiId() {
        return llmApiId;
    }

    public CreateEvaluationRunRequest setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public EvalRunStrategy getRunStrategy() {
        return runStrategy;
    }

    public CreateEvaluationRunRequest setRunStrategy(EvalRunStrategy runStrategy) {
        this.runStrategy = runStrategy;
        return this;
    }

}
