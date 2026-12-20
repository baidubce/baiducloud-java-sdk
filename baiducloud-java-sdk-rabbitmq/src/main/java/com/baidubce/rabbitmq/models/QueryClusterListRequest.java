package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryClusterListRequest extends BaseBceRequest {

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

    public QueryClusterListRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public QueryClusterListRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public String getClusterName() {
        return clusterName;
    }

    public QueryClusterListRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getState() {
        return state;
    }

    public QueryClusterListRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getMode() {
        return mode;
    }

    public QueryClusterListRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getRabbitmqVersion() {
        return rabbitmqVersion;
    }

    public QueryClusterListRequest setRabbitmqVersion(String rabbitmqVersion) {
        this.rabbitmqVersion = rabbitmqVersion;
        return this;
    }

    public String getPayment() {
        return payment;
    }

    public QueryClusterListRequest setPayment(String payment) {
        this.payment = payment;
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

}
