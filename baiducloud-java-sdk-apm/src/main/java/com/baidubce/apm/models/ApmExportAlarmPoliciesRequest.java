package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApmExportAlarmPoliciesRequest extends BaseBceRequest {

    /**
    * 按策略名称筛选。
    */
    private String policyName;

    /**
    * 指定策略 ID 列表。匹配其中任一 ID 即可，空列表表示不按 ID 筛选。
    */
    private List<String> policyIds;

    /**
    * 策略状态。ENABLED 表示启用，DISABLED 表示禁用。
    */
    private String state;

    /**
    * 报警等级。NOTICE、WARNING、MAJOR、CRITICAL 分别表示通知、警告、重要、严重。
    */
    private String level;

    /**
    * 指标类别，例如 SERVER、CLIENT、DB、JVM 或 EXCEPTION。与 scope 同时指定时取交集。
    */
    private String metricKind;

    /**
    * APM 表示应用性能监控，LLM 表示大模型监控。不传时查询两类策略。
    */
    private String scope;

    /**
    * 按关联的通知模板 ID 筛选。
    */
    private String notifyId;

    /**
    * 小写 csv 或 json，默认 csv。CSV 使用带 BOM 的 UTF-8 编码，JSON 文件为策略对象数组。
    */
    private String format;

    public String getPolicyName() {
        return policyName;
    }

    public ApmExportAlarmPoliciesRequest setPolicyName(String policyName) {
        this.policyName = policyName;
        return this;
    }

    public List<String> getPolicyIds() {
        return policyIds;
    }

    public ApmExportAlarmPoliciesRequest setPolicyIds(List<String> policyIds) {
        this.policyIds = policyIds;
        return this;
    }

    public String getState() {
        return state;
    }

    public ApmExportAlarmPoliciesRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getLevel() {
        return level;
    }

    public ApmExportAlarmPoliciesRequest setLevel(String level) {
        this.level = level;
        return this;
    }

    public String getMetricKind() {
        return metricKind;
    }

    public ApmExportAlarmPoliciesRequest setMetricKind(String metricKind) {
        this.metricKind = metricKind;
        return this;
    }

    public String getScope() {
        return scope;
    }

    public ApmExportAlarmPoliciesRequest setScope(String scope) {
        this.scope = scope;
        return this;
    }

    public String getNotifyId() {
        return notifyId;
    }

    public ApmExportAlarmPoliciesRequest setNotifyId(String notifyId) {
        this.notifyId = notifyId;
        return this;
    }

    public String getFormat() {
        return format;
    }

    public ApmExportAlarmPoliciesRequest setFormat(String format) {
        this.format = format;
        return this;
    }

}
