package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluatorsRequest extends BaseBceRequest {

    /**
    * 按名称进行搜索，部分匹配。
    */
    private String name;

    /**
    * 来源。BUILTIN 表示预置，CUSTOM 表示自定义。
    */
    private String source;

    /**
    * 按评估方向（标签）搜索，精确匹配，取值来自2.6。
    */
    private String tag;

    /**
    * 按评估器支持粒度搜索，多值之间为「或」，可选项为 TRACE - 单轮对话 SESSION - 多轮会话。
    */
    private List<String> granules;

    /**
    * 按挂载的skill搜索，多值之间为「或」，最多16个。
    */
    private List<String> skillIds;

    /**
    * 按评估方法搜索，可选项为 LLM_AS_A_JUDGE - 使用LLM进行评估 AGENT_AS_A_JUDGE - 使用Agent进行评估 CODE_AS_A_JUDGE - 使用代码进行评估。
    */
    private String method;

    /**
    * 按评分数据类型搜索，单选，可选项为 number - 数值 boolean - 布尔 enum - 枚举 string - 短标签。
    */
    private String scoreTypes;

    /**
    * 排序字段，可选项为 createdTimestamp - 创建时间 updatedTimestamp - 更新时间（默认）。
    */
    private String orderBy;

    /**
    * 排序方向为选填，可选项为 asc - 升序 desc - 降序（默认）。
    */
    private String order;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量，取值[1, 100]。
    */
    private Integer pageSize;

    public String getName() {
        return name;
    }

    public DescribeEvaluatorsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeEvaluatorsRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getTag() {
        return tag;
    }

    public DescribeEvaluatorsRequest setTag(String tag) {
        this.tag = tag;
        return this;
    }

    public List<String> getGranules() {
        return granules;
    }

    public DescribeEvaluatorsRequest setGranules(List<String> granules) {
        this.granules = granules;
        return this;
    }

    public List<String> getSkillIds() {
        return skillIds;
    }

    public DescribeEvaluatorsRequest setSkillIds(List<String> skillIds) {
        this.skillIds = skillIds;
        return this;
    }

    public String getMethod() {
        return method;
    }

    public DescribeEvaluatorsRequest setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getScoreTypes() {
        return scoreTypes;
    }

    public DescribeEvaluatorsRequest setScoreTypes(String scoreTypes) {
        this.scoreTypes = scoreTypes;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeEvaluatorsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeEvaluatorsRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluatorsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluatorsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
