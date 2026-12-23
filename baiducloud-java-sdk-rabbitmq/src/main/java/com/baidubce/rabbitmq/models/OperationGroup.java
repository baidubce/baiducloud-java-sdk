package com.baidubce.rabbitmq.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OperationGroup {
    /**
     * 分组名称。
     */
    private String groupName;

    /**
     * 分组执行状态。操作暂停时，原先正在执行的分组显示 `SUSPENDED`，其他分组的状态可能为 `null`。
     */
    private String state;

    /**
     * 分组是否有诊断信息或细分步骤。默认值为 `false`。
     */
    private Boolean analysis;

    /**
     * 诊断结果。无诊断信息时可为 `null`。`UNKNOWN_FAILED` 表示没有进一步的失败原因。
     */
    private String diagnosis;

    public OperationGroup setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public OperationGroup setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public OperationGroup setAnalysis(Boolean analysis) {
        this.analysis = analysis;
        return this;
    }

    public Boolean getAnalysis() {
        return this.analysis;
    }

    public OperationGroup setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
        return this;
    }

    public String getDiagnosis() {
        return this.diagnosis;
    }

    @Override
    public String toString() {
        return "OperationGroup{" + "groupName=" + groupName + "\n" + "state=" + state + "\n" + "analysis=" + analysis + "\n" + "diagnosis=" + diagnosis + "\n" + "}";
    }

}