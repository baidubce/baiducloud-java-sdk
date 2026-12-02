package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RenamePair {
    /**
     * 原字段名。样例中不存在该字段时预览失败
     */
    private String origin;

    /**
     * 重命名后的字段名
     */
    private String destination;

    public RenamePair setOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public String getOrigin() {
        return this.origin;
    }

    public RenamePair setDestination(String destination) {
        this.destination = destination;
        return this;
    }

    public String getDestination() {
        return this.destination;
    }

    @Override
    public String toString() {
        return "RenamePair{" + "origin=" + origin + "\n" + "destination=" + destination + "\n" + "}";
    }

}