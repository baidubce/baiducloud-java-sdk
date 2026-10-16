package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListVersionsByFunctionResponse extends BaseBceResponse {

    /**
    * versions
    */
    @JsonProperty("Versions")
    private List<FunctionConfiguration> versions;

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
