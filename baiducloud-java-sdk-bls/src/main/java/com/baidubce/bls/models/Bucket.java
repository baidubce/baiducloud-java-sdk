package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Bucket {
    /**
     * 桶的对齐起点（毫秒时间戳）
     */
    private Long key;

    /**
     * 时间区间内的文档数量
     */
    @JsonProperty("doc_count")
    private Long docCount;

    /**
     * 桶实际开始时间（毫秒时间戳）。首桶夹到查询开始时间
     */
    private Long start;

    /**
     * 桶实际结束时间（毫秒时间戳）。末桶夹到查询结束时间
     */
    private Long end;

    /**
     * 桶内日志条数。没有日志的时间段也会返回 `count=0` 的桶，保证时间轴连续
     */
    private Long count;

    public Bucket setKey(Long key) {
        this.key = key;
        return this;
    }

    public Long getKey() {
        return this.key;
    }

    public Bucket setDocCount(Long docCount) {
        this.docCount = docCount;
        return this;
    }

    public Long getDocCount() {
        return this.docCount;
    }

    public Bucket setStart(Long start) {
        this.start = start;
        return this;
    }

    public Long getStart() {
        return this.start;
    }

    public Bucket setEnd(Long end) {
        this.end = end;
        return this;
    }

    public Long getEnd() {
        return this.end;
    }

    public Bucket setCount(Long count) {
        this.count = count;
        return this;
    }

    public Long getCount() {
        return this.count;
    }

    @Override
    public String toString() {
        return "Bucket{" + "key=" + key + "\n" + "docCount=" + docCount + "\n" + "start=" + start + "\n" + "end=" + end + "\n" + "count=" + count + "\n" + "}";
    }

}