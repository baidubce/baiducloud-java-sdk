package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubObjectItem {
    /**
     * 对象类型，固定为 **table**。
     */
    private String type;

    /**
     * 集合名称。
     */
    private String name;

    /**
     * 恢复后的集合名称。
     */
    private String newName;

    public SubObjectItem setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public SubObjectItem setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public SubObjectItem setNewName(String newName) {
        this.newName = newName;
        return this;
    }

    public String getNewName() {
        return this.newName;
    }

    @Override
    public String toString() {
        return "SubObjectItem{" + "type=" + type + "\n" + "name=" + name + "\n" + "newName=" + newName + "\n" + "}";
    }

}