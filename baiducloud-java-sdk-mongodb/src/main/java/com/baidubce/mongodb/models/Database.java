package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Database {
    /**
     * 数据库名称
     */
    private String name;

    /**
     * 数据库备注信息
     */
    private String description;

    public Database setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Database setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        return "Database{" + "name=" + name + "\n" + "description=" + description + "\n" + "}";
    }

}