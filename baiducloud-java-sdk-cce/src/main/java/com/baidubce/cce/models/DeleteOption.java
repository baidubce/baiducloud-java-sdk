package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteOption {
    /**
     * 
     */
    private Boolean deleteResource;

    /**
     * 
     */
    private Boolean deleteCDSSnapshot;

    /**
     * 
     */
    private Boolean moveOut;

    /**
     * 是否进行节点排水。
     */
    private Boolean drainNode;

    /**
     * 是否重建节点。
     */
    private Boolean rebuild;

    /**
     * 是否批量退费。
     */
    private Boolean batchRefundResource;

    public DeleteOption setDeleteResource(Boolean deleteResource) {
        this.deleteResource = deleteResource;
        return this;
    }

    public Boolean getDeleteResource() {
        return this.deleteResource;
    }

    public DeleteOption setDeleteCDSSnapshot(Boolean deleteCDSSnapshot) {
        this.deleteCDSSnapshot = deleteCDSSnapshot;
        return this;
    }

    public Boolean getDeleteCDSSnapshot() {
        return this.deleteCDSSnapshot;
    }

    public DeleteOption setMoveOut(Boolean moveOut) {
        this.moveOut = moveOut;
        return this;
    }

    public Boolean getMoveOut() {
        return this.moveOut;
    }

    public DeleteOption setDrainNode(Boolean drainNode) {
        this.drainNode = drainNode;
        return this;
    }

    public Boolean getDrainNode() {
        return this.drainNode;
    }

    public DeleteOption setRebuild(Boolean rebuild) {
        this.rebuild = rebuild;
        return this;
    }

    public Boolean getRebuild() {
        return this.rebuild;
    }

    public DeleteOption setBatchRefundResource(Boolean batchRefundResource) {
        this.batchRefundResource = batchRefundResource;
        return this;
    }

    public Boolean getBatchRefundResource() {
        return this.batchRefundResource;
    }

    @Override
    public String toString() {
        return "DeleteOption{" + "deleteResource=" + deleteResource + "\n" + "deleteCDSSnapshot=" + deleteCDSSnapshot + "\n" + "moveOut=" + moveOut + "\n" + "drainNode="
                + drainNode + "\n" + "rebuild=" + rebuild + "\n" + "batchRefundResource=" + batchRefundResource + "\n" + "}";
    }

}