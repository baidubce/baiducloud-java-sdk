package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Relation {
    /**
     * 触发器 ID
     */
    @JsonProperty("RelationId")
    private String relationId;

    /**
     * 关联策略的 statement-id
     */
    @JsonProperty("Sid")
    private String sid;

    /**
     * 触发源
     */
    @JsonProperty("Source")
    private String source;

    /**
     * 触发函数 BRN
     */
    @JsonProperty("Target")
    private String target;

    /**
     * data
     */
    @JsonProperty("Data")
    private RelationConfiguration data;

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

    public Relation setData(RelationConfiguration data) {
        this.data = data;
        return this;
    }

    public RelationConfiguration getData() {
        return this.data;
    }

    @Override
    public String toString() {
        return "Relation{" + "relationId=" + relationId + "\n" + "sid=" + sid + "\n" + "source=" + source + "\n" + "target=" + target + "\n" + "data=" + data + "\n" + "}";
    }

}