package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListAliasesResponse extends BaseBceResponse {

    /**
    * aliases
    */
    @JsonProperty("Aliases")
    private List<AliasConfiguration> aliases;

    @JsonProperty("NextMarker")
    private String nextMarker;

    public List<AliasConfiguration> getAliases() {
        return aliases;
    }

    public ListAliasesResponse setAliases(List<AliasConfiguration> aliases) {
        this.aliases = aliases;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListAliasesResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "ListAliasesResponse{" + "aliases=" + aliases + "\n" + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
