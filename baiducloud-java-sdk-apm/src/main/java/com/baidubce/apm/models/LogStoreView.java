package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LogStoreView {
    /**
     * 日志项目名。
     */
    private String project;

    /**
     * 日志集名称。
     */
    private String name;

    public LogStoreView setProject(String project) {
        this.project = project;
        return this;
    }

    public String getProject() {
        return this.project;
    }

    public LogStoreView setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "LogStoreView{" + "project=" + project + "\n" + "name=" + name + "\n" + "}";
    }

}