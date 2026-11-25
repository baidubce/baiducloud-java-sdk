package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetParameterTemplateListRequest extends BaseBceRequest {

    /**
    * pageNo
    */
    @JsonIgnore
    private Integer pageNo;

    /**
    * pageSize
    */
    @JsonIgnore
    private Integer pageSize;

    /**
    * type
    */
    @JsonIgnore
    private String type;

    /**
    * dbType
    */
    @JsonIgnore
    private String dbType;

    /**
    * dbVersion
    */
    @JsonIgnore
    private String dbVersion;

    public Integer getPageNo() {
        return pageNo;
    }

    public GetParameterTemplateListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public GetParameterTemplateListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getType() {
        return type;
    }

    public GetParameterTemplateListRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getDbType() {
        return dbType;
    }

    public GetParameterTemplateListRequest setDbType(String dbType) {
        this.dbType = dbType;
        return this;
    }

    public String getDbVersion() {
        return dbVersion;
    }

    public GetParameterTemplateListRequest setDbVersion(String dbVersion) {
        this.dbVersion = dbVersion;
        return this;
    }

}
