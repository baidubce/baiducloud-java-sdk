package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationResultResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

    /**
    * 评估结果 ID。
    */
    private String id;

    /**
    * 归属评估任务ID。
    */
    private String evaluationRunId;

    /**
    * 归属评估策略ID。
    */
    private String evaluationStrategyId;

    /**
    * 评估器ID。
    */
    private String evaluatorId;

    /**
    * 评估器名称。
    */
    private String evaluatorName;

    /**
    * 评估状态，可选项为 SUCCESS - 成功 FAILED - 失败。
    */
    private String state;

    /**
    * 处于当前状态的原因，评估失败时为失败原因。
    */
    private String stateReason;

    /**
    * 得分类型。NUMBER 为数值，BOOLEAN 为布尔，ENUM 为枚举。
    */
    private String scoreType;

    /**
    * 原始得分，仅评估成功且评分类型为 NUMBER 时返回。
    */
    private Double score;

    /**
    * 归一化得分，仅评估成功且评分类型为 NUMBER 时返回。
    */
    private Double normalizedScore;

    /**
    * 评分结果字符串列表，执行失败时为空数组。
    */
    private List<String> scoreValues;

    /**
    * metadata
    */
    @JsonProperty("metadata")
    private EvalResultMetadata evaluationMetadata;

    /**
    * 本次执行实际使用的参数与取值。策略详情展示查询时的有效绑定，见3.4。
    */
    private List<EvalResultParameter> parameters;

    /**
    * 渲染后的完整Prompt，参数替换后的最终文本。
    */
    private String prompt;

    /**
    * output
    */
    private EvalResultOutput output;

    /**
    * execution
    */
    private EvalResultExecutionDetail execution;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluationResultResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationResultResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationResultResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationResultResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeEvaluationResultResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getEvaluationRunId() {
        return evaluationRunId;
    }

    public DescribeEvaluationResultResponse setEvaluationRunId(String evaluationRunId) {
        this.evaluationRunId = evaluationRunId;
        return this;
    }

    public String getEvaluationStrategyId() {
        return evaluationStrategyId;
    }

    public DescribeEvaluationResultResponse setEvaluationStrategyId(String evaluationStrategyId) {
        this.evaluationStrategyId = evaluationStrategyId;
        return this;
    }

    public String getEvaluatorId() {
        return evaluatorId;
    }

    public DescribeEvaluationResultResponse setEvaluatorId(String evaluatorId) {
        this.evaluatorId = evaluatorId;
        return this;
    }

    public String getEvaluatorName() {
        return evaluatorName;
    }

    public DescribeEvaluationResultResponse setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeEvaluationResultResponse setState(String state) {
        this.state = state;
        return this;
    }

    public String getStateReason() {
        return stateReason;
    }

    public DescribeEvaluationResultResponse setStateReason(String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public String getScoreType() {
        return scoreType;
    }

    public DescribeEvaluationResultResponse setScoreType(String scoreType) {
        this.scoreType = scoreType;
        return this;
    }

    public Double getScore() {
        return score;
    }

    public DescribeEvaluationResultResponse setScore(Double score) {
        this.score = score;
        return this;
    }

    public Double getNormalizedScore() {
        return normalizedScore;
    }

    public DescribeEvaluationResultResponse setNormalizedScore(Double normalizedScore) {
        this.normalizedScore = normalizedScore;
        return this;
    }

    public List<String> getScoreValues() {
        return scoreValues;
    }

    public DescribeEvaluationResultResponse setScoreValues(List<String> scoreValues) {
        this.scoreValues = scoreValues;
        return this;
    }

    @Override
    @JsonIgnore
    public Map<String, String> getMetadata() {
        return super.getMetadata();
    }

    @Override
    @JsonIgnore
    public void setMetadata(Map<String, String> metadata) {
        super.setMetadata(metadata);
    }

    public EvalResultMetadata getEvaluationMetadata() {
        return evaluationMetadata;
    }

    public DescribeEvaluationResultResponse setEvaluationMetadata(EvalResultMetadata evaluationMetadata) {
        this.evaluationMetadata = evaluationMetadata;
        return this;
    }

    public List<EvalResultParameter> getParameters() {
        return parameters;
    }

    public DescribeEvaluationResultResponse setParameters(List<EvalResultParameter> parameters) {
        this.parameters = parameters;
        return this;
    }

    public String getPrompt() {
        return prompt;
    }

    public DescribeEvaluationResultResponse setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }

    public EvalResultOutput getOutput() {
        return output;
    }

    public DescribeEvaluationResultResponse setOutput(EvalResultOutput output) {
        this.output = output;
        return this;
    }

    public EvalResultExecutionDetail getExecution() {
        return execution;
    }

    public DescribeEvaluationResultResponse setExecution(EvalResultExecutionDetail execution) {
        this.execution = execution;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationResultResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id="
                + id + "\n" + "evaluationRunId=" + evaluationRunId + "\n" + "evaluationStrategyId=" + evaluationStrategyId + "\n" + "evaluatorId=" + evaluatorId + "\n"
                + "evaluatorName=" + evaluatorName + "\n" + "state=" + state + "\n" + "stateReason=" + stateReason + "\n" + "scoreType=" + scoreType + "\n" + "score=" + score
                + "\n" + "normalizedScore=" + normalizedScore + "\n" + "scoreValues=" + scoreValues + "\n" + "metadata=" + evaluationMetadata + "\n" + "parameters=" + parameters + "\n"
                + "prompt=" + prompt + "\n" + "output=" + output + "\n" + "execution=" + execution + "\n" + "}";
    }

}
