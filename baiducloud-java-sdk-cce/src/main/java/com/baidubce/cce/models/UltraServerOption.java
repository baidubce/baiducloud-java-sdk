package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UltraServerOption {
    /**
     * 超节点ID
     */
    private String ultraServerID;

    public UltraServerOption setUltraServerID(String ultraServerID) {
        this.ultraServerID = ultraServerID;
        return this;
    }

    public String getUltraServerID() {
        return this.ultraServerID;
    }

    @Override
    public String toString() {
        return "UltraServerOption{" + "ultraServerID=" + ultraServerID + "\n" + "}";
    }

}