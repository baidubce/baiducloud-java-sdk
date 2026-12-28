package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DatasourceView {
    /**
     * 数据源类型 SPAN: span粒度。trace中任意span命中，则trace命中。 TRACE: trace粒度。trace命中才算命中。
     */
    private String type;

    /**
     * logStore
     */
    private LogStoreView logStore;

    /**
     * 可用作span粒度筛选的字段列表。
     */
    private List<TraceField> fields;

    public DatasourceView setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public DatasourceView setLogStore(LogStoreView logStore) {
        this.logStore = logStore;
        return this;
    }

    public LogStoreView getLogStore() {
        return this.logStore;
    }

    public DatasourceView setFields(List<TraceField> fields) {
        this.fields = fields;
        return this;
    }

    public List<TraceField> getFields() {
        return this.fields;
    }

    @Override
    public String toString() {
        return "DatasourceView{" + "type=" + type + "\n" + "logStore=" + logStore + "\n" + "fields=" + fields + "\n" + "}";
    }

}