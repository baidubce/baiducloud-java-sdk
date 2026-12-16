package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryInstanceListRequest extends BaseBceRequest {

    /**
    * marker
    */
    @JsonIgnore
    private String marker;

    /**
    * maxKeys
    */
    @JsonIgnore
    private Integer maxKeys;

    /**
    * engineVersion
    */
    @JsonIgnore
    private String engineVersion;

    /**
    * storageEngine
    */
    @JsonIgnore
    private String storageEngine;

    /**
    * dbInstanceType
    */
    @JsonIgnore
    private String dbInstanceType;

    /**
    * ip
    */
    @JsonIgnore
    private String ip;

    public String getMarker() {
        return marker;
    }

    public QueryInstanceListRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public QueryInstanceListRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public String getEngineVersion() {
        return engineVersion;
    }

    public QueryInstanceListRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getStorageEngine() {
        return storageEngine;
    }

    public QueryInstanceListRequest setStorageEngine(String storageEngine) {
        this.storageEngine = storageEngine;
        return this;
    }

    public String getDbInstanceType() {
        return dbInstanceType;
    }

    public QueryInstanceListRequest setDbInstanceType(String dbInstanceType) {
        this.dbInstanceType = dbInstanceType;
        return this;
    }

    public String getIp() {
        return ip;
    }

    public QueryInstanceListRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }

}
