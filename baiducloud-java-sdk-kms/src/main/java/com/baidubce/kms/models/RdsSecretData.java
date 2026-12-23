package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** 创建 RDS 凭据时写入 SecretData 的账户信息。 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RdsSecretData {

    /**
     * RDS 账户列表，最多两个账户。
     */
    @JsonProperty("Accounts")
    private List<AccountModel> accounts;

    public List<AccountModel> getAccounts() {
        return accounts;
    }

    public RdsSecretData setAccounts(List<AccountModel> accounts) {
        this.accounts = accounts;
        return this;
    }
}
