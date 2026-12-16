package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateShardSetInstanceRequest extends BaseBceRequest {

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * billing
    */
    private Billing billing;

    /**
    * 批量创建实例个数, 目前仅支持一次创建一个；默认1。
    */
    private Integer purchaseCount;

    /**
    * 用户自定义实例名，要求： 1）支持大小写字母、数字、汉字以及-\_ /.等特殊字符，必须以字母开头； 2）长度限制为1~65； 3) 默认不指定。如果没有指定，则自动随机生成。
    */
    private String dbInstanceName;

    /**
    * 存储引擎。[取值参考](/doc/MONGODB/s/7jwvy6oxh#storageengine)
    */
    private String storageEngine;

    /**
    * 数据库版本。[取值参考](/doc/MONGODB/s/7jwvy6oxh#engineversion)
    */
    private String engineVersion;

    /**
    * 实例类型。默认值replica。[取值参考](/doc/MONGODB/s/7jwvy6oxh#instancetype)
    */
    private String dbInstanceType;

    /**
    * Mongos组件数量。创建分片集实例该参数必填。取值范围[2,32]
    */
    private Integer mongosCount;

    /**
    * Mongos组件CPU规格。创建分片集实例该参数必填。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer mongosCpuCount;

    /**
    * Mongos组件内存规格。创建分片集实例该参数必填。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer mongosMemoryCapacity;

    /**
    * Shard组件数量。创建分片集实例该参数必填。取值范围[2,32]
    */
    private Integer shardCount;

    /**
    * Shard组件CPU规格。创建分片集实例该参数必填。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer shardCpuCount;

    /**
    * Shard组件内存规格。创建分片集实例该参数必填。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer shardMemoryCapacity;

    /**
    * Shard组件存储规格。创建分片集实例该参数必填。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%88%86%E7%89%87%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer shardStorage;

    /**
    * shard组件存储类型。默认值CDS\_PREMIUM\_SSD。[取值参考](/doc/MONGODB/s/7jwvy6oxh#storagetype)
    */
    private String shardStorageType;

    /**
    * root账号的密码，为空则产生随机密码。密码须满足8～32位字符，英文、数字和符号必须同时存在，符号仅限!#$%^\*()。密码需要加密传输，密码一律采用AES 128位加密算法进行加密，用SK作为密钥，加密后生成的二进制字节流需要转成十六进制，并以字符串的形式传到服务端。步骤如下： byte[] bCiphertext= AES(明文,SK)
    * String strHex = HexStr(bCiphertext)。
    */
    private String accountPassword;

    /**
    * 源实例ID。只有调用本接口用于备份恢复实例时需要配置该参数，同时配置backupId参数。
    */
    private String srcDbInstanceId;

    /**
    * 备份ID。只支持从物理备份创建实例。只有调用本接口用于备份恢复实例时需要配置该参数，同时需要配置srcDbInstanceId参数
    */
    private String backupId;

    /**
    * 如果不提供，则选择默认vpc。可通过调用[查询VPC列表](/doc/VPC/s/wjwvyub23)接口查询可用的VPC。
    */
    private String vpcId;

    /**
    * 如果不提供，则选择默认子网。当需要创建多可用区分片集实例时，需填写3个可用区子网信息。可通过调用[查询可用区列表](/doc/MONGODB/s/6jwvy6ngq#%E8%8E%B7%E5%8F%96%E5%8F%AF%E7%94%A8%E5%8C%BA%E5%88%97%E8%A1%A8)接口查询可用区列表。
    */
    private List<SubnetModel> subnets;

    /**
    * 将实例恢复到该时间点，格式为GMT类型字符串"yyyy-MM-ddTHH:mm:ssZ"，该可恢复时间的范围可以通过getRecovableTimeRange接口获取，该参数在srcDbInstanceId存在的时候才可用（此时不需要backupId参数）
    */
    private String restoreTime;

    /**
    * 资源组ID
    */
    private String resGroupId;

    /**
    * 指定新创建实例的标签
    */
    private List<TagModel> tags;

    public String getClientToken() {
        return clientToken;
    }

    public CreateShardSetInstanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public Billing getBilling() {
        return billing;
    }

    public CreateShardSetInstanceRequest setBilling(Billing billing) {
        this.billing = billing;
        return this;
    }

    public Integer getPurchaseCount() {
        return purchaseCount;
    }

    public CreateShardSetInstanceRequest setPurchaseCount(Integer purchaseCount) {
        this.purchaseCount = purchaseCount;
        return this;
    }

    public String getDbInstanceName() {
        return dbInstanceName;
    }

    public CreateShardSetInstanceRequest setDbInstanceName(String dbInstanceName) {
        this.dbInstanceName = dbInstanceName;
        return this;
    }

    public String getStorageEngine() {
        return storageEngine;
    }

    public CreateShardSetInstanceRequest setStorageEngine(String storageEngine) {
        this.storageEngine = storageEngine;
        return this;
    }

    public String getEngineVersion() {
        return engineVersion;
    }

    public CreateShardSetInstanceRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getDbInstanceType() {
        return dbInstanceType;
    }

    public CreateShardSetInstanceRequest setDbInstanceType(String dbInstanceType) {
        this.dbInstanceType = dbInstanceType;
        return this;
    }

    public Integer getMongosCount() {
        return mongosCount;
    }

    public CreateShardSetInstanceRequest setMongosCount(Integer mongosCount) {
        this.mongosCount = mongosCount;
        return this;
    }

    public Integer getMongosCpuCount() {
        return mongosCpuCount;
    }

    public CreateShardSetInstanceRequest setMongosCpuCount(Integer mongosCpuCount) {
        this.mongosCpuCount = mongosCpuCount;
        return this;
    }

    public Integer getMongosMemoryCapacity() {
        return mongosMemoryCapacity;
    }

    public CreateShardSetInstanceRequest setMongosMemoryCapacity(Integer mongosMemoryCapacity) {
        this.mongosMemoryCapacity = mongosMemoryCapacity;
        return this;
    }

    public Integer getShardCount() {
        return shardCount;
    }

    public CreateShardSetInstanceRequest setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }

    public Integer getShardCpuCount() {
        return shardCpuCount;
    }

    public CreateShardSetInstanceRequest setShardCpuCount(Integer shardCpuCount) {
        this.shardCpuCount = shardCpuCount;
        return this;
    }

    public Integer getShardMemoryCapacity() {
        return shardMemoryCapacity;
    }

    public CreateShardSetInstanceRequest setShardMemoryCapacity(Integer shardMemoryCapacity) {
        this.shardMemoryCapacity = shardMemoryCapacity;
        return this;
    }

    public Integer getShardStorage() {
        return shardStorage;
    }

    public CreateShardSetInstanceRequest setShardStorage(Integer shardStorage) {
        this.shardStorage = shardStorage;
        return this;
    }

    public String getShardStorageType() {
        return shardStorageType;
    }

    public CreateShardSetInstanceRequest setShardStorageType(String shardStorageType) {
        this.shardStorageType = shardStorageType;
        return this;
    }

    public String getAccountPassword() {
        return accountPassword;
    }

    public CreateShardSetInstanceRequest setAccountPassword(String accountPassword) {
        this.accountPassword = accountPassword;
        return this;
    }

    public String getSrcDbInstanceId() {
        return srcDbInstanceId;
    }

    public CreateShardSetInstanceRequest setSrcDbInstanceId(String srcDbInstanceId) {
        this.srcDbInstanceId = srcDbInstanceId;
        return this;
    }

    public String getBackupId() {
        return backupId;
    }

    public CreateShardSetInstanceRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    public String getVpcId() {
        return vpcId;
    }

    public CreateShardSetInstanceRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public List<SubnetModel> getSubnets() {
        return subnets;
    }

    public CreateShardSetInstanceRequest setSubnets(List<SubnetModel> subnets) {
        this.subnets = subnets;
        return this;
    }

    public String getRestoreTime() {
        return restoreTime;
    }

    public CreateShardSetInstanceRequest setRestoreTime(String restoreTime) {
        this.restoreTime = restoreTime;
        return this;
    }

    public String getResGroupId() {
        return resGroupId;
    }

    public CreateShardSetInstanceRequest setResGroupId(String resGroupId) {
        this.resGroupId = resGroupId;
        return this;
    }

    public List<TagModel> getTags() {
        return tags;
    }

    public CreateShardSetInstanceRequest setTags(List<TagModel> tags) {
        this.tags = tags;
        return this;
    }

}
