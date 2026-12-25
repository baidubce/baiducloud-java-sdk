package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ValidationMethodConfig {
    /**
     * 是否启用CRC64 ECMA校验
     */
    private Boolean enableCRC64ECMAValidation;

    /**
     * 是否启用MD5校验
     */
    private Boolean enableMD5Validation;

    public ValidationMethodConfig setEnableCRC64ECMAValidation(Boolean enableCRC64ECMAValidation) {
        this.enableCRC64ECMAValidation = enableCRC64ECMAValidation;
        return this;
    }

    public Boolean getEnableCRC64ECMAValidation() {
        return this.enableCRC64ECMAValidation;
    }

    public ValidationMethodConfig setEnableMD5Validation(Boolean enableMD5Validation) {
        this.enableMD5Validation = enableMD5Validation;
        return this;
    }

    public Boolean getEnableMD5Validation() {
        return this.enableMD5Validation;
    }

    @Override
    public String toString() {
        return "ValidationMethodConfig{" + "enableCRC64ECMAValidation=" + enableCRC64ECMAValidation + "\n" + "enableMD5Validation=" + enableMD5Validation + "\n" + "}";
    }

}