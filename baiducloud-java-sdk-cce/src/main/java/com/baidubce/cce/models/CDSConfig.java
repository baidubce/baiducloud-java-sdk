package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CDSConfig {
    /**
     * 磁盘路径
     */
    private String diskPath;

    /**
     * 
     */
    private String storageType;

    /**
     * 磁盘空间大小
     */
    private Integer cdsSize;

    /**
     * 快照ID，支持从快照创建磁盘
     */
    private String snapshotID;

    /**
     * 数据设备标识符，用于指定磁盘对应的数据设备
     */
    private String dataDevice;

    public CDSConfig setDiskPath(String diskPath) {
        this.diskPath = diskPath;
        return this;
    }

    public String getDiskPath() {
        return this.diskPath;
    }

    public CDSConfig setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }

    public String getStorageType() {
        return this.storageType;
    }

    public CDSConfig setCdsSize(Integer cdsSize) {
        this.cdsSize = cdsSize;
        return this;
    }

    public Integer getCdsSize() {
        return this.cdsSize;
    }

    public CDSConfig setSnapshotID(String snapshotID) {
        this.snapshotID = snapshotID;
        return this;
    }

    public String getSnapshotID() {
        return this.snapshotID;
    }

    public CDSConfig setDataDevice(String dataDevice) {
        this.dataDevice = dataDevice;
        return this;
    }

    public String getDataDevice() {
        return this.dataDevice;
    }

    @Override
    public String toString() {
        return "CDSConfig{" + "diskPath=" + diskPath + "\n" + "storageType=" + storageType + "\n" + "cdsSize=" + cdsSize + "\n" + "snapshotID=" + snapshotID + "\n" + "dataDevice="
                + dataDevice + "\n" + "}";
    }

}