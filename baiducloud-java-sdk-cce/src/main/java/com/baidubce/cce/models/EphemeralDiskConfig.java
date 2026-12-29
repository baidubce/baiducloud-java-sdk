package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EphemeralDiskConfig {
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
    private Integer sizeInGB;

    /**
     * 数据设备标识符，用于指定磁盘对应的数据设备
     */
    private String dataDevice;

    public EphemeralDiskConfig setDiskPath(String diskPath) {
        this.diskPath = diskPath;
        return this;
    }

    public String getDiskPath() {
        return this.diskPath;
    }

    public EphemeralDiskConfig setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }

    public String getStorageType() {
        return this.storageType;
    }

    public EphemeralDiskConfig setSizeInGB(Integer sizeInGB) {
        this.sizeInGB = sizeInGB;
        return this;
    }

    public Integer getSizeInGB() {
        return this.sizeInGB;
    }

    public EphemeralDiskConfig setDataDevice(String dataDevice) {
        this.dataDevice = dataDevice;
        return this;
    }

    public String getDataDevice() {
        return this.dataDevice;
    }

    @Override
    public String toString() {
        return "EphemeralDiskConfig{" + "diskPath=" + diskPath + "\n" + "storageType=" + storageType + "\n" + "sizeInGB=" + sizeInGB + "\n" + "dataDevice=" + dataDevice + "\n"
                + "}";
    }

}