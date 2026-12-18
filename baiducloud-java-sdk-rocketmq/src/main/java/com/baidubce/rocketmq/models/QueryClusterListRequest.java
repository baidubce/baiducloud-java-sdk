package com.baidubce.rocketmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryClusterListRequest extends BaseBceRequest {

    /**
    * payment
    */
    @JsonIgnore
    private String payment;

    /**
    * state
    */
    @JsonIgnore
    private String state;

    /**
    * clusterName
    */
    @JsonIgnore
    private String clusterName;

    /**
    * rocketmqVersion
    */
    @JsonIgnore
    private String rocketmqVersion;

    /**
    * arch
    */
    @JsonIgnore
    private String arch;

    /**
    * tagKey
    */
    @JsonIgnore
    private String tagKey;

    /**
    * tagValue
    */
    @JsonIgnore
    private String tagValue;

    /**
    * marker
    */
    @JsonIgnore
    private String marker;

    /**
    * maxKeys
    */
    @JsonIgnore
    private String maxKeys;

    public String getPayment() {
        return payment;
    }

    public QueryClusterListRequest setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public String getState() {
        return state;
    }

    public QueryClusterListRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getClusterName() {
        return clusterName;
    }

    public QueryClusterListRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getRocketmqVersion() {
        return rocketmqVersion;
    }

    public QueryClusterListRequest setRocketmqVersion(String rocketmqVersion) {
        this.rocketmqVersion = rocketmqVersion;
        return this;
    }

    public String getArch() {
        return arch;
    }

    public QueryClusterListRequest setArch(String arch) {
        this.arch = arch;
        return this;
    }

    public String getTagKey() {
        return tagKey;
    }

    public QueryClusterListRequest setTagKey(String tagKey) {
        this.tagKey = tagKey;
        return this;
    }

    public String getTagValue() {
        return tagValue;
    }

    public QueryClusterListRequest setTagValue(String tagValue) {
        this.tagValue = tagValue;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public QueryClusterListRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public String getMaxKeys() {
        return maxKeys;
    }

    public QueryClusterListRequest setMaxKeys(String maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

}
