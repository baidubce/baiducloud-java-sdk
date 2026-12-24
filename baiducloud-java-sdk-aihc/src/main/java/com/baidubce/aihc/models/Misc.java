package com.baidubce.aihc.models;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Misc {
    /**
     * 选填。Kubernetes Pod labels，以JSON对象设置多个键值；禁止覆盖平台保留的key
     */
    private Map<String, String> podLabels;

    /**
     * 选填。kubernetes pod Annotations；禁止覆盖平台保留的key
     */
    private Map<String, String> podAnnotations;

    /**
     * 选填。优雅退出时间，单位秒，>=0；当前OpenAPI省略时按0传递，需30秒时请显式填写30
     */
    private Integer gracePeriodSec;

    /**
     * 选填。分布式部署模式（workloadType="fed"）下每个实例组内的Pod数量，必须大于1；instanceCount为实例组数量
     */
    private Integer fedPodsPerIns;

    /**
     * 选填。是否启用rdma
     */
    private Boolean enableRDMA;

    /**
     * pdMode
     */
    private PDMode pdMode;

    /**
     * kvCache
     */
    private KVCache kvCache;

    /**
     * mig
     */
    private MigConf mig;

    public Misc setPodLabels(Map<String, String> podLabels) {
        this.podLabels = podLabels;
        return this;
    }

    public Map<String, String> getPodLabels() {
        return this.podLabels;
    }

    public Misc setPodAnnotations(Map<String, String> podAnnotations) {
        this.podAnnotations = podAnnotations;
        return this;
    }

    public Map<String, String> getPodAnnotations() {
        return this.podAnnotations;
    }

    public Misc setGracePeriodSec(Integer gracePeriodSec) {
        this.gracePeriodSec = gracePeriodSec;
        return this;
    }

    public Integer getGracePeriodSec() {
        return this.gracePeriodSec;
    }

    public Misc setFedPodsPerIns(Integer fedPodsPerIns) {
        this.fedPodsPerIns = fedPodsPerIns;
        return this;
    }

    public Integer getFedPodsPerIns() {
        return this.fedPodsPerIns;
    }

    public Misc setEnableRDMA(Boolean enableRDMA) {
        this.enableRDMA = enableRDMA;
        return this;
    }

    public Boolean getEnableRDMA() {
        return this.enableRDMA;
    }

    public Misc setPdMode(PDMode pdMode) {
        this.pdMode = pdMode;
        return this;
    }

    public PDMode getPdMode() {
        return this.pdMode;
    }

    public Misc setKvCache(KVCache kvCache) {
        this.kvCache = kvCache;
        return this;
    }

    public KVCache getKvCache() {
        return this.kvCache;
    }

    public Misc setMig(MigConf mig) {
        this.mig = mig;
        return this;
    }

    public MigConf getMig() {
        return this.mig;
    }

    @Override
    public String toString() {
        return "Misc{" + "podLabels=" + podLabels + "\n" + "podAnnotations=" + podAnnotations + "\n" + "gracePeriodSec=" + gracePeriodSec + "\n" + "fedPodsPerIns=" + fedPodsPerIns
                + "\n" + "enableRDMA=" + enableRDMA + "\n" + "pdMode=" + pdMode + "\n" + "kvCache=" + kvCache + "\n" + "mig=" + mig + "\n" + "}";
    }

}