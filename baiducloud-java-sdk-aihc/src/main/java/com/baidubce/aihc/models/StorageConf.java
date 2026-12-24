package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StorageConf {
    /**
     * 选填。共享内存大小，单位GiB，默认为0
     */
    private Integer shmSize;

    /**
     * 选填。存储卷配置
     */
    private List<VolumnConf> volumns;

    public StorageConf setShmSize(Integer shmSize) {
        this.shmSize = shmSize;
        return this;
    }

    public Integer getShmSize() {
        return this.shmSize;
    }

    public StorageConf setVolumns(List<VolumnConf> volumns) {
        this.volumns = volumns;
        return this;
    }

    public List<VolumnConf> getVolumns() {
        return this.volumns;
    }

    @Override
    public String toString() {
        return "StorageConf{" + "shmSize=" + shmSize + "\n" + "volumns=" + volumns + "\n" + "}";
    }

}