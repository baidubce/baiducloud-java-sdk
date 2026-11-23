package com.baidubce.dbsc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TableColumnItem {
    /**
     * 数据库名称
     */
    private String schemaName;

    /**
     * 表名称
     */
    private String tableName;

    /**
     * 字段名称
     */
    private String columnName;

    /**
     * 字段序号
     */
    private Long position;

    /**
     * 字段类型
     */
    private String type;

    /**
     * 字符集
     */
    private String charset;

    /**
     * 字符集校对规则
     */
    private String collation;

    /**
     * 字段长度
     */
    private Long length;

    /**
     * 是否可空
     */
    private String nullable;

    /**
     * 字段注释
     */
    private String comment;

    /**
     * 默认值
     */
    private String defaultValue;

    public TableColumnItem setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }

    public String getSchemaName() {
        return this.schemaName;
    }

    public TableColumnItem setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }

    public String getTableName() {
        return this.tableName;
    }

    public TableColumnItem setColumnName(String columnName) {
        this.columnName = columnName;
        return this;
    }

    public String getColumnName() {
        return this.columnName;
    }

    public TableColumnItem setPosition(Long position) {
        this.position = position;
        return this;
    }

    public Long getPosition() {
        return this.position;
    }

    public TableColumnItem setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public TableColumnItem setCharset(String charset) {
        this.charset = charset;
        return this;
    }

    public String getCharset() {
        return this.charset;
    }

    public TableColumnItem setCollation(String collation) {
        this.collation = collation;
        return this;
    }

    public String getCollation() {
        return this.collation;
    }

    public TableColumnItem setLength(Long length) {
        this.length = length;
        return this;
    }

    public Long getLength() {
        return this.length;
    }

    public TableColumnItem setNullable(String nullable) {
        this.nullable = nullable;
        return this;
    }

    public String getNullable() {
        return this.nullable;
    }

    public TableColumnItem setComment(String comment) {
        this.comment = comment;
        return this;
    }

    public String getComment() {
        return this.comment;
    }

    public TableColumnItem setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    @Override
    public String toString() {
        return "TableColumnItem{" + "schemaName=" + schemaName + "\n" + "tableName=" + tableName + "\n" + "columnName=" + columnName + "\n" + "position=" + position + "\n"
                + "type=" + type + "\n" + "charset=" + charset + "\n" + "collation=" + collation + "\n" + "length=" + length + "\n" + "nullable=" + nullable + "\n" + "comment="
                + comment + "\n" + "defaultValue=" + defaultValue + "\n" + "}";
    }

}