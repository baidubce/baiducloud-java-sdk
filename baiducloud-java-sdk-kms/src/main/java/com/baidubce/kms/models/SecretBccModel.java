package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecretBccModel {
    /**
     * BCC 账户名。
     */
    @JsonProperty("UserName")
    private String userName;

    /**
     * BCC 密码。
     */
    @JsonProperty("Password")
    private String password;

    /**
     * SSH 私钥，与密码不同时返回。
     */
    @JsonProperty("PrivateKey")
    private String privateKey;

    /**
     * SSH 公钥，与密码不同时返回。
     */
    @JsonProperty("PublicKey")
    private String publicKey;

    /**
     * SSH 密钥对指纹，与密码不同时返回。
     */
    @JsonProperty("FingerPrint")
    private String fingerPrint;

    public SecretBccModel setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getUserName() {
        return this.userName;
    }

    public SecretBccModel setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getPassword() {
        return this.password;
    }

    public SecretBccModel setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public String getPrivateKey() {
        return this.privateKey;
    }

    public SecretBccModel setPublicKey(String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public String getPublicKey() {
        return this.publicKey;
    }

    public SecretBccModel setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
        return this;
    }

    public String getFingerPrint() {
        return this.fingerPrint;
    }

    @Override
    public String toString() {
        return "SecretBccModel{" + "userName=" + userName + "\n" + "password=" + password + "\n" + "privateKey=" + privateKey + "\n" + "publicKey=" + publicKey + "\n"
                + "fingerPrint=" + fingerPrint + "\n" + "}";
    }

}