package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeScoreConfigResponse extends BaseBceResponse {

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
    * 评分项配置 ID。
    */
    private String scoreConfigId;

    /**
    * 评分项名称。
    */
    private String name;

    /**
    * 配置来源，BUILTIN（系统预置）或 CUSTOM（自定义）。
    */
    private String source;

    /**
    * 评分项状态，ACTIVE（正常）或 ARCHIVED（已归档）。
    */
    private String state;

    /**
    * 评分类型。enum 为枚举，number 为数值，boolean 为布尔，text 为文本。
    */
    private String dataType;

    /**
    * 最近更新时间，使用 UTC 时间。
    */
    private String updatedTimestamp;

    /**
    * 评分项说明，已填写时返回。
    */
    private String description;

    /**
    * 判定逻辑，已填写时返回。
    */
    private String rule;

    /**
    * 以下列出各类型的专属字段，实际按 dataType 返回。boolean 和 text 只返回上面的公共字段 仅 enum 返回，按配置顺序排列的可选值。
    */
    private List<String> enumValues;

    /**
    * 仅 enum 返回，true 为多选，false 为单选。
    */
    private Boolean multiSelect;

    /**
    * 数值评分下限，仅 number 类型适用。
    */
    private Double min;

    /**
    * 数值评分上限，仅 number 类型适用。
    */
    private Double max;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeScoreConfigResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeScoreConfigResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeScoreConfigResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeScoreConfigResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getScoreConfigId() {
        return scoreConfigId;
    }

    public DescribeScoreConfigResponse setScoreConfigId(String scoreConfigId) {
        this.scoreConfigId = scoreConfigId;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeScoreConfigResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeScoreConfigResponse setSource(String source) {
        this.source = source;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeScoreConfigResponse setState(String state) {
        this.state = state;
        return this;
    }

    public String getDataType() {
        return dataType;
    }

    public DescribeScoreConfigResponse setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeScoreConfigResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeScoreConfigResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getRule() {
        return rule;
    }

    public DescribeScoreConfigResponse setRule(String rule) {
        this.rule = rule;
        return this;
    }

    public List<String> getEnumValues() {
        return enumValues;
    }

    public DescribeScoreConfigResponse setEnumValues(List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public Boolean getMultiSelect() {
        return multiSelect;
    }

    public DescribeScoreConfigResponse setMultiSelect(Boolean multiSelect) {
        this.multiSelect = multiSelect;
        return this;
    }

    public Double getMin() {
        return min;
    }

    public DescribeScoreConfigResponse setMin(Double min) {
        this.min = min;
        return this;
    }

    public Double getMax() {
        return max;
    }

    public DescribeScoreConfigResponse setMax(Double max) {
        this.max = max;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeScoreConfigResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "scoreConfigId=" + scoreConfigId + "\n" + "name=" + name + "\n" + "source=" + source + "\n" + "state=" + state + "\n" + "dataType=" + dataType + "\n"
                + "updatedTimestamp=" + updatedTimestamp + "\n" + "description=" + description + "\n" + "rule=" + rule + "\n" + "enumValues=" + enumValues + "\n" + "multiSelect="
                + multiSelect + "\n" + "min=" + min + "\n" + "max=" + max + "\n" + "}";
    }

}
