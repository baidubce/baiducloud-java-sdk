package com.baidubce.rds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RdsMinorVersionList {
    /**
     * 数据库版本
     */
    private String dbVersion;

    /**
     * 数据库小版本
     */
    private String minorVersion;

    /**
     * 小版本名称
     */
    private String rdsMinorVersion;

    /**
     * 小版本的功能描述
     */
    private String featureDescription;

    public RdsMinorVersionList setDbVersion(String dbVersion) {
        this.dbVersion = dbVersion;
        return this;
    }

    public String getDbVersion() {
        return this.dbVersion;
    }

    public RdsMinorVersionList setMinorVersion(String minorVersion) {
        this.minorVersion = minorVersion;
        return this;
    }

    public String getMinorVersion() {
        return this.minorVersion;
    }

    public RdsMinorVersionList setRdsMinorVersion(String rdsMinorVersion) {
        this.rdsMinorVersion = rdsMinorVersion;
        return this;
    }

    public String getRdsMinorVersion() {
        return this.rdsMinorVersion;
    }

    public RdsMinorVersionList setFeatureDescription(String featureDescription) {
        this.featureDescription = featureDescription;
        return this;
    }

    public String getFeatureDescription() {
        return this.featureDescription;
    }

    @Override
    public String toString() {
        return "RdsMinorVersionList{" + "dbVersion=" + dbVersion + "\n" + "minorVersion=" + minorVersion + "\n" + "rdsMinorVersion=" + rdsMinorVersion + "\n"
                + "featureDescription=" + featureDescription + "\n" + "}";
    }

}