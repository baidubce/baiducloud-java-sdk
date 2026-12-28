package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalDatasource {
    /**
     * 数据粒度。
     */
    private String granule;

    /**
     * Session空闲超时时间，单位为秒，超过该时间没有新数据则认为Session已结束 granule=SESSION时必填，取值[10, 86400]。其他粒度忽略。
     */
    private Integer sessionIdleTimeoutSeconds;

    /**
     * 应用名称列表。
     */
    private List<String> services;

    /**
     * 数据过滤表达式。
     */
    private String filter;

    /**
     * 过滤条件作用的对象。
     */
    private String filterTarget;

    public EvalDatasource setGranule(String granule) {
        this.granule = granule;
        return this;
    }

    public String getGranule() {
        return this.granule;
    }

    public EvalDatasource setSessionIdleTimeoutSeconds(Integer sessionIdleTimeoutSeconds) {
        this.sessionIdleTimeoutSeconds = sessionIdleTimeoutSeconds;
        return this;
    }

    public Integer getSessionIdleTimeoutSeconds() {
        return this.sessionIdleTimeoutSeconds;
    }

    public EvalDatasource setServices(List<String> services) {
        this.services = services;
        return this;
    }

    public List<String> getServices() {
        return this.services;
    }

    public EvalDatasource setFilter(String filter) {
        this.filter = filter;
        return this;
    }

    public String getFilter() {
        return this.filter;
    }

    public EvalDatasource setFilterTarget(String filterTarget) {
        this.filterTarget = filterTarget;
        return this;
    }

    public String getFilterTarget() {
        return this.filterTarget;
    }

    @Override
    public String toString() {
        return "EvalDatasource{" + "granule=" + granule + "\n" + "sessionIdleTimeoutSeconds=" + sessionIdleTimeoutSeconds + "\n" + "services=" + services + "\n" + "filter="
                + filter + "\n" + "filterTarget=" + filterTarget + "\n" + "}";
    }

}