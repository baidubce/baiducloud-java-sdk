package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VolumnMountConf {
    /**
     * 必填。卷名
     */
    private String volumnName;

    /**
     * 必填。挂载到容器的地址
     */
    private String mountPath;

    /**
     * 选填。默认为false
     */
    private Boolean readOnly;

    public VolumnMountConf setVolumnName(String volumnName) {
        this.volumnName = volumnName;
        return this;
    }

    public String getVolumnName() {
        return this.volumnName;
    }

    public VolumnMountConf setMountPath(String mountPath) {
        this.mountPath = mountPath;
        return this;
    }

    public String getMountPath() {
        return this.mountPath;
    }

    public VolumnMountConf setReadOnly(Boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    public Boolean getReadOnly() {
        return this.readOnly;
    }

    @Override
    public String toString() {
        return "VolumnMountConf{" + "volumnName=" + volumnName + "\n" + "mountPath=" + mountPath + "\n" + "readOnly=" + readOnly + "\n" + "}";
    }

}