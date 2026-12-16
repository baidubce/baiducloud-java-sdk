package com.baidubce.mongodb.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TableRestoreItem {
    /**
     * 对象类型，固定为 **database**。
     */
    private String type;

    /**
     * 数据库名称。
     */
    private String name;

    /**
     * 恢复后的数据库名称。
     */
    private String newName;

    /**
     * 数据库包含的集合列表。为空时表示恢复整个数据库。
     */
    private List<SubObjectItem> subObjects;

    public TableRestoreItem setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public TableRestoreItem setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TableRestoreItem setNewName(String newName) {
        this.newName = newName;
        return this;
    }

    public String getNewName() {
        return this.newName;
    }

    public TableRestoreItem setSubObjects(List<SubObjectItem> subObjects) {
        this.subObjects = subObjects;
        return this;
    }

    public List<SubObjectItem> getSubObjects() {
        return this.subObjects;
    }

    @Override
    public String toString() {
        return "TableRestoreItem{" + "type=" + type + "\n" + "name=" + name + "\n" + "newName=" + newName + "\n" + "subObjects=" + subObjects + "\n" + "}";
    }

}