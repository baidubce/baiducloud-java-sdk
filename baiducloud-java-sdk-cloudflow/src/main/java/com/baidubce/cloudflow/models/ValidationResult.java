package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ValidationResult {
    /**
     * 校验完成对象数
     */
    private Integer finishedCount;

    /**
     * 校验完成字节数
     */
    private Integer finishedBytes;

    /**
     * 校验失败对象数
     */
    private Integer failedCount;

    public ValidationResult setFinishedCount(Integer finishedCount) {
        this.finishedCount = finishedCount;
        return this;
    }

    public Integer getFinishedCount() {
        return this.finishedCount;
    }

    public ValidationResult setFinishedBytes(Integer finishedBytes) {
        this.finishedBytes = finishedBytes;
        return this;
    }

    public Integer getFinishedBytes() {
        return this.finishedBytes;
    }

    public ValidationResult setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Integer getFailedCount() {
        return this.failedCount;
    }

    @Override
    public String toString() {
        return "ValidationResult{" + "finishedCount=" + finishedCount + "\n" + "finishedBytes=" + finishedBytes + "\n" + "failedCount=" + failedCount + "\n" + "}";
    }

}