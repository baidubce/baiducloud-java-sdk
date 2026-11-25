package com.baidubce.rds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEncryptPolicyRequest {
    /**
     * encryptStrategy
     */
    private EncryptPolicyRequest encryptStrategy;

    public UpdateEncryptPolicyRequest setEncryptStrategy(EncryptPolicyRequest encryptStrategy) {
        this.encryptStrategy = encryptStrategy;
        return this;
    }

    public EncryptPolicyRequest getEncryptStrategy() {
        return this.encryptStrategy;
    }

    @Override
    public String toString() {
        return "UpdateEncryptPolicyRequest{" + "encryptStrategy=" + encryptStrategy + "\n" + "}";
    }

}