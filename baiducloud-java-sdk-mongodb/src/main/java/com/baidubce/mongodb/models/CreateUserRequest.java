package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateUserRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 用户名称
    */
    private String name;

    /**
    * MongoDB账号的密码，8-32位字符，英文，数字和符号必须同时存在，符号仅限!#$%^\*()。 密码需要加密传输，密码一律采用AES 128位加密算法进行加密，用SK作为密钥，加密后生成的二进制字节流需要转成十六进制，并以字符串的形式传到服务端。步骤如下： byte[] bCiphertext= AES(明文,SK) String
    * strHex = HexStr(bCiphertext)
    */
    private String password;

    /**
    * 用户备注信息
    */
    private String description;

    /**
    * 用户权限列表
    */
    private List<RoleInfo> roles;

    public String getInstanceId() {
        return instanceId;
    }

    public CreateUserRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateUserRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public CreateUserRequest setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateUserRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<RoleInfo> getRoles() {
        return roles;
    }

    public CreateUserRequest setRoles(List<RoleInfo> roles) {
        this.roles = roles;
        return this;
    }

}
