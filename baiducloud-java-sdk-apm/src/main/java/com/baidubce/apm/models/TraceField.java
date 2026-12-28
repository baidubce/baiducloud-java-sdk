package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TraceField {
    /**
     * 源字段名称。
     */
    private String name;

    /**
     * 数据源类型 SPAN: span粒度。trace中任意span命中，则trace命中。 TRACE: trace粒度。trace命中才算命中。
     */
    private String type;

    public TraceField setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TraceField setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    @Override
    public String toString() {
        return "TraceField{" + "name=" + name + "\n" + "type=" + type + "\n" + "}";
    }

}