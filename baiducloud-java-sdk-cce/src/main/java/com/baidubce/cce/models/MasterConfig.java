package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MasterConfig {
    /**
     * 
     */
    private String masterType;

    /**
     * 
     */
    private Integer clusterHA;

    /**
     * 
     */
    private String clusterBLBVPCSubnetID;

    /**
     * 
     */
    private Object managedClusterMasterOption;

    /**
     * 是否对外暴露公网访问
     */
    private Boolean exposedPublic;

    public MasterConfig setMasterType(String masterType) {
        this.masterType = masterType;
        return this;
    }

    public String getMasterType() {
        return this.masterType;
    }

    public MasterConfig setClusterHA(Integer clusterHA) {
        this.clusterHA = clusterHA;
        return this;
    }

    public Integer getClusterHA() {
        return this.clusterHA;
    }

    public MasterConfig setClusterBLBVPCSubnetID(String clusterBLBVPCSubnetID) {
        this.clusterBLBVPCSubnetID = clusterBLBVPCSubnetID;
        return this;
    }

    public String getClusterBLBVPCSubnetID() {
        return this.clusterBLBVPCSubnetID;
    }

    public MasterConfig setManagedClusterMasterOption(Object managedClusterMasterOption) {
        this.managedClusterMasterOption = managedClusterMasterOption;
        return this;
    }

    public Object getManagedClusterMasterOption() {
        return this.managedClusterMasterOption;
    }

    public MasterConfig setExposedPublic(Boolean exposedPublic) {
        this.exposedPublic = exposedPublic;
        return this;
    }

    public Boolean getExposedPublic() {
        return this.exposedPublic;
    }

    @Override
    public String toString() {
        return "MasterConfig{" + "masterType=" + masterType + "\n" + "clusterHA=" + clusterHA + "\n" + "clusterBLBVPCSubnetID=" + clusterBLBVPCSubnetID + "\n"
                + "managedClusterMasterOption=" + managedClusterMasterOption + "\n" + "exposedPublic=" + exposedPublic + "\n" + "}";
    }

}