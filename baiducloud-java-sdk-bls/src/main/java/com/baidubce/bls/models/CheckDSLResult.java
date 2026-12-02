package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckDSLResult {
    /**
     * 语句是否可用。语法错误、目标个数超限或目标日志集无权限时为 false
     */
    private Boolean valid;

    /**
     * `valid` 为 false 时的原因，例如语法错误信息、`dest count is limited to {n}`、`no dest logstore auth`；合法时为空串
     */
    private String message;

    public CheckDSLResult setValid(Boolean valid) {
        this.valid = valid;
        return this;
    }

    public Boolean getValid() {
        return this.valid;
    }

    public CheckDSLResult setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return "CheckDSLResult{" + "valid=" + valid + "\n" + "message=" + message + "\n" + "}";
    }

}