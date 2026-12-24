package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PFSConfig {
    /**
     * PFS实例ID，推荐填写；兼容旧PFS客户端ID，instanceId与clientID至少填写一个
     */
    private String instanceId;

    /**
     * 必填。文件在pfs中的路径
     */
    private String sourcePath;

    /**
     * 选填。pfs存储介质版本，如plusl2（极速型L2）
     */
    private String instanceType;

    /**
     * 选填。节点上的挂载路径
     */
    private String hostMountPath;

    /**
     * 选填。挂载点ID列表
     */
    private List<String> mountTargetId;

    /**
     * 选填。pfs集群IP
     */
    private String clusterIP;

    /**
     * 选填。pfs客户端ID
     */
    private String clientID;

    /**
     * 选填。pfs集群端口
     */
    private String clusterPort;

    public PFSConfig setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public PFSConfig setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
        return this;
    }

    public String getSourcePath() {
        return this.sourcePath;
    }

    public PFSConfig setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    public String getInstanceType() {
        return this.instanceType;
    }

    public PFSConfig setHostMountPath(String hostMountPath) {
        this.hostMountPath = hostMountPath;
        return this;
    }

    public String getHostMountPath() {
        return this.hostMountPath;
    }

    public PFSConfig setMountTargetId(List<String> mountTargetId) {
        this.mountTargetId = mountTargetId;
        return this;
    }

    public List<String> getMountTargetId() {
        return this.mountTargetId;
    }

    public PFSConfig setClusterIP(String clusterIP) {
        this.clusterIP = clusterIP;
        return this;
    }

    public String getClusterIP() {
        return this.clusterIP;
    }

    public PFSConfig setClientID(String clientID) {
        this.clientID = clientID;
        return this;
    }

    public String getClientID() {
        return this.clientID;
    }

    public PFSConfig setClusterPort(String clusterPort) {
        this.clusterPort = clusterPort;
        return this;
    }

    public String getClusterPort() {
        return this.clusterPort;
    }

    @Override
    public String toString() {
        return "PFSConfig{" + "instanceId=" + instanceId + "\n" + "sourcePath=" + sourcePath + "\n" + "instanceType=" + instanceType + "\n" + "hostMountPath=" + hostMountPath
                + "\n" + "mountTargetId=" + mountTargetId + "\n" + "clusterIP=" + clusterIP + "\n" + "clientID=" + clientID + "\n" + "clusterPort=" + clusterPort + "\n" + "}";
    }

}