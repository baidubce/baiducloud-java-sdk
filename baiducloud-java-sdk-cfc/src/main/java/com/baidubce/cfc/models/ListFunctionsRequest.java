package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListFunctionsRequest extends BaseBceRequest {

    /**
    * functionVersion
    */
    @JsonIgnore
    private String functionVersion;

    /**
    * marker
    */
    @JsonIgnore
    private String marker;

    /**
    * maxItems
    */
    @JsonIgnore
    private Integer maxItems;

    /**
    * page
    */
    @JsonIgnore
    private Integer page;

    /**
    * pageSize
    */
    @JsonIgnore
    private Integer pageSize;

    /**
    * searchFN
    */
    @JsonIgnore
    private String searchFN;

    /**
    * runtime
    */
    @JsonIgnore
    private String runtime;

    /**
    * serviceName
    */
    @JsonIgnore
    private String serviceName;

    public String getFunctionVersion() {
        return functionVersion;
    }

    public ListFunctionsRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public ListFunctionsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxItems() {
        return maxItems;
    }

    public ListFunctionsRequest setMaxItems(Integer maxItems) {
        this.maxItems = maxItems;
        return this;
    }

    public Integer getPage() {
        return page;
    }

    public ListFunctionsRequest setPage(Integer page) {
        this.page = page;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public ListFunctionsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getSearchFN() {
        return searchFN;
    }

    public ListFunctionsRequest setSearchFN(String searchFN) {
        this.searchFN = searchFN;
        return this;
    }

    public String getRuntime() {
        return runtime;
    }

    public ListFunctionsRequest setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public String getServiceName() {
        return serviceName;
    }

    public ListFunctionsRequest setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }

}
