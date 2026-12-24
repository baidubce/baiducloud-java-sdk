package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InsGroupStatus {
    /**
     * 实例组ID
     */
    private String id;

    /**
     * master 实例列表
     */
    private List<InsInfo> masters;

    /**
     * worker 实例列表
     */
    private List<InsInfo> workers;

    /**
     * 实例组状态
     */
    private String status;

    /**
     * 流量禁用状态
     */
    private Boolean blocked;

    /**
     * 创建时间
     */
    private Integer createdAt;

    /**
     * 该实例组内可用Pod数量
     */
    private Integer availablePods;

    /**
     * 该实例组内Pod总数
     */
    private Integer totalPods;

    public InsGroupStatus setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public InsGroupStatus setMasters(List<InsInfo> masters) {
        this.masters = masters;
        return this;
    }

    public List<InsInfo> getMasters() {
        return this.masters;
    }

    public InsGroupStatus setWorkers(List<InsInfo> workers) {
        this.workers = workers;
        return this;
    }

    public List<InsInfo> getWorkers() {
        return this.workers;
    }

    public InsGroupStatus setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public InsGroupStatus setBlocked(Boolean blocked) {
        this.blocked = blocked;
        return this;
    }

    public Boolean getBlocked() {
        return this.blocked;
    }

    public InsGroupStatus setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public InsGroupStatus setAvailablePods(Integer availablePods) {
        this.availablePods = availablePods;
        return this;
    }

    public Integer getAvailablePods() {
        return this.availablePods;
    }

    public InsGroupStatus setTotalPods(Integer totalPods) {
        this.totalPods = totalPods;
        return this;
    }

    public Integer getTotalPods() {
        return this.totalPods;
    }

    @Override
    public String toString() {
        return "InsGroupStatus{" + "id=" + id + "\n" + "masters=" + masters + "\n" + "workers=" + workers + "\n" + "status=" + status + "\n" + "blocked=" + blocked + "\n"
                + "createdAt=" + createdAt + "\n" + "availablePods=" + availablePods + "\n" + "totalPods=" + totalPods + "\n" + "}";
    }

}