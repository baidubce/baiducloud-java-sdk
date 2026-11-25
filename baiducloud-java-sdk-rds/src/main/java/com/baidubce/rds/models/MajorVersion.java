package com.baidubce.rds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MajorVersion {
    /**
     * 数据库版本
     */
    private String dbVersion;

    /**
     * 数据库类型
     */
    private String dbType;

    /**
     * 数据库小版本
     */
    private String minorVersion;

    /**
     * 小版本名称
     */
    private String rdsMinorVersion;

    /**
     * 功能描述
     */
    private String featureDescription;

    public MajorVersion setDbVersion(String dbVersion) {
        this.dbVersion = dbVersion;
        return this;
    }

    public String getDbVersion() {
        return this.dbVersion;
    }

    public MajorVersion setDbType(String dbType) {
        this.dbType = dbType;
        return this;
    }

    public String getDbType() {
        return this.dbType;
    }

    public MajorVersion setMinorVersion(String minorVersion) {
        this.minorVersion = minorVersion;
        return this;
    }

    public String getMinorVersion() {
        return this.minorVersion;
    }

    public MajorVersion setRdsMinorVersion(String rdsMinorVersion) {
        this.rdsMinorVersion = rdsMinorVersion;
        return this;
    }

    public String getRdsMinorVersion() {
        return this.rdsMinorVersion;
    }

    public MajorVersion setFeatureDescription(String featureDescription) {
        this.featureDescription = featureDescription;
        return this;
    }

    public String getFeatureDescription() {
        return this.featureDescription;
    }

    @Override
    public String toString() {
        return "MajorVersion{" + "dbVersion=" + dbVersion + "\n" + "dbType=" + dbType + "\n" + "minorVersion=" + minorVersion + "\n" + "rdsMinorVersion=" + rdsMinorVersion + "\n"
                + "featureDescription=" + featureDescription + "\n" + "}";
    }

}