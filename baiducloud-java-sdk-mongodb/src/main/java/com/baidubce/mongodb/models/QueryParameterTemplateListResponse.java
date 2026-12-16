package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryParameterTemplateListResponse extends BaseBceResponse {

    /**
    * 参数模板列表。
    */
    private List<Object> templates;

    /**
    * 参数模板 ID。
    */
    @JsonProperty("templates[].uuid")
    private String templatesUuid;

    /**
    * 参数模板名称。
    */
    @JsonProperty("templates[].name")
    private String templatesName;

    /**
    * 实例类型。
    */
    @JsonProperty("templates[].clusterType")
    private String templatesClusterType;

    /**
    * 数据库引擎版本。
    */
    @JsonProperty("templates[].engineVersion")
    private String templatesEngineVersion;

    /**
    * 参数模板描述。
    */
    @JsonProperty("templates[].description")
    private String templatesDescription;

    /**
    * 参数模板类型。`system`：系统默认模板；`custom`：自定义模板。
    */
    @JsonProperty("templates[].type")
    private String templatesType;

    /**
    * 参数数量。
    */
    @JsonProperty("templates[].parameterCount")
    private Integer templatesParameterCount;

    /**
    * 应用参数模板后是否需要重启实例。
    */
    @JsonProperty("templates[].needRestart")
    private Boolean templatesNeedRestart;

    /**
    * 创建时间。
    */
    @JsonProperty("templates[].createTime")
    private String templatesCreateTime;

    /**
    * 最近修改时间。
    */
    @JsonProperty("templates[].lastModify")
    private String templatesLastModify;

    public List<Object> getTemplates() {
        return templates;
    }

    public QueryParameterTemplateListResponse setTemplates(List<Object> templates) {
        this.templates = templates;
        return this;
    }

    public String getTemplatesUuid() {
        return templatesUuid;
    }

    public QueryParameterTemplateListResponse setTemplatesUuid(String templatesUuid) {
        this.templatesUuid = templatesUuid;
        return this;
    }

    public String getTemplatesName() {
        return templatesName;
    }

    public QueryParameterTemplateListResponse setTemplatesName(String templatesName) {
        this.templatesName = templatesName;
        return this;
    }

    public String getTemplatesClusterType() {
        return templatesClusterType;
    }

    public QueryParameterTemplateListResponse setTemplatesClusterType(String templatesClusterType) {
        this.templatesClusterType = templatesClusterType;
        return this;
    }

    public String getTemplatesEngineVersion() {
        return templatesEngineVersion;
    }

    public QueryParameterTemplateListResponse setTemplatesEngineVersion(String templatesEngineVersion) {
        this.templatesEngineVersion = templatesEngineVersion;
        return this;
    }

    public String getTemplatesDescription() {
        return templatesDescription;
    }

    public QueryParameterTemplateListResponse setTemplatesDescription(String templatesDescription) {
        this.templatesDescription = templatesDescription;
        return this;
    }

    public String getTemplatesType() {
        return templatesType;
    }

    public QueryParameterTemplateListResponse setTemplatesType(String templatesType) {
        this.templatesType = templatesType;
        return this;
    }

    public Integer getTemplatesParameterCount() {
        return templatesParameterCount;
    }

    public QueryParameterTemplateListResponse setTemplatesParameterCount(Integer templatesParameterCount) {
        this.templatesParameterCount = templatesParameterCount;
        return this;
    }

    public Boolean getTemplatesNeedRestart() {
        return templatesNeedRestart;
    }

    public QueryParameterTemplateListResponse setTemplatesNeedRestart(Boolean templatesNeedRestart) {
        this.templatesNeedRestart = templatesNeedRestart;
        return this;
    }

    public String getTemplatesCreateTime() {
        return templatesCreateTime;
    }

    public QueryParameterTemplateListResponse setTemplatesCreateTime(String templatesCreateTime) {
        this.templatesCreateTime = templatesCreateTime;
        return this;
    }

    public String getTemplatesLastModify() {
        return templatesLastModify;
    }

    public QueryParameterTemplateListResponse setTemplatesLastModify(String templatesLastModify) {
        this.templatesLastModify = templatesLastModify;
        return this;
    }

    @Override
    public String toString() {
        return "QueryParameterTemplateListResponse{" + "templates=" + templates + "\n" + "templatesUuid=" + templatesUuid + "\n" + "templatesName=" + templatesName + "\n"
                + "templatesClusterType=" + templatesClusterType + "\n" + "templatesEngineVersion=" + templatesEngineVersion + "\n" + "templatesDescription="
                + templatesDescription + "\n" + "templatesType=" + templatesType + "\n" + "templatesParameterCount=" + templatesParameterCount + "\n" + "templatesNeedRestart="
                + templatesNeedRestart + "\n" + "templatesCreateTime=" + templatesCreateTime + "\n" + "templatesLastModify=" + templatesLastModify + "\n" + "}";
    }

}
