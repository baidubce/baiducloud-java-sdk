package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryParameterTemplateListRequest extends BaseBceRequest {

    /**
    * type
    */
    @JsonIgnore
    private String type;

    /**
    * clusterType
    */
    @JsonIgnore
    private String clusterType;

    /**
    * engineVersion
    */
    @JsonIgnore
    private String engineVersion;

    public String getType() {
        return type;
    }

    public QueryParameterTemplateListRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getClusterType() {
        return clusterType;
    }

    public QueryParameterTemplateListRequest setClusterType(String clusterType) {
        this.clusterType = clusterType;
        return this;
    }

    public String getEngineVersion() {
        return engineVersion;
    }

    public QueryParameterTemplateListRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

}
