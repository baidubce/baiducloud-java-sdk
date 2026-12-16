package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryInstanceDetailsResponse extends BaseBceResponse {

    /**
    * 实例ID
    */
    private String dbInstanceId;

    /**
    * 数据库实例名
    */
    private String dbInstanceName;

    /**
    * 数据库连接地址
    */
    private String connectionString;

    /**
    * 数据库连接端口
    */
    private String port;

    /**
    * 数据库引擎版本。[具体参见](/doc/MONGODB/s/7jwvy6oxh#engineversion)
    */
    private String engineVersion;

    /**
    * 存储引擎。[具体参见](/doc/MONGODB/s/7jwvy6oxh#storageengine)
    */
    private String storageEngine;

    /**
    * 副本集实例CPU规格
    */
    private Integer dbInstanceCpuCount;

    /**
    * 副本集实例内存规格，单位GB
    */
    private Integer dbInstanceMemoryCapacity;

    /**
    * 副本集实例存储规格，单位GB
    */
    private Integer dbInstanceStorage;

    /**
    * 副本集实例存储类型。[具体参见](/doc/MONGODB/s/7jwvy6oxh#storagetype)
    */
    private String dbInstanceStorageType;

    /**
    * 实例类型。[具体参见](/doc/MONGODB/s/7jwvy6oxh#instancetype)
    */
    private String dbInstanceType;

    /**
    * Mongos组件数量
    */
    private Integer mongosCount;

    /**
    * Shard组件数量
    */
    private Integer shardCount;

    /**
    * mongosList
    */
    private Object mongosList;

    /**
    * shardList
    */
    private Object shardList;

    /**
    * 副本集实例投票节点数量
    */
    private Integer votingMemberNum;

    /**
    * 副本集实例只读节点数量
    */
    private Integer readonlyNodeNum;

    /**
    * 实例状态。参见[实例状态表](/doc/MONGODB/s/7jwvy6oxh#instancestatus)
    */
    private String dbInstanceStatus;

    /**
    * 实例创建时间
    */
    private String createTime;

    /**
    * 实例到期时间
    */
    private String expireTime;

    /**
    * 实例所属VPC的ID
    */
    private String vpcId;

    /**
    * 公网地址连接串
    */
    private String publicConnectionString;

    /**
    * 只读节点的公网地址连接串，副本集有效
    */
    private String publicReadonlyConnectionString;

    /**
    * 只读节点的内网地址连接串，副本集有效
    */
    private String readOnlyNodeConnectionString;

    /**
    * 付费方式,参考[付费方式](/doc/MONGODB/s/7jwvy6oxh#%E8%AE%A2%E5%8D%95%E7%9B%B8%E5%85%B3)
    */
    private String paymentTiming;

    /**
    * logServiceStatus
    */
    private LogServiceModel logServiceStatus;

    /**
    * members
    */
    private Member members;

    /**
    * subnets
    */
    private SubnetModel subnets;

    /**
    * tags
    */
    private TagModel tags;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public QueryInstanceDetailsResponse setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getDbInstanceName() {
        return dbInstanceName;
    }

    public QueryInstanceDetailsResponse setDbInstanceName(String dbInstanceName) {
        this.dbInstanceName = dbInstanceName;
        return this;
    }

    public String getConnectionString() {
        return connectionString;
    }

    public QueryInstanceDetailsResponse setConnectionString(String connectionString) {
        this.connectionString = connectionString;
        return this;
    }

    public String getPort() {
        return port;
    }

    public QueryInstanceDetailsResponse setPort(String port) {
        this.port = port;
        return this;
    }

    public String getEngineVersion() {
        return engineVersion;
    }

    public QueryInstanceDetailsResponse setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getStorageEngine() {
        return storageEngine;
    }

    public QueryInstanceDetailsResponse setStorageEngine(String storageEngine) {
        this.storageEngine = storageEngine;
        return this;
    }

    public Integer getDbInstanceCpuCount() {
        return dbInstanceCpuCount;
    }

    public QueryInstanceDetailsResponse setDbInstanceCpuCount(Integer dbInstanceCpuCount) {
        this.dbInstanceCpuCount = dbInstanceCpuCount;
        return this;
    }

    public Integer getDbInstanceMemoryCapacity() {
        return dbInstanceMemoryCapacity;
    }

    public QueryInstanceDetailsResponse setDbInstanceMemoryCapacity(Integer dbInstanceMemoryCapacity) {
        this.dbInstanceMemoryCapacity = dbInstanceMemoryCapacity;
        return this;
    }

    public Integer getDbInstanceStorage() {
        return dbInstanceStorage;
    }

    public QueryInstanceDetailsResponse setDbInstanceStorage(Integer dbInstanceStorage) {
        this.dbInstanceStorage = dbInstanceStorage;
        return this;
    }

    public String getDbInstanceStorageType() {
        return dbInstanceStorageType;
    }

    public QueryInstanceDetailsResponse setDbInstanceStorageType(String dbInstanceStorageType) {
        this.dbInstanceStorageType = dbInstanceStorageType;
        return this;
    }

    public String getDbInstanceType() {
        return dbInstanceType;
    }

    public QueryInstanceDetailsResponse setDbInstanceType(String dbInstanceType) {
        this.dbInstanceType = dbInstanceType;
        return this;
    }

    public Integer getMongosCount() {
        return mongosCount;
    }

    public QueryInstanceDetailsResponse setMongosCount(Integer mongosCount) {
        this.mongosCount = mongosCount;
        return this;
    }

    public Integer getShardCount() {
        return shardCount;
    }

    public QueryInstanceDetailsResponse setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }

    public Object getMongosList() {
        return mongosList;
    }

    public QueryInstanceDetailsResponse setMongosList(Object mongosList) {
        this.mongosList = mongosList;
        return this;
    }

    public Object getShardList() {
        return shardList;
    }

    public QueryInstanceDetailsResponse setShardList(Object shardList) {
        this.shardList = shardList;
        return this;
    }

    public Integer getVotingMemberNum() {
        return votingMemberNum;
    }

    public QueryInstanceDetailsResponse setVotingMemberNum(Integer votingMemberNum) {
        this.votingMemberNum = votingMemberNum;
        return this;
    }

    public Integer getReadonlyNodeNum() {
        return readonlyNodeNum;
    }

    public QueryInstanceDetailsResponse setReadonlyNodeNum(Integer readonlyNodeNum) {
        this.readonlyNodeNum = readonlyNodeNum;
        return this;
    }

    public String getDbInstanceStatus() {
        return dbInstanceStatus;
    }

    public QueryInstanceDetailsResponse setDbInstanceStatus(String dbInstanceStatus) {
        this.dbInstanceStatus = dbInstanceStatus;
        return this;
    }

    public String getCreateTime() {
        return createTime;
    }

    public QueryInstanceDetailsResponse setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getExpireTime() {
        return expireTime;
    }

    public QueryInstanceDetailsResponse setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }

    public String getVpcId() {
        return vpcId;
    }

    public QueryInstanceDetailsResponse setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getPublicConnectionString() {
        return publicConnectionString;
    }

    public QueryInstanceDetailsResponse setPublicConnectionString(String publicConnectionString) {
        this.publicConnectionString = publicConnectionString;
        return this;
    }

    public String getPublicReadonlyConnectionString() {
        return publicReadonlyConnectionString;
    }

    public QueryInstanceDetailsResponse setPublicReadonlyConnectionString(String publicReadonlyConnectionString) {
        this.publicReadonlyConnectionString = publicReadonlyConnectionString;
        return this;
    }

    public String getReadOnlyNodeConnectionString() {
        return readOnlyNodeConnectionString;
    }

    public QueryInstanceDetailsResponse setReadOnlyNodeConnectionString(String readOnlyNodeConnectionString) {
        this.readOnlyNodeConnectionString = readOnlyNodeConnectionString;
        return this;
    }

    public String getPaymentTiming() {
        return paymentTiming;
    }

    public QueryInstanceDetailsResponse setPaymentTiming(String paymentTiming) {
        this.paymentTiming = paymentTiming;
        return this;
    }

    public LogServiceModel getLogServiceStatus() {
        return logServiceStatus;
    }

    public QueryInstanceDetailsResponse setLogServiceStatus(LogServiceModel logServiceStatus) {
        this.logServiceStatus = logServiceStatus;
        return this;
    }

    public Member getMembers() {
        return members;
    }

    public QueryInstanceDetailsResponse setMembers(Member members) {
        this.members = members;
        return this;
    }

    public SubnetModel getSubnets() {
        return subnets;
    }

    public QueryInstanceDetailsResponse setSubnets(SubnetModel subnets) {
        this.subnets = subnets;
        return this;
    }

    public TagModel getTags() {
        return tags;
    }

    public QueryInstanceDetailsResponse setTags(TagModel tags) {
        this.tags = tags;
        return this;
    }

    @Override
    public String toString() {
        return "QueryInstanceDetailsResponse{" + "dbInstanceId=" + dbInstanceId + "\n" + "dbInstanceName=" + dbInstanceName + "\n" + "connectionString=" + connectionString + "\n"
                + "port=" + port + "\n" + "engineVersion=" + engineVersion + "\n" + "storageEngine=" + storageEngine + "\n" + "dbInstanceCpuCount=" + dbInstanceCpuCount + "\n"
                + "dbInstanceMemoryCapacity=" + dbInstanceMemoryCapacity + "\n" + "dbInstanceStorage=" + dbInstanceStorage + "\n" + "dbInstanceStorageType="
                + dbInstanceStorageType + "\n" + "dbInstanceType=" + dbInstanceType + "\n" + "mongosCount=" + mongosCount + "\n" + "shardCount=" + shardCount + "\n"
                + "mongosList=" + mongosList + "\n" + "shardList=" + shardList + "\n" + "votingMemberNum=" + votingMemberNum + "\n" + "readonlyNodeNum=" + readonlyNodeNum + "\n"
                + "dbInstanceStatus=" + dbInstanceStatus + "\n" + "createTime=" + createTime + "\n" + "expireTime=" + expireTime + "\n" + "vpcId=" + vpcId + "\n"
                + "publicConnectionString=" + publicConnectionString + "\n" + "publicReadonlyConnectionString=" + publicReadonlyConnectionString + "\n"
                + "readOnlyNodeConnectionString=" + readOnlyNodeConnectionString + "\n" + "paymentTiming=" + paymentTiming + "\n" + "logServiceStatus=" + logServiceStatus + "\n"
                + "members=" + members + "\n" + "subnets=" + subnets + "\n" + "tags=" + tags + "\n" + "}";
    }

}
