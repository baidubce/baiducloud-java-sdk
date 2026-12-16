package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeAccountPasswordRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * MongoDB账号的密码，8-32位字符，英文，数字和符号必须同时存在，符号仅限!#$%^\*()。 密码需要加密传输，密码一律采用AES 128位加密算法进行加密，用SK作为密钥，加密后生成的二进制字节流需要转成十六进制，并以字符串的形式传到服务端。步骤如下： byte[] bCiphertext= AES(明文,SK) String
    * strHex = HexStr(bCiphertext)
    */
    private String accountPassword;

    /**
    * 用户名称，默认为root
    */
    private String accountName;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ChangeAccountPasswordRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getAccountPassword() {
        return accountPassword;
    }

    public ChangeAccountPasswordRequest setAccountPassword(String accountPassword) {
        this.accountPassword = accountPassword;
        return this;
    }

    public String getAccountName() {
        return accountName;
    }

    public ChangeAccountPasswordRequest setAccountName(String accountName) {
        this.accountName = accountName;
        return this;
    }

}
