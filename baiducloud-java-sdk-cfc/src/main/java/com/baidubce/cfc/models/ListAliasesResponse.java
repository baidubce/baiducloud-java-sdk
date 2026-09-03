package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListAliasesResponse extends BaseBceResponse {

    /**
    * aliases
    */
    @JsonProperty("Aliases")
    private AliasConfiguration aliases;

    public AliasConfiguration getAliases() {
        return aliases;
    }

    public ListAliasesResponse setAliases(AliasConfiguration aliases) {
        this.aliases = aliases;
        return this;
    }

    @Override
    public String toString() {
        return "ListAliasesResponse{" + "aliases=" + aliases + "\n" + "}";
    }

}
