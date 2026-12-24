package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountModel {
    /**
     * RDS：账户名，2–16 个字符；由小写字母、数字或下划线组成，以字母开头、以字母或数字结尾，不能重复使用现有账户名。单账户创建按特权账号规则，双账户创建按普通账号规则。
     */
    @JsonProperty("Account")
    private String account;

    /**
     * RDS：密码，8–32 个字符，至少包含大写字母、小写字母、数字、特殊字符中的两类；特殊字符限 `!@#$%^*()`。
     */
    @JsonProperty("Password")
    private String password;

    public AccountModel setAccount(String account) {
        this.account = account;
        return this;
    }

    public String getAccount() {
        return this.account;
    }

    public AccountModel setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getPassword() {
        return this.password;
    }

    @Override
    public String toString() {
        return "AccountModel{" + "account=" + account + "\n" + "password=" + password + "\n" + "}";
    }

}