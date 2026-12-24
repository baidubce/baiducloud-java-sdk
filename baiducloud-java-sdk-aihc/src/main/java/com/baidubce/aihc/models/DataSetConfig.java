package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DataSetConfig {
    /**
     * 必填。数据集ID
     */
    private String datasetId;

    /**
     * 必填。数据集版本ID，即数据集详情中的latestVersionId
     */
    private String versionId;

    /**
     * 选填。private为私有数据集，public为公共数据集；省略按private。公共数据集挂载必须readOnly=true
     */
    private String source;

    /**
     * 必填。当前OpenAPI支持pfs、bos、pfsl3，并需填写对应底层配置
     */
    private String storageType;

    /**
     * pfs
     */
    private PFSConfig pfs;

    /**
     * bos
     */
    private BOSConfig bos;

    /**
     * pfsl3
     */
    private PFSL3Config pfsl3;

    public DataSetConfig setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getDatasetId() {
        return this.datasetId;
    }

    public DataSetConfig setVersionId(String versionId) {
        this.versionId = versionId;
        return this;
    }

    public String getVersionId() {
        return this.versionId;
    }

    public DataSetConfig setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public DataSetConfig setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }

    public String getStorageType() {
        return this.storageType;
    }

    public DataSetConfig setPfs(PFSConfig pfs) {
        this.pfs = pfs;
        return this;
    }

    public PFSConfig getPfs() {
        return this.pfs;
    }

    public DataSetConfig setBos(BOSConfig bos) {
        this.bos = bos;
        return this;
    }

    public BOSConfig getBos() {
        return this.bos;
    }

    public DataSetConfig setPfsl3(PFSL3Config pfsl3) {
        this.pfsl3 = pfsl3;
        return this;
    }

    public PFSL3Config getPfsl3() {
        return this.pfsl3;
    }

    @Override
    public String toString() {
        return "DataSetConfig{" + "datasetId=" + datasetId + "\n" + "versionId=" + versionId + "\n" + "source=" + source + "\n" + "storageType=" + storageType + "\n" + "pfs="
                + pfs + "\n" + "bos=" + bos + "\n" + "pfsl3=" + pfsl3 + "\n" + "}";
    }

}