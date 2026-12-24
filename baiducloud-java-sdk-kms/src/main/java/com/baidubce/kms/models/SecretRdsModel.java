package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecretRdsModel {
    /**
     * RDS 账户名。
     */
    @JsonProperty("Account")
    private String account;

    /**
     * RDS 账户密码。
     */
    @JsonProperty("Password")
    private String password;

    public SecretRdsModel setAccount(String account) {
        this.account = account;
        return this;
    }

    public String getAccount() {
        return this.account;
    }

    public SecretRdsModel setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getPassword() {
        return this.password;
    }

    @Override
    public String toString() {
        return "SecretRdsModel{" + "account=" + account + "\n" + "password=" + password + "\n" + "}";
    }

}