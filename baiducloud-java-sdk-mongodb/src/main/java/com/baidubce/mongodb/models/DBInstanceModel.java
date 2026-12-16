package com.baidubce.mongodb.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DBInstanceModel {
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
    private String dbInstanceName;

    /**
     * 
     */
    private String paymentTiming;

    /**
     * 
     */
    private Integer dbInstanceCpuCount;

    /**
     * 
     */
    private Integer dbInstanceMemoryCapacity;

    /**
     * 
     */
    private Integer dbInstanceStorage;

    /**
     * 
     */
    private String dbInstanceType;

    /**
     * 
     */
    private String dbInstanceStatus;

    /**
     * 
     */
    private String createTime;

    /**
     * 
     */
    private String shardCount;

    /**
     * 
     */
    private String engineVersion;

    /**
     * 
     */
    private String storageEngine;

    /**
     * 
     */
    private String mongosCount;

    /**
     * 
     */
    private Integer votingMemberNum;

    /**
     * 
     */
    private Integer readonlyNodeNum;

    /**
     * 
     */
    private String vpcId;

    /**
     * 
     */
    private String port;

    /**
     * 
     */
    private List<Object> subnets;

    /**
     * 
     */
    private List<Object> tags;

    public DBInstanceModel setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getDbInstanceId() {
        return this.dbInstanceId;
    }

    public DBInstanceModel setConnectionString(String connectionString) {
        this.connectionString = connectionString;
        return this;
    }

    public String getConnectionString() {
        return this.connectionString;
    }

    public DBInstanceModel setDbInstanceName(String dbInstanceName) {
        this.dbInstanceName = dbInstanceName;
        return this;
    }

    public String getDbInstanceName() {
        return this.dbInstanceName;
    }

    public DBInstanceModel setPaymentTiming(String paymentTiming) {
        this.paymentTiming = paymentTiming;
        return this;
    }

    public String getPaymentTiming() {
        return this.paymentTiming;
    }

    public DBInstanceModel setDbInstanceCpuCount(Integer dbInstanceCpuCount) {
        this.dbInstanceCpuCount = dbInstanceCpuCount;
        return this;
    }

    public Integer getDbInstanceCpuCount() {
        return this.dbInstanceCpuCount;
    }

    public DBInstanceModel setDbInstanceMemoryCapacity(Integer dbInstanceMemoryCapacity) {
        this.dbInstanceMemoryCapacity = dbInstanceMemoryCapacity;
        return this;
    }

    public Integer getDbInstanceMemoryCapacity() {
        return this.dbInstanceMemoryCapacity;
    }

    public DBInstanceModel setDbInstanceStorage(Integer dbInstanceStorage) {
        this.dbInstanceStorage = dbInstanceStorage;
        return this;
    }

    public Integer getDbInstanceStorage() {
        return this.dbInstanceStorage;
    }

    public DBInstanceModel setDbInstanceType(String dbInstanceType) {
        this.dbInstanceType = dbInstanceType;
        return this;
    }

    public String getDbInstanceType() {
        return this.dbInstanceType;
    }

    public DBInstanceModel setDbInstanceStatus(String dbInstanceStatus) {
        this.dbInstanceStatus = dbInstanceStatus;
        return this;
    }

    public String getDbInstanceStatus() {
        return this.dbInstanceStatus;
    }

    public DBInstanceModel setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public DBInstanceModel setShardCount(String shardCount) {
        this.shardCount = shardCount;
        return this;
    }

    public String getShardCount() {
        return this.shardCount;
    }

    public DBInstanceModel setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getEngineVersion() {
        return this.engineVersion;
    }

    public DBInstanceModel setStorageEngine(String storageEngine) {
        this.storageEngine = storageEngine;
        return this;
    }

    public String getStorageEngine() {
        return this.storageEngine;
    }

    public DBInstanceModel setMongosCount(String mongosCount) {
        this.mongosCount = mongosCount;
        return this;
    }

    public String getMongosCount() {
        return this.mongosCount;
    }

    public DBInstanceModel setVotingMemberNum(Integer votingMemberNum) {
        this.votingMemberNum = votingMemberNum;
        return this;
    }

    public Integer getVotingMemberNum() {
        return this.votingMemberNum;
    }

    public DBInstanceModel setReadonlyNodeNum(Integer readonlyNodeNum) {
        this.readonlyNodeNum = readonlyNodeNum;
        return this;
    }

    public Integer getReadonlyNodeNum() {
        return this.readonlyNodeNum;
    }

    public DBInstanceModel setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public DBInstanceModel setPort(String port) {
        this.port = port;
        return this;
    }

    public String getPort() {
        return this.port;
    }

    public DBInstanceModel setSubnets(List<Object> subnets) {
        this.subnets = subnets;
        return this;
    }

    public List<Object> getSubnets() {
        return this.subnets;
    }

    public DBInstanceModel setTags(List<Object> tags) {
        this.tags = tags;
        return this;
    }

    public List<Object> getTags() {
        return this.tags;
    }

    @Override
    public String toString() {
        return "DBInstanceModel{" + "dbInstanceId=" + dbInstanceId + "\n" + "connectionString=" + connectionString + "\n" + "dbInstanceName=" + dbInstanceName + "\n"
                + "paymentTiming=" + paymentTiming + "\n" + "dbInstanceCpuCount=" + dbInstanceCpuCount + "\n" + "dbInstanceMemoryCapacity=" + dbInstanceMemoryCapacity + "\n"
                + "dbInstanceStorage=" + dbInstanceStorage + "\n" + "dbInstanceType=" + dbInstanceType + "\n" + "dbInstanceStatus=" + dbInstanceStatus + "\n" + "createTime="
                + createTime + "\n" + "shardCount=" + shardCount + "\n" + "engineVersion=" + engineVersion + "\n" + "storageEngine=" + storageEngine + "\n" + "mongosCount="
                + mongosCount + "\n" + "votingMemberNum=" + votingMemberNum + "\n" + "readonlyNodeNum=" + readonlyNodeNum + "\n" + "vpcId=" + vpcId + "\n" + "port=" + port + "\n"
                + "subnets=" + subnets + "\n" + "tags=" + tags + "\n" + "}";
    }

}