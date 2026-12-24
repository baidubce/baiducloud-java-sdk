package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PFSL3Config {
    /**
     * 必填。PFS L3实例ID
     */
    private String instanceId;

    /**
     * 必填。源路径，必须为非空绝对路径，不允许NUL字符；字段名为srcPath，不是sourcePath
     */
    private String srcPath;

    /**
     * 必填。挂载点地址
     */
    private String mountPoint;

    public PFSL3Config setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public PFSL3Config setSrcPath(String srcPath) {
        this.srcPath = srcPath;
        return this;
    }

    public String getSrcPath() {
        return this.srcPath;
    }

    public PFSL3Config setMountPoint(String mountPoint) {
        this.mountPoint = mountPoint;
        return this;
    }

    public String getMountPoint() {
        return this.mountPoint;
    }

    @Override
    public String toString() {
        return "PFSL3Config{" + "instanceId=" + instanceId + "\n" + "srcPath=" + srcPath + "\n" + "mountPoint=" + mountPoint + "\n" + "}";
    }

}