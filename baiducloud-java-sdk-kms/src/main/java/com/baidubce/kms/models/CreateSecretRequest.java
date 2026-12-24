package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateSecretRequest extends BaseBceRequest {

    /**
    * 凭据名称；请求字段拼写确为 `SecreteName`。按类型使用 `/kms/general/`、`/kms/rds/` 或 `/kms/bcc/` 前缀。前缀后为 1–128 个字符，以字母开头，可包含大小写字母、数字和 `-`、`_`、`/`、`.`。
    */
    @JsonProperty("SecreteName")
    private String secreteName;

    /**
    * `Generic`、`RDS` 或 `BCC`。官网称 `Generic` 为默认类型，但 CLI schema 标为必填且不补默认值。
    */
    @JsonProperty("SecretType")
    private String secretType;

    /**
    * 凭据值。通用凭据可传字符串或序列化后的键值对 JSON。官网同时定义了 RDS 和 BCC 的结构化值，见下表。
    */
    @JsonProperty("SecretData")
    private String secretData;

    /**
    * 用于加密凭据的 KMS 密钥 ID。
    */
    @JsonProperty("KmsKeyId")
    private String kmsKeyId;

    /**
    * 托管 RDS 凭据关联的实例 ID。
    */
    @JsonProperty("RdsInstanceId")
    private String rdsInstanceId;

    /**
    * 托管 BCC 凭据关联的实例 ID。
    */
    @JsonProperty("BccInstanceId")
    private String bccInstanceId;

    /**
    * 凭据描述。
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 是否开启轮转。
    */
    @JsonProperty("RotateEnable")
    private Boolean rotateEnable;

    /**
    * 轮转周期。
    */
    @JsonProperty("RotateInterval")
    private Integer rotateInterval;

    /**
    * 初始凭据版本。
    */
    @JsonProperty("SecretVersion")
    private String secretVersion;

    /**
    * RDS：账户列表，最多 2 个。
    */
    @JsonProperty("Accounts")
    private List<AccountModel> accounts;

    /**
    * RDS：账户名，2–16 个字符；由小写字母、数字或下划线组成，以字母开头、以字母或数字结尾，不能重复使用现有账户名。单账户创建按特权账号规则，双账户创建按普通账号规则。
    */
    @JsonProperty("Accounts[].Account")
    private String accountsAccount;

    /**
    * RDS：密码，8–32 个字符，至少包含大写字母、小写字母、数字、特殊字符中的两类；特殊字符限 `!@#$%^*()`。
    */
    @JsonProperty("Accounts[].Password")
    private String accountsPassword;

    /**
    * BCC：登录用户名。官网说明当前仅特权账户可开启轮转，例如 Linux `root`、Windows `Administrator`。
    */
    @JsonProperty("UserName")
    private String userName;

    /**
    * BCC：登录密码，与 SSH 密钥对二选一；特殊字符限 `!@#$%^*()`。
    */
    @JsonProperty("Password")
    private String password;

    /**
    * BCC：SSH 私钥；官网说明密钥材料为 DER 编码的十六进制形式。
    */
    @JsonProperty("PrivateKey")
    private String privateKey;

    /**
    * BCC：SSH 公钥。
    */
    @JsonProperty("PublicKey")
    private String publicKey;

    public String getSecreteName() {
        return secreteName;
    }

    public CreateSecretRequest setSecreteName(String secreteName) {
        this.secreteName = secreteName;
        return this;
    }

    public String getSecretType() {
        return secretType;
    }

    public CreateSecretRequest setSecretType(String secretType) {
        this.secretType = secretType;
        return this;
    }

    public String getSecretData() {
        return secretData;
    }

    public CreateSecretRequest setSecretData(String secretData) {
        this.secretData = secretData;
        return this;
    }

    public String getKmsKeyId() {
        return kmsKeyId;
    }

    public CreateSecretRequest setKmsKeyId(String kmsKeyId) {
        this.kmsKeyId = kmsKeyId;
        return this;
    }

    public String getRdsInstanceId() {
        return rdsInstanceId;
    }

    public CreateSecretRequest setRdsInstanceId(String rdsInstanceId) {
        this.rdsInstanceId = rdsInstanceId;
        return this;
    }

    public String getBccInstanceId() {
        return bccInstanceId;
    }

    public CreateSecretRequest setBccInstanceId(String bccInstanceId) {
        this.bccInstanceId = bccInstanceId;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateSecretRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Boolean getRotateEnable() {
        return rotateEnable;
    }

    public CreateSecretRequest setRotateEnable(Boolean rotateEnable) {
        this.rotateEnable = rotateEnable;
        return this;
    }

    public Integer getRotateInterval() {
        return rotateInterval;
    }

    public CreateSecretRequest setRotateInterval(Integer rotateInterval) {
        this.rotateInterval = rotateInterval;
        return this;
    }

    public String getSecretVersion() {
        return secretVersion;
    }

    public CreateSecretRequest setSecretVersion(String secretVersion) {
        this.secretVersion = secretVersion;
        return this;
    }

    public List<AccountModel> getAccounts() {
        return accounts;
    }

    public CreateSecretRequest setAccounts(List<AccountModel> accounts) {
        this.accounts = accounts;
        return this;
    }

    public String getAccountsAccount() {
        return accountsAccount;
    }

    public CreateSecretRequest setAccountsAccount(String accountsAccount) {
        this.accountsAccount = accountsAccount;
        return this;
    }

    public String getAccountsPassword() {
        return accountsPassword;
    }

    public CreateSecretRequest setAccountsPassword(String accountsPassword) {
        this.accountsPassword = accountsPassword;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public CreateSecretRequest setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public CreateSecretRequest setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getPrivateKey() {
        return privateKey;
    }

    public CreateSecretRequest setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public String getPublicKey() {
        return publicKey;
    }

    public CreateSecretRequest setPublicKey(String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

}
