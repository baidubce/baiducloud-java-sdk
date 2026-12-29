package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteClusterRequest extends BaseBceRequest {

    /**
    * clusterID
    */
    @JsonIgnore
    private String clusterID;

    /**
    * deleteResource
    */
    @JsonIgnore
    private Boolean deleteResource;

    /**
    * deleteCDSSnapshot
    */
    @JsonIgnore
    private Boolean deleteCDSSnapshot;

    /**
    * moveOut
    */
    @JsonIgnore
    private Boolean moveOut;

    public String getClusterID() {
        return clusterID;
    }

    public DeleteClusterRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public Boolean getDeleteResource() {
        return deleteResource;
    }

    public DeleteClusterRequest setDeleteResource(Boolean deleteResource) {
        this.deleteResource = deleteResource;
        return this;
    }

    public Boolean getDeleteCDSSnapshot() {
        return deleteCDSSnapshot;
    }

    public DeleteClusterRequest setDeleteCDSSnapshot(Boolean deleteCDSSnapshot) {
        this.deleteCDSSnapshot = deleteCDSSnapshot;
        return this;
    }

    public Boolean getMoveOut() {
        return moveOut;
    }

    public DeleteClusterRequest setMoveOut(Boolean moveOut) {
        this.moveOut = moveOut;
        return this;
    }

}
