package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Datasource {
    /**
     * 整体替换。不传或[]表示不限制应用。
     */
    private List<String> services;

    /**
     * 整体替换。不传或空字符串表示不过滤。
     */
    private String filter;

    public Datasource setServices(List<String> services) {
        this.services = services;
        return this;
    }

    public List<String> getServices() {
        return this.services;
    }

    public Datasource setFilter(String filter) {
        this.filter = filter;
        return this;
    }

    public String getFilter() {
        return this.filter;
    }

    @Override
    public String toString() {
        return "Datasource{" + "services=" + services + "\n" + "filter=" + filter + "\n" + "}";
    }

}