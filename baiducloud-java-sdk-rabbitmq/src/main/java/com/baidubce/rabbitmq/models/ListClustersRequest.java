package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListClustersRequest extends BaseBceRequest {

    /**
    * marker
    */
    @JsonIgnore
    private String marker;

    /**
    * maxKeys
    */
    @JsonIgnore
    private Integer maxKeys;

    /**
    * clusterName
    */
    @JsonIgnore
    private String clusterName;

    /**
    * state
    */
    @JsonIgnore
    private String state;

    /**
    * mode
    */
    @JsonIgnore
    private String mode;

    /**
    * rabbitmqVersion
    */
    @JsonIgnore
    private String rabbitmqVersion;

    /**
    * payment
    */
    @JsonIgnore
    private String payment;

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

    public String getMarker() {
        return marker;
    }

    public ListClustersRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public ListClustersRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public String getClusterName() {
        return clusterName;
    }

    public ListClustersRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getState() {
        return state;
    }

    public ListClustersRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getMode() {
        return mode;
    }

    public ListClustersRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getRabbitmqVersion() {
        return rabbitmqVersion;
    }

    public ListClustersRequest setRabbitmqVersion(String rabbitmqVersion) {
        this.rabbitmqVersion = rabbitmqVersion;
        return this;
    }

    public String getPayment() {
        return payment;
    }

    public ListClustersRequest setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public String getTagKey() {
        return tagKey;
    }

    public ListClustersRequest setTagKey(String tagKey) {
        this.tagKey = tagKey;
        return this;
    }

    public String getTagValue() {
        return tagValue;
    }

    public ListClustersRequest setTagValue(String tagValue) {
        this.tagValue = tagValue;
        return this;
    }

}
