package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Statistics {
    /**
     * 执行耗时（毫秒）
     */
    private Long executionTimeInMs;

    /**
     * 扫描记录数
     */
    private Long scanCount;

    /**
     * 扫描数据量（字节）
     */
    private Long scanBytes;

    /**
     * 扫描日志的时间直方图，仅部分查询返回
     */
    private Object histogram;

    public Statistics setExecutionTimeInMs(Long executionTimeInMs) {
        this.executionTimeInMs = executionTimeInMs;
        return this;
    }

    public Long getExecutionTimeInMs() {
        return this.executionTimeInMs;
    }

    public Statistics setScanCount(Long scanCount) {
        this.scanCount = scanCount;
        return this;
    }

    public Long getScanCount() {
        return this.scanCount;
    }

    public Statistics setScanBytes(Long scanBytes) {
        this.scanBytes = scanBytes;
        return this;
    }

    public Long getScanBytes() {
        return this.scanBytes;
    }

    public Statistics setHistogram(Object histogram) {
        this.histogram = histogram;
        return this;
    }

    public Object getHistogram() {
        return this.histogram;
    }

    @Override
    public String toString() {
        return "Statistics{" + "executionTimeInMs=" + executionTimeInMs + "\n" + "scanCount=" + scanCount + "\n" + "scanBytes=" + scanBytes + "\n" + "histogram=" + histogram
                + "\n" + "}";
    }

}