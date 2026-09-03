package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListVersionsByFunctionResponse extends BaseBceResponse {

    /**
    * versions
    */
    @JsonProperty("Versions")
    private FunctionConfiguration versions;

    public FunctionConfiguration getVersions() {
        return versions;
    }

    public ListVersionsByFunctionResponse setVersions(FunctionConfiguration versions) {
        this.versions = versions;
        return this;
    }

    @Override
    public String toString() {
        return "ListVersionsByFunctionResponse{" + "versions=" + versions + "\n" + "}";
    }

}
