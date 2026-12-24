package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CFSConfig {
    /**
     * 必填。CFS实例ID
     */
    private String instanceId;

    /**
     * volumeType为cfs时必填。CFS中的源路径，不能为空
     */
    private String sourcePath;

    /**
     * volumeType为cfs时必填。CFS挂载点地址
     */
    private String mountPoint;

    public CFSConfig setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public CFSConfig setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
        return this;
    }

    public String getSourcePath() {
        return this.sourcePath;
    }

    public CFSConfig setMountPoint(String mountPoint) {
        this.mountPoint = mountPoint;
        return this;
    }

    public String getMountPoint() {
        return this.mountPoint;
    }

    @Override
    public String toString() {
        return "CFSConfig{" + "instanceId=" + instanceId + "\n" + "sourcePath=" + sourcePath + "\n" + "mountPoint=" + mountPoint + "\n" + "}";
    }

}