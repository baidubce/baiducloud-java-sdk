package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AlertConf {
    /**
     * 选填。通知规则ID
     */
    private String notifyRuleId;

    /**
     * insPendingAlert
     */
    private InsPendingAlertConf insPendingAlert;

    public AlertConf setNotifyRuleId(String notifyRuleId) {
        this.notifyRuleId = notifyRuleId;
        return this;
    }

    public String getNotifyRuleId() {
        return this.notifyRuleId;
    }

    public AlertConf setInsPendingAlert(InsPendingAlertConf insPendingAlert) {
        this.insPendingAlert = insPendingAlert;
        return this;
    }

    public InsPendingAlertConf getInsPendingAlert() {
        return this.insPendingAlert;
    }

    @Override
    public String toString() {
        return "AlertConf{" + "notifyRuleId=" + notifyRuleId + "\n" + "insPendingAlert=" + insPendingAlert + "\n" + "}";
    }

}