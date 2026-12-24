package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListVersionsByFunctionResponse extends BaseBceResponse {

    /**
    * 当前页的版本及其函数配置。
    */
    @JsonProperty("Versions")
    private List<FunctionConfiguration> versions;

    /**
    * 下一页起始偏移量。返回值中没有该字段时，说明没有下一页。
    */
    @JsonProperty("NextMarker")
    private String nextMarker;

    public List<FunctionConfiguration> getVersions() {
        return versions;
    }

    public ListVersionsByFunctionResponse setVersions(List<FunctionConfiguration> versions) {
        this.versions = versions;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListVersionsByFunctionResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "ListVersionsByFunctionResponse{" + "versions=" + versions + "\n" + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
