package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryParameterTemplateDetailsResponse extends BaseBceResponse {

    /**
    * 参数模板详情。
    */
    private Object parameterTemplate;

    /**
    * 参数模板 ID。
    */
    @JsonProperty("parameterTemplate.uuid")
    private String parameterTemplateUuid;

    /**
    * 参数模板名称。
    */
    @JsonProperty("parameterTemplate.name")
    private String parameterTemplateName;

    /**
    * 实例类型。
    */
    @JsonProperty("parameterTemplate.clusterType")
    private String parameterTemplateClusterType;

    /**
    * 数据库引擎版本。
    */
    @JsonProperty("parameterTemplate.engineVersion")
    private String parameterTemplateEngineVersion;

    /**
    * 参数模板描述。
    */
    @JsonProperty("parameterTemplate.description")
    private String parameterTemplateDescription;

    /**
    * 参数模板类型。
    */
    @JsonProperty("parameterTemplate.type")
    private String parameterTemplateType;

    /**
    * parameterTemplateParameters
    */
    @JsonProperty("parameterTemplate.parameters")
    private Array parameterTemplateParameters;

    /**
    * 应用参数模板后是否需要重启实例。
    */
    @JsonProperty("parameterTemplate.needRestart")
    private Boolean parameterTemplateNeedRestart;

    /**
    * 创建时间。
    */
    @JsonProperty("parameterTemplate.createTime")
    private String parameterTemplateCreateTime;

    /**
    * 最近修改时间。
    */
    @JsonProperty("parameterTemplate.lastModify")
    private String parameterTemplateLastModify;

    public Object getParameterTemplate() {
        return parameterTemplate;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplate(Object parameterTemplate) {
        this.parameterTemplate = parameterTemplate;
        return this;
    }

    public String getParameterTemplateUuid() {
        return parameterTemplateUuid;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateUuid(String parameterTemplateUuid) {
        this.parameterTemplateUuid = parameterTemplateUuid;
        return this;
    }

    public String getParameterTemplateName() {
        return parameterTemplateName;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateName(String parameterTemplateName) {
        this.parameterTemplateName = parameterTemplateName;
        return this;
    }

    public String getParameterTemplateClusterType() {
        return parameterTemplateClusterType;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateClusterType(String parameterTemplateClusterType) {
        this.parameterTemplateClusterType = parameterTemplateClusterType;
        return this;
    }

    public String getParameterTemplateEngineVersion() {
        return parameterTemplateEngineVersion;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateEngineVersion(String parameterTemplateEngineVersion) {
        this.parameterTemplateEngineVersion = parameterTemplateEngineVersion;
        return this;
    }

    public String getParameterTemplateDescription() {
        return parameterTemplateDescription;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateDescription(String parameterTemplateDescription) {
        this.parameterTemplateDescription = parameterTemplateDescription;
        return this;
    }

    public String getParameterTemplateType() {
        return parameterTemplateType;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateType(String parameterTemplateType) {
        this.parameterTemplateType = parameterTemplateType;
        return this;
    }

    public Array getParameterTemplateParameters() {
        return parameterTemplateParameters;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateParameters(Array parameterTemplateParameters) {
        this.parameterTemplateParameters = parameterTemplateParameters;
        return this;
    }

    public Boolean getParameterTemplateNeedRestart() {
        return parameterTemplateNeedRestart;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateNeedRestart(Boolean parameterTemplateNeedRestart) {
        this.parameterTemplateNeedRestart = parameterTemplateNeedRestart;
        return this;
    }

    public String getParameterTemplateCreateTime() {
        return parameterTemplateCreateTime;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateCreateTime(String parameterTemplateCreateTime) {
        this.parameterTemplateCreateTime = parameterTemplateCreateTime;
        return this;
    }

    public String getParameterTemplateLastModify() {
        return parameterTemplateLastModify;
    }

    public QueryParameterTemplateDetailsResponse setParameterTemplateLastModify(String parameterTemplateLastModify) {
        this.parameterTemplateLastModify = parameterTemplateLastModify;
        return this;
    }

    @Override
    public String toString() {
        return "QueryParameterTemplateDetailsResponse{" + "parameterTemplate=" + parameterTemplate + "\n" + "parameterTemplateUuid=" + parameterTemplateUuid + "\n"
                + "parameterTemplateName=" + parameterTemplateName + "\n" + "parameterTemplateClusterType=" + parameterTemplateClusterType + "\n"
                + "parameterTemplateEngineVersion=" + parameterTemplateEngineVersion + "\n" + "parameterTemplateDescription=" + parameterTemplateDescription + "\n"
                + "parameterTemplateType=" + parameterTemplateType + "\n" + "parameterTemplateParameters=" + parameterTemplateParameters + "\n" + "parameterTemplateNeedRestart="
                + parameterTemplateNeedRestart + "\n" + "parameterTemplateCreateTime=" + parameterTemplateCreateTime + "\n" + "parameterTemplateLastModify="
                + parameterTemplateLastModify + "\n" + "}";
    }

}
