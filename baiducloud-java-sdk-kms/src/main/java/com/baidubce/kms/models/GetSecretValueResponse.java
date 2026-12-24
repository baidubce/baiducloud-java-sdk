package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetSecretValueResponse extends BaseBceResponse {

    /**
    * 凭据 ID。
    */
    @JsonProperty("SecretId")
    private String secretId;

    /**
    * 返回的凭据版本。
    */
    @JsonProperty("SecretVersion")
    private String secretVersion;

    /**
    * 通用凭据内容，仅通用类型时返回。
    */
    @JsonProperty("SecretGenericData")
    private String secretGenericData;

    /**
    * RDS 凭据内容，仅 RDS 类型时返回。
    */
    @JsonProperty("SecretRdsData")
    private List<SecretRdsModel> secretRdsData;

    /**
    * RDS 账户名。
    */
    @JsonProperty("SecretRdsData[].Account")
    private String secretRdsDataAccount;

    /**
    * RDS 账户密码。
    */
    @JsonProperty("SecretRdsData[].Password")
    private String secretRdsDataPassword;

    /**
    * BCC 凭据内容，仅 BCC 类型时返回。
    */
    @JsonProperty("SecretBccData")
    private List<SecretBccModel> secretBccData;

    /**
    * BCC 账户名。
    */
    @JsonProperty("SecretBccData[].UserName")
    private String secretBccDataUserName;

    /**
    * BCC 密码。
    */
    @JsonProperty("SecretBccData[].Password")
    private String secretBccDataPassword;

    /**
    * SSH 私钥，与密码不同时返回。
    */
    @JsonProperty("SecretBccData[].PrivateKey")
    private String secretBccDataPrivateKey;

    /**
    * SSH 公钥，与密码不同时返回。
    */
    @JsonProperty("SecretBccData[].PublicKey")
    private String secretBccDataPublicKey;

    /**
    * SSH 密钥对指纹，与密码不同时返回。
    */
    @JsonProperty("SecretBccData[].FingerPrint")
    private String secretBccDataFingerPrint;

    /**
    * 处于轮转周期的账号。
    */
    @JsonProperty("RotateAccount")
    private String rotateAccount;

    public String getSecretId() {
        return secretId;
    }

    public GetSecretValueResponse setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    public String getSecretVersion() {
        return secretVersion;
    }

    public GetSecretValueResponse setSecretVersion(String secretVersion) {
        this.secretVersion = secretVersion;
        return this;
    }

    public String getSecretGenericData() {
        return secretGenericData;
    }

    public GetSecretValueResponse setSecretGenericData(String secretGenericData) {
        this.secretGenericData = secretGenericData;
        return this;
    }

    public List<SecretRdsModel> getSecretRdsData() {
        return secretRdsData;
    }

    public GetSecretValueResponse setSecretRdsData(List<SecretRdsModel> secretRdsData) {
        this.secretRdsData = secretRdsData;
        return this;
    }

    public String getSecretRdsDataAccount() {
        return secretRdsDataAccount;
    }

    public GetSecretValueResponse setSecretRdsDataAccount(String secretRdsDataAccount) {
        this.secretRdsDataAccount = secretRdsDataAccount;
        return this;
    }

    public String getSecretRdsDataPassword() {
        return secretRdsDataPassword;
    }

    public GetSecretValueResponse setSecretRdsDataPassword(String secretRdsDataPassword) {
        this.secretRdsDataPassword = secretRdsDataPassword;
        return this;
    }

    public List<SecretBccModel> getSecretBccData() {
        return secretBccData;
    }

    public GetSecretValueResponse setSecretBccData(List<SecretBccModel> secretBccData) {
        this.secretBccData = secretBccData;
        return this;
    }

    public String getSecretBccDataUserName() {
        return secretBccDataUserName;
    }

    public GetSecretValueResponse setSecretBccDataUserName(String secretBccDataUserName) {
        this.secretBccDataUserName = secretBccDataUserName;
        return this;
    }

    public String getSecretBccDataPassword() {
        return secretBccDataPassword;
    }

    public GetSecretValueResponse setSecretBccDataPassword(String secretBccDataPassword) {
        this.secretBccDataPassword = secretBccDataPassword;
        return this;
    }

    public String getSecretBccDataPrivateKey() {
        return secretBccDataPrivateKey;
    }

    public GetSecretValueResponse setSecretBccDataPrivateKey(String secretBccDataPrivateKey) {
        this.secretBccDataPrivateKey = secretBccDataPrivateKey;
        return this;
    }

    public String getSecretBccDataPublicKey() {
        return secretBccDataPublicKey;
    }

    public GetSecretValueResponse setSecretBccDataPublicKey(String secretBccDataPublicKey) {
        this.secretBccDataPublicKey = secretBccDataPublicKey;
        return this;
    }

    public String getSecretBccDataFingerPrint() {
        return secretBccDataFingerPrint;
    }

    public GetSecretValueResponse setSecretBccDataFingerPrint(String secretBccDataFingerPrint) {
        this.secretBccDataFingerPrint = secretBccDataFingerPrint;
        return this;
    }

    public String getRotateAccount() {
        return rotateAccount;
    }

    public GetSecretValueResponse setRotateAccount(String rotateAccount) {
        this.rotateAccount = rotateAccount;
        return this;
    }

    @Override
    public String toString() {
        return "GetSecretValueResponse{" + "secretId=" + secretId + "\n" + "secretVersion=" + secretVersion + "\n" + "secretGenericData=" + secretGenericData + "\n"
                + "secretRdsData=" + secretRdsData + "\n" + "secretRdsDataAccount=" + secretRdsDataAccount + "\n" + "secretRdsDataPassword=" + secretRdsDataPassword + "\n"
                + "secretBccData=" + secretBccData + "\n" + "secretBccDataUserName=" + secretBccDataUserName + "\n" + "secretBccDataPassword=" + secretBccDataPassword + "\n"
                + "secretBccDataPrivateKey=" + secretBccDataPrivateKey + "\n" + "secretBccDataPublicKey=" + secretBccDataPublicKey + "\n" + "secretBccDataFingerPrint="
                + secretBccDataFingerPrint + "\n" + "rotateAccount=" + rotateAccount + "\n" + "}";
    }

}
