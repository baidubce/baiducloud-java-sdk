package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DbInstanceSimpleModel {
    /**
     * 
     */
    private String dbInstanceId;

    /**
     * 
     */
    private String connectionString;

    /**
     * 
     */
    private String port;

    public DbInstanceSimpleModel setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getDbInstanceId() {
        return this.dbInstanceId;
    }

    public DbInstanceSimpleModel setConnectionString(String connectionString) {
        this.connectionString = connectionString;
        return this;
    }

    public String getConnectionString() {
        return this.connectionString;
    }

    public DbInstanceSimpleModel setPort(String port) {
        this.port = port;
        return this;
    }

    public String getPort() {
        return this.port;
    }

    @Override
    public String toString() {
        return "DbInstanceSimpleModel{" + "dbInstanceId=" + dbInstanceId + "\n" + "connectionString=" + connectionString + "\n" + "port=" + port + "\n" + "}";
    }

}