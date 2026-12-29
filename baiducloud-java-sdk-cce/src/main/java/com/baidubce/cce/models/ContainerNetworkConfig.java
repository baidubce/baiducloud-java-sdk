package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContainerNetworkConfig {
    /**
     * 
     */
    private String mode;

    /**
     * 
     */
    private String ipVersion;

    /**
     * 
     */
    private String lbServiceVPCSubnetID;

    /**
     * 
     */
    private Integer nodePortRangeMin;

    /**
     * 
     */
    private Integer nodePortRangeMax;

    /**
     * 
     */
    private String clusterPodCIDR;

    /**
     * 
     */
    private String clusterIPServiceCIDR;

    /**
     * 
     */
    private Integer maxPodsPerNode;

    /**
     * 
     */
    private String kubeProxyMode;

    public ContainerNetworkConfig setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public ContainerNetworkConfig setIpVersion(String ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }

    public String getIpVersion() {
        return this.ipVersion;
    }

    public ContainerNetworkConfig setLbServiceVPCSubnetID(String lbServiceVPCSubnetID) {
        this.lbServiceVPCSubnetID = lbServiceVPCSubnetID;
        return this;
    }

    public String getLbServiceVPCSubnetID() {
        return this.lbServiceVPCSubnetID;
    }

    public ContainerNetworkConfig setNodePortRangeMin(Integer nodePortRangeMin) {
        this.nodePortRangeMin = nodePortRangeMin;
        return this;
    }

    public Integer getNodePortRangeMin() {
        return this.nodePortRangeMin;
    }

    public ContainerNetworkConfig setNodePortRangeMax(Integer nodePortRangeMax) {
        this.nodePortRangeMax = nodePortRangeMax;
        return this;
    }

    public Integer getNodePortRangeMax() {
        return this.nodePortRangeMax;
    }

    public ContainerNetworkConfig setClusterPodCIDR(String clusterPodCIDR) {
        this.clusterPodCIDR = clusterPodCIDR;
        return this;
    }

    public String getClusterPodCIDR() {
        return this.clusterPodCIDR;
    }

    public ContainerNetworkConfig setClusterIPServiceCIDR(String clusterIPServiceCIDR) {
        this.clusterIPServiceCIDR = clusterIPServiceCIDR;
        return this;
    }

    public String getClusterIPServiceCIDR() {
        return this.clusterIPServiceCIDR;
    }

    public ContainerNetworkConfig setMaxPodsPerNode(Integer maxPodsPerNode) {
        this.maxPodsPerNode = maxPodsPerNode;
        return this;
    }

    public Integer getMaxPodsPerNode() {
        return this.maxPodsPerNode;
    }

    public ContainerNetworkConfig setKubeProxyMode(String kubeProxyMode) {
        this.kubeProxyMode = kubeProxyMode;
        return this;
    }

    public String getKubeProxyMode() {
        return this.kubeProxyMode;
    }

    @Override
    public String toString() {
        return "ContainerNetworkConfig{" + "mode=" + mode + "\n" + "ipVersion=" + ipVersion + "\n" + "lbServiceVPCSubnetID=" + lbServiceVPCSubnetID + "\n" + "nodePortRangeMin="
                + nodePortRangeMin + "\n" + "nodePortRangeMax=" + nodePortRangeMax + "\n" + "clusterPodCIDR=" + clusterPodCIDR + "\n" + "clusterIPServiceCIDR="
                + clusterIPServiceCIDR + "\n" + "maxPodsPerNode=" + maxPodsPerNode + "\n" + "kubeProxyMode=" + kubeProxyMode + "\n" + "}";
    }

}