package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecurityGroupModel {
    /**
     * 安全组短 ID。
     */
    private String shortId;

    /**
     * 安全组 UUID。
     */
    private String uuid;

    /**
     * 安全组名称。
     */
    private String name;

    /**
     * 安全组描述。
     */
    private String desc;

    /**
     * 安全组所属 VPC ID。
     */
    private String vpcId;

    public SecurityGroupModel setShortId(String shortId) {
        this.shortId = shortId;
        return this;
    }

    public String getShortId() {
        return this.shortId;
    }

    public SecurityGroupModel setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    public String getUuid() {
        return this.uuid;
    }

    public SecurityGroupModel setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public SecurityGroupModel setDesc(String desc) {
        this.desc = desc;
        return this;
    }

    public String getDesc() {
        return this.desc;
    }

    public SecurityGroupModel setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    @Override
    public String toString() {
        return "SecurityGroupModel{" + "shortId=" + shortId + "\n" + "uuid=" + uuid + "\n" + "name=" + name + "\n" + "desc=" + desc + "\n" + "vpcId=" + vpcId + "\n" + "}";
    }

}