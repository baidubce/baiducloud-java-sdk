package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateScoreConfigRequest extends BaseBceRequest {

    /**
    * 评分项配置 ID。
    */
    private String scoreConfigId;

    /**
    * ARCHIVED（归档）或 ACTIVE（恢复），省略时保持原状态 仅切换状态时传 scoreConfigId 和 state 即可。评分项仍被队列引用时，归档返回 400 InvalidParameter 已归档的评分项保留历史标注，恢复后可重新用于标注和绑定队列。
    */
    private String state;

    /**
    * 新名称，1–20 个字符，仅支持汉字、英文字母、数字、短横线和下划线。同租户同实例内评分项名称唯一，区分大小写，含已归档项。
    */
    private String name;

    /**
    * 评分项说明，最多 200 个字符，传 null 或空字符串可清除。
    */
    private String description;

    /**
    * 新的判定逻辑，最多 200 个字符。省略保留原值，传 null、空字符串或纯空白可清除。
    */
    private String rule;

    /**
    * 仅 enum 可传，整体替换选项，至少保留一项。
    */
    private List<String> enumValues;

    /**
    * 仅 enum 可传，true 为多选，false 为单选。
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

    public String getScoreConfigId() {
        return scoreConfigId;
    }

    public UpdateScoreConfigRequest setScoreConfigId(String scoreConfigId) {
        this.scoreConfigId = scoreConfigId;
        return this;
    }

    public String getState() {
        return state;
    }

    public UpdateScoreConfigRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateScoreConfigRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateScoreConfigRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getRule() {
        return rule;
    }

    public UpdateScoreConfigRequest setRule(String rule) {
        this.rule = rule;
        return this;
    }

    public List<String> getEnumValues() {
        return enumValues;
    }

    public UpdateScoreConfigRequest setEnumValues(List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public Boolean getMultiSelect() {
        return multiSelect;
    }

    public UpdateScoreConfigRequest setMultiSelect(Boolean multiSelect) {
        this.multiSelect = multiSelect;
        return this;
    }

    public Double getMin() {
        return min;
    }

    public UpdateScoreConfigRequest setMin(Double min) {
        this.min = min;
        return this;
    }

    public Double getMax() {
        return max;
    }

    public UpdateScoreConfigRequest setMax(Double max) {
        this.max = max;
        return this;
    }

}
