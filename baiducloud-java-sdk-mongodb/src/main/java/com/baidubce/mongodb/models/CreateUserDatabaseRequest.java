package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateUserDatabaseRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * name
    */
    @JsonIgnore
    private String name;

    /**
    * 集合名称。为确保数据库成功创建，需在创建数据库时必须创建一个collection
    */
    private String collectionName;

    /**
    * 数据库备注信息
    */
    private String description;

    public String getInstanceId() {
        return instanceId;
    }

    public CreateUserDatabaseRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateUserDatabaseRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public CreateUserDatabaseRequest setCollectionName(String collectionName) {
        this.collectionName = collectionName;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateUserDatabaseRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
