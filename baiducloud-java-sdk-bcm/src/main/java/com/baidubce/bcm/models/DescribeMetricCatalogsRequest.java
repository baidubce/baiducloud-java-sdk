package com.baidubce.bcm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeMetricCatalogsRequest extends BaseBceRequest {

    /**
    * locale
    */
    @JsonIgnore
    private String locale;

    /**
    * 云产品标识，可通过DescribeResourceCatalogs接口获取，例如BCE_BCC
    */
    private String scope;

    /**
    * 资源类型标识，可通过DescribeResourceCatalogs接口获取，例如Instance
    */
    private String resourceType;

    /**
    * 一级指标目录名称。按名称过滤目录时使用，名称匹配不区分大小写。未匹配时返回空数组
    */
    private String catalog;

    /**
    * 指标属性过滤条件列表。多个条件需同时满足。可按指标标签或维度是否存在过滤，不支持按实际维度值过滤。例如 key 为 Host、value 为空字符串时，op 为 != 表示包含 Host，op 为 = 表示不包含 Host
    */
    private List<MetricFilter> filters;

    /**
    * 指标必须同时包含所有指定维度。仅匹配 metricDimensions，不包含 resourceIdentifiers
    */
    private List<String> includingDimensions;

    /**
    * 指标不能包含任一指定维度。仅匹配 metricDimensions，不包含 resourceIdentifiers
    */
    private List<String> excludingDimensions;

    public String getLocale() {
        return locale;
    }

    public DescribeMetricCatalogsRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }

    public String getScope() {
        return scope;
    }

    public DescribeMetricCatalogsRequest setScope(String scope) {
        this.scope = scope;
        return this;
    }

    public String getResourceType() {
        return resourceType;
    }

    public DescribeMetricCatalogsRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public String getCatalog() {
        return catalog;
    }

    public DescribeMetricCatalogsRequest setCatalog(String catalog) {
        this.catalog = catalog;
        return this;
    }

    public List<MetricFilter> getFilters() {
        return filters;
    }

    public DescribeMetricCatalogsRequest setFilters(List<MetricFilter> filters) {
        this.filters = filters;
        return this;
    }

    public List<String> getIncludingDimensions() {
        return includingDimensions;
    }

    public DescribeMetricCatalogsRequest setIncludingDimensions(List<String> includingDimensions) {
        this.includingDimensions = includingDimensions;
        return this;
    }

    public List<String> getExcludingDimensions() {
        return excludingDimensions;
    }

    public DescribeMetricCatalogsRequest setExcludingDimensions(List<String> excludingDimensions) {
        this.excludingDimensions = excludingDimensions;
        return this;
    }

}
