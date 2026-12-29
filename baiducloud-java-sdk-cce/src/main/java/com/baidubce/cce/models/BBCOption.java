package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BBCOption {
    /**
     * 是否保留数据
     */
    private Boolean reserveData;

    /**
     * 磁盘阵列类型 ID；reserveData=false 时必填, reserveData=true 时不生效
     */
    private String raidID;

    /**
     * 系统盘分配大小，单位 GB；reserveData=false 时必填, reserveData=true 时不生效
     */
    private Integer sysDiskSize;

    /**
     * 套餐ID，例：BBC-G4-02S
     */
    private String flavor;

    /**
     * 磁盘阵列类型，例：Raid5, 不支持 raid 的 bbc，设置为 NoRaid。
     */
    private String diskInfo;

    public BBCOption setReserveData(Boolean reserveData) {
        this.reserveData = reserveData;
        return this;
    }

    public Boolean getReserveData() {
        return this.reserveData;
    }

    public BBCOption setRaidID(String raidID) {
        this.raidID = raidID;
        return this;
    }

    public String getRaidID() {
        return this.raidID;
    }

    public BBCOption setSysDiskSize(Integer sysDiskSize) {
        this.sysDiskSize = sysDiskSize;
        return this;
    }

    public Integer getSysDiskSize() {
        return this.sysDiskSize;
    }

    public BBCOption setFlavor(String flavor) {
        this.flavor = flavor;
        return this;
    }

    public String getFlavor() {
        return this.flavor;
    }

    public BBCOption setDiskInfo(String diskInfo) {
        this.diskInfo = diskInfo;
        return this;
    }

    public String getDiskInfo() {
        return this.diskInfo;
    }

    @Override
    public String toString() {
        return "BBCOption{" + "reserveData=" + reserveData + "\n" + "raidID=" + raidID + "\n" + "sysDiskSize=" + sysDiskSize + "\n" + "flavor=" + flavor + "\n" + "diskInfo="
                + diskInfo + "\n" + "}";
    }

}