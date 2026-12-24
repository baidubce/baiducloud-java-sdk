package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Relation {
    /**
     * 触发器关系标识。更新或删除时使用列表中对应的值。
     */
    @JsonProperty("RelationId")
    private String relationId;

    /**
     * 触发器关联的授权策略语句 ID。
     */
    @JsonProperty("Sid")
    private String sid;

    /**
     * 触发源标识，格式取决于触发器类型。
     */
    @JsonProperty("Source")
    private String source;

    /**
     * 触发器绑定的目标函数 BRN。
     */
    @JsonProperty("Target")
    private String target;

    /**
     * data
     */
    @JsonProperty("Data")
    private RelationResponseConfiguration data;

    public Relation setRelationId(String relationId) {
        this.relationId = relationId;
        return this;
    }

    public String getRelationId() {
        return this.relationId;
    }

    public Relation setSid(String sid) {
        this.sid = sid;
        return this;
    }

    public String getSid() {
        return this.sid;
    }

    public Relation setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public Relation setTarget(String target) {
        this.target = target;
        return this;
    }

    public String getTarget() {
        return this.target;
    }

    public Relation setData(RelationResponseConfiguration data) {
        this.data = data;
        return this;
    }

    public RelationResponseConfiguration getData() {
        return this.data;
    }

    @Override
    public String toString() {
        return "Relation{" + "relationId=" + relationId + "\n" + "sid=" + sid + "\n" + "source=" + source + "\n" + "target=" + target + "\n" + "data=" + data + "\n" + "}";
    }

}