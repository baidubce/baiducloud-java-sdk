package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalResultOutput {
    /**
     * 按评估器输出定义解析后的自定义输出，JSON字符串。
     */
    private String customOutputs;

    /**
     * 评估结论的总体说明。
     */
    private String explanation;

    /**
     * 评估过程说明，method=AGENT_AS_A_JUDGE时为Agent的推理过程。
     */
    private String process;

    public EvalResultOutput setCustomOutputs(String customOutputs) {
        this.customOutputs = customOutputs;
        return this;
    }

    public String getCustomOutputs() {
        return this.customOutputs;
    }

    public EvalResultOutput setExplanation(String explanation) {
        this.explanation = explanation;
        return this;
    }

    public String getExplanation() {
        return this.explanation;
    }

    public EvalResultOutput setProcess(String process) {
        this.process = process;
        return this;
    }

    public String getProcess() {
        return this.process;
    }

    @Override
    public String toString() {
        return "EvalResultOutput{" + "customOutputs=" + customOutputs + "\n" + "explanation=" + explanation + "\n" + "process=" + process + "\n" + "}";
    }

}