package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAReplicaSetInstanceRequest extends BaseBceRequest {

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
    * 副本集实例CPU规格。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%89%AF%E6%9C%AC%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer dbInstanceCpuCount;

    /**
    * 副本集实例内存规格，单位GB。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%89%AF%E6%9C%AC%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer dbInstanceMemoryCapacity;

    /**
    * 副本集实例存储规格，单位GB。[取值参考](/doc/MONGODB/s/7jwvy6oxh#%E5%89%AF%E6%9C%AC%E9%9B%86%E5%AE%9E%E4%BE%8B%E5%8F%AF%E9%80%89%E5%A5%97%E9%A4%90)
    */
    private Integer dbInstanceStorage;

    /**
    * root账号的密码，为空则产生随机密码。密码须满足8～32位字符，英文、数字和符号必须同时存在，符号仅限!#$%^\*()。密码需要加密传输，密码一律采用AES 128位加密算法进行加密，用SK作为密钥，加密后生成的二进制字节流需要转成十六进制，并以字符串的形式传到服务端。步骤如下： byte[] bCiphertext= AES(明文,SK)
    * String strHex = HexStr(bCiphertext)。
    */
    private String accountPassword;

    /**
    * 实例存储类型。默认值CDS\_PREMIUM\_SSD。[取值参考](/doc/MONGODB/s/7jwvy6oxh#storagetype)
    */
    private String dbInstanceStorageType;

    /**
    * 副本集实例投票节点数量。取值为1、2、3、5、7。默认为3，取值为1表示单节点实例，不具备高可用能力。
    */
    private Integer votingMemberNum;

    /**
    * 副本集实例只读节点数量。默认为0，最多可创建5个只读节点，针对三节点的副本集有效。
    */
    private Integer readonlyNodeNum;

    /**
    * 源实例ID。只有调用本接口用于备份恢复实例时需要配置该参数，同时配置backupId参数。
    */
    private String srcDbInstanceId;

    /**
    * 备份ID。只支持从物理备份创建实例。只有调用本接口用于备份恢复实例时需要配置该参数，同时需要配置srcDbInstanceId参数。
    */
    private String backupId;

    /**
    * 如果不提供，则选择默认vpc。可通过调用[查询VPC列表](/doc/VPC/s/wjwvyub23)接口查询可用的VPC。
    */
    private String vpcId;

    /**
    * subnets
    */
    private SubnetModel subnets;

    /**
    * 将实例恢复到该时间点，格式为GMT类型字符串"yyyy-MM-ddTHH:mm:ssZ"，该可恢复时间的范围可以通过getRecovableTimeRange接口获取，只有参数srcDbInstanceId存在的时候才可用（此时不需要backupId参数）
    */
    private String restoreTime;

    /**
    * 资源组ID
    */
    private String resGroupId;

    /**
    * tags
    */
    private TagModel tags;

    public String getClientToken() {
        return clientToken;
    }

    public CreateAReplicaSetInstanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public Billing getBilling() {
        return billing;
    }

    public CreateAReplicaSetInstanceRequest setBilling(Billing billing) {
        this.billing = billing;
        return this;
    }

    public Integer getPurchaseCount() {
        return purchaseCount;
    }

    public CreateAReplicaSetInstanceRequest setPurchaseCount(Integer purchaseCount) {
        this.purchaseCount = purchaseCount;
        return this;
    }

    public String getDbInstanceName() {
        return dbInstanceName;
    }

    public CreateAReplicaSetInstanceRequest setDbInstanceName(String dbInstanceName) {
        this.dbInstanceName = dbInstanceName;
        return this;
    }

    public String getStorageEngine() {
        return storageEngine;
    }

    public CreateAReplicaSetInstanceRequest setStorageEngine(String storageEngine) {
        this.storageEngine = storageEngine;
        return this;
    }

    public String getEngineVersion() {
        return engineVersion;
    }

    public CreateAReplicaSetInstanceRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getDbInstanceType() {
        return dbInstanceType;
    }

    public CreateAReplicaSetInstanceRequest setDbInstanceType(String dbInstanceType) {
        this.dbInstanceType = dbInstanceType;
        return this;
    }

    public Integer getDbInstanceCpuCount() {
        return dbInstanceCpuCount;
    }

    public CreateAReplicaSetInstanceRequest setDbInstanceCpuCount(Integer dbInstanceCpuCount) {
        this.dbInstanceCpuCount = dbInstanceCpuCount;
        return this;
    }

    public Integer getDbInstanceMemoryCapacity() {
        return dbInstanceMemoryCapacity;
    }

    public CreateAReplicaSetInstanceRequest setDbInstanceMemoryCapacity(Integer dbInstanceMemoryCapacity) {
        this.dbInstanceMemoryCapacity = dbInstanceMemoryCapacity;
        return this;
    }

    public Integer getDbInstanceStorage() {
        return dbInstanceStorage;
    }

    public CreateAReplicaSetInstanceRequest setDbInstanceStorage(Integer dbInstanceStorage) {
        this.dbInstanceStorage = dbInstanceStorage;
        return this;
    }

    public String getAccountPassword() {
        return accountPassword;
    }

    public CreateAReplicaSetInstanceRequest setAccountPassword(String accountPassword) {
        this.accountPassword = accountPassword;
        return this;
    }

    public String getDbInstanceStorageType() {
        return dbInstanceStorageType;
    }

    public CreateAReplicaSetInstanceRequest setDbInstanceStorageType(String dbInstanceStorageType) {
        this.dbInstanceStorageType = dbInstanceStorageType;
        return this;
    }

    public Integer getVotingMemberNum() {
        return votingMemberNum;
    }

    public CreateAReplicaSetInstanceRequest setVotingMemberNum(Integer votingMemberNum) {
        this.votingMemberNum = votingMemberNum;
        return this;
    }

    public Integer getReadonlyNodeNum() {
        return readonlyNodeNum;
    }

    public CreateAReplicaSetInstanceRequest setReadonlyNodeNum(Integer readonlyNodeNum) {
        this.readonlyNodeNum = readonlyNodeNum;
        return this;
    }

    public String getSrcDbInstanceId() {
        return srcDbInstanceId;
    }

    public CreateAReplicaSetInstanceRequest setSrcDbInstanceId(String srcDbInstanceId) {
        this.srcDbInstanceId = srcDbInstanceId;
        return this;
    }

    public String getBackupId() {
        return backupId;
    }

    public CreateAReplicaSetInstanceRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    public String getVpcId() {
        return vpcId;
    }

    public CreateAReplicaSetInstanceRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public SubnetModel getSubnets() {
        return subnets;
    }

    public CreateAReplicaSetInstanceRequest setSubnets(SubnetModel subnets) {
        this.subnets = subnets;
        return this;
    }

    public String getRestoreTime() {
        return restoreTime;
    }

    public CreateAReplicaSetInstanceRequest setRestoreTime(String restoreTime) {
        this.restoreTime = restoreTime;
        return this;
    }

    public String getResGroupId() {
        return resGroupId;
    }

    public CreateAReplicaSetInstanceRequest setResGroupId(String resGroupId) {
        this.resGroupId = resGroupId;
        return this;
    }

    public TagModel getTags() {
        return tags;
    }

    public CreateAReplicaSetInstanceRequest setTags(TagModel tags) {
        this.tags = tags;
        return this;
    }

}
