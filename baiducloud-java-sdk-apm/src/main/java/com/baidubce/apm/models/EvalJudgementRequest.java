package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalJudgementRequest {
    /**
     * 提示词，method=LLM_AS_A_JUDGE/AGENT_AS_A_JUDGE 时必填，支持 {{参数名}} 占位符。CODE_AS_A_JUDGE 时忽略并清空。
     */
    private String prompt;

    /**
     * 挂载的skill ID列表，选填，最多16个，每个ID必须存在。CODE_AS_A_JUDGE 时忽略并清空。
     */
    private List<String> skillIds;

    /**
     * code
     */
    private EvalCode code;

    /**
     * score
     */
    private EvalScoreField score;

    public EvalJudgementRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }

    public String getPrompt() {
        return this.prompt;
    }

    public EvalJudgementRequest setSkillIds(List<String> skillIds) {
        this.skillIds = skillIds;
        return this;
    }

    public List<String> getSkillIds() {
        return this.skillIds;
    }

    public EvalJudgementRequest setCode(EvalCode code) {
        this.code = code;
        return this;
    }

    public EvalCode getCode() {
        return this.code;
    }

    public EvalJudgementRequest setScore(EvalScoreField score) {
        this.score = score;
        return this;
    }

    public EvalScoreField getScore() {
        return this.score;
    }

    @Override
    public String toString() {
        return "EvalJudgementRequest{" + "prompt=" + prompt + "\n" + "skillIds=" + skillIds + "\n" + "code=" + code + "\n" + "score=" + score + "\n" + "}";
    }

}