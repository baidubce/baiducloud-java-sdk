package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListAliasesResponse extends BaseBceResponse {

    /**
    * 符合条件的别名列表。
    */
    @JsonProperty("Aliases")
    private List<AliasConfiguration> aliases;

    /**
    * 下一页起始偏移量。返回值中没有该字段时，说明没有下一页。
    */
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
