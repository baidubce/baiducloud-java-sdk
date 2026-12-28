package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalJudgement {
    /**
     * 提示词。
     */
    private String prompt;

    /**
     * 提示词引用的参数，按首次出现的顺序排列。
     */
    private List<EvalParameterDef> parameters;

    /**
     * 挂载的skill ID列表。
     */
    private List<String> skillIds;

    /**
     * 挂载的skill摘要，顺序与skillIds一致。skill已删除时只返回id。
     */
    private List<EvalSkillBrief> skills;

    /**
     * code
     */
    private EvalCode code;

    /**
     * score
     */
    private EvalScoreField score;

    public EvalJudgement setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }

    public String getPrompt() {
        return this.prompt;
    }

    public EvalJudgement setParameters(List<EvalParameterDef> parameters) {
        this.parameters = parameters;
        return this;
    }

    public List<EvalParameterDef> getParameters() {
        return this.parameters;
    }

    public EvalJudgement setSkillIds(List<String> skillIds) {
        this.skillIds = skillIds;
        return this;
    }

    public List<String> getSkillIds() {
        return this.skillIds;
    }

    public EvalJudgement setSkills(List<EvalSkillBrief> skills) {
        this.skills = skills;
        return this;
    }

    public List<EvalSkillBrief> getSkills() {
        return this.skills;
    }

    public EvalJudgement setCode(EvalCode code) {
        this.code = code;
        return this;
    }

    public EvalCode getCode() {
        return this.code;
    }

    public EvalJudgement setScore(EvalScoreField score) {
        this.score = score;
        return this;
    }

    public EvalScoreField getScore() {
        return this.score;
    }

    @Override
    public String toString() {
        return "EvalJudgement{" + "prompt=" + prompt + "\n" + "parameters=" + parameters + "\n" + "skillIds=" + skillIds + "\n" + "skills=" + skills + "\n" + "code=" + code + "\n"
                + "score=" + score + "\n" + "}";
    }

}