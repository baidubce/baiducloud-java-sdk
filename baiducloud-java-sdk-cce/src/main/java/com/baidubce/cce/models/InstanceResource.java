package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceResource {
    /**
     * CPU 核数. 新建节点必须设置此字段
     */
    private Integer cpu;

    /**
     * 内存大小，单位GB. 新建节点必须设置此字段
     */
    private Integer mem;

    /**
     * 
     */
    private String rootDiskType;

    /**
     * 根磁盘大小，单位GB. 默认值为40
     */
    private Integer rootDiskSize;

    /**
     * 本地磁盘大小，GPU 机器必须指定，单位 GB
     */
    private Integer localDiskSize;

    /**
     * CDS 列表，默认第一块盘作为 docker 和 kubelet 数据盘
     */
    private List<CDSConfig> cdsList;

    /**
     * CDS 列表，默认第一块盘作为 docker 和 kubelet 数据盘
     */
    private List<EphemeralDiskConfig> ephemeralDiskList;

    /**
     * 
     */
    private String gpuType;

    /**
     * GPU 数量. 节点类型为G1时必须设定
     */
    private Integer gpuCount;

    /**
     * 机器规格，必填参数
     */
    private String machineSpec;

    /**
     * 
     */
    private String cpuThreadConfig;

    /**
     * 
     */
    private String numaConfig;

    public InstanceResource setCpu(Integer cpu) {
        this.cpu = cpu;
        return this;
    }

    public Integer getCpu() {
        return this.cpu;
    }

    public InstanceResource setMem(Integer mem) {
        this.mem = mem;
        return this;
    }

    public Integer getMem() {
        return this.mem;
    }

    public InstanceResource setRootDiskType(String rootDiskType) {
        this.rootDiskType = rootDiskType;
        return this;
    }

    public String getRootDiskType() {
        return this.rootDiskType;
    }

    public InstanceResource setRootDiskSize(Integer rootDiskSize) {
        this.rootDiskSize = rootDiskSize;
        return this;
    }

    public Integer getRootDiskSize() {
        return this.rootDiskSize;
    }

    public InstanceResource setLocalDiskSize(Integer localDiskSize) {
        this.localDiskSize = localDiskSize;
        return this;
    }

    public Integer getLocalDiskSize() {
        return this.localDiskSize;
    }

    public InstanceResource setCdsList(List<CDSConfig> cdsList) {
        this.cdsList = cdsList;
        return this;
    }

    public List<CDSConfig> getCdsList() {
        return this.cdsList;
    }

    public InstanceResource setEphemeralDiskList(List<EphemeralDiskConfig> ephemeralDiskList) {
        this.ephemeralDiskList = ephemeralDiskList;
        return this;
    }

    public List<EphemeralDiskConfig> getEphemeralDiskList() {
        return this.ephemeralDiskList;
    }

    public InstanceResource setGpuType(String gpuType) {
        this.gpuType = gpuType;
        return this;
    }

    public String getGpuType() {
        return this.gpuType;
    }

    public InstanceResource setGpuCount(Integer gpuCount) {
        this.gpuCount = gpuCount;
        return this;
    }

    public Integer getGpuCount() {
        return this.gpuCount;
    }

    public InstanceResource setMachineSpec(String machineSpec) {
        this.machineSpec = machineSpec;
        return this;
    }

    public String getMachineSpec() {
        return this.machineSpec;
    }

    public InstanceResource setCpuThreadConfig(String cpuThreadConfig) {
        this.cpuThreadConfig = cpuThreadConfig;
        return this;
    }

    public String getCpuThreadConfig() {
        return this.cpuThreadConfig;
    }

    public InstanceResource setNumaConfig(String numaConfig) {
        this.numaConfig = numaConfig;
        return this;
    }

    public String getNumaConfig() {
        return this.numaConfig;
    }

    @Override
    public String toString() {
        return "InstanceResource{" + "cpu=" + cpu + "\n" + "mem=" + mem + "\n" + "rootDiskType=" + rootDiskType + "\n" + "rootDiskSize=" + rootDiskSize + "\n" + "localDiskSize="
                + localDiskSize + "\n" + "cdsList=" + cdsList + "\n" + "ephemeralDiskList=" + ephemeralDiskList + "\n" + "gpuType=" + gpuType + "\n" + "gpuCount=" + gpuCount
                + "\n" + "machineSpec=" + machineSpec + "\n" + "cpuThreadConfig=" + cpuThreadConfig + "\n" + "numaConfig=" + numaConfig + "\n" + "}";
    }

}