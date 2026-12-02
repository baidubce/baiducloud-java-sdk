package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProfilingSection {
    /**
     * 阶段名，如 `mask`、`drain`
     */
    private String name;

    /**
     * 该阶段执行次数
     */
    private Long count;

    /**
     * 累计耗时（毫秒）
     */
    private Double totalMillis;

    /**
     * 单次平均耗时（微秒）
     */
    private Double averageMicros;

    /**
     * 占全部阶段总耗时的百分比，范围 0 到 100
     */
    private Double sharePct;

    public ProfilingSection setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ProfilingSection setCount(Long count) {
        this.count = count;
        return this;
    }

    public Long getCount() {
        return this.count;
    }

    public ProfilingSection setTotalMillis(Double totalMillis) {
        this.totalMillis = totalMillis;
        return this;
    }

    public Double getTotalMillis() {
        return this.totalMillis;
    }

    public ProfilingSection setAverageMicros(Double averageMicros) {
        this.averageMicros = averageMicros;
        return this;
    }

    public Double getAverageMicros() {
        return this.averageMicros;
    }

    public ProfilingSection setSharePct(Double sharePct) {
        this.sharePct = sharePct;
        return this;
    }

    public Double getSharePct() {
        return this.sharePct;
    }

    @Override
    public String toString() {
        return "ProfilingSection{" + "name=" + name + "\n" + "count=" + count + "\n" + "totalMillis=" + totalMillis + "\n" + "averageMicros=" + averageMicros + "\n" + "sharePct="
                + sharePct + "\n" + "}";
    }

}