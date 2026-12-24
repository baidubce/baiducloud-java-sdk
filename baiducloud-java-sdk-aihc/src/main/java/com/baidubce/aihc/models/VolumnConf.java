package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VolumnConf {
    /**
     * 必填。存储卷的类型，可选pfs、hostpath、emptydir、bos、cfs、cds、dataset、nfs、pfsl3
     */
    private String volumeType;

    /**
     * 必填。存储卷的名字，满足正则表达式^[a-z][a-z0-9-]*[a-z0-9]$，长度不高于50。 升级服务时，如果该卷配置发生变化，卷名建议重新生成且不与之前重复
     */
    private String volumnName;

    /**
     * 选填。是否动态挂载（不创建PV，由StorageClass动态创建），默认false
     */
    private Boolean dynamic;

    /**
     * pfs
     */
    private PFSConfig pfs;

    /**
     * hostpath
     */
    private HostPathConfig hostpath;

    /**
     * bos
     */
    private BOSConfig bos;

    /**
     * cfs
     */
    private CFSConfig cfs;

    /**
     * cds
     */
    private CDSConfig cds;

    /**
     * dataset
     */
    private DataSetConfig dataset;

    /**
     * nfs
     */
    private NFSConfig nfs;

    /**
     * pfsl3
     */
    private PFSL3Config pfsl3;

    public VolumnConf setVolumeType(String volumeType) {
        this.volumeType = volumeType;
        return this;
    }

    public String getVolumeType() {
        return this.volumeType;
    }

    public VolumnConf setVolumnName(String volumnName) {
        this.volumnName = volumnName;
        return this;
    }

    public String getVolumnName() {
        return this.volumnName;
    }

    public VolumnConf setDynamic(Boolean dynamic) {
        this.dynamic = dynamic;
        return this;
    }

    public Boolean getDynamic() {
        return this.dynamic;
    }

    public VolumnConf setPfs(PFSConfig pfs) {
        this.pfs = pfs;
        return this;
    }

    public PFSConfig getPfs() {
        return this.pfs;
    }

    public VolumnConf setHostpath(HostPathConfig hostpath) {
        this.hostpath = hostpath;
        return this;
    }

    public HostPathConfig getHostpath() {
        return this.hostpath;
    }

    public VolumnConf setBos(BOSConfig bos) {
        this.bos = bos;
        return this;
    }

    public BOSConfig getBos() {
        return this.bos;
    }

    public VolumnConf setCfs(CFSConfig cfs) {
        this.cfs = cfs;
        return this;
    }

    public CFSConfig getCfs() {
        return this.cfs;
    }

    public VolumnConf setCds(CDSConfig cds) {
        this.cds = cds;
        return this;
    }

    public CDSConfig getCds() {
        return this.cds;
    }

    public VolumnConf setDataset(DataSetConfig dataset) {
        this.dataset = dataset;
        return this;
    }

    public DataSetConfig getDataset() {
        return this.dataset;
    }

    public VolumnConf setNfs(NFSConfig nfs) {
        this.nfs = nfs;
        return this;
    }

    public NFSConfig getNfs() {
        return this.nfs;
    }

    public VolumnConf setPfsl3(PFSL3Config pfsl3) {
        this.pfsl3 = pfsl3;
        return this;
    }

    public PFSL3Config getPfsl3() {
        return this.pfsl3;
    }

    @Override
    public String toString() {
        return "VolumnConf{" + "volumeType=" + volumeType + "\n" + "volumnName=" + volumnName + "\n" + "dynamic=" + dynamic + "\n" + "pfs=" + pfs + "\n" + "hostpath=" + hostpath
                + "\n" + "bos=" + bos + "\n" + "cfs=" + cfs + "\n" + "cds=" + cds + "\n" + "dataset=" + dataset + "\n" + "nfs=" + nfs + "\n" + "pfsl3=" + pfsl3 + "\n" + "}";
    }

}