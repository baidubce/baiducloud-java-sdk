package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListDiagnosisRequest extends BaseBceRequest {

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
    * resourceType
    */
    @JsonIgnore
    private String resourceType;

    /**
    * diagnosisInstanceStatus
    */
    @JsonIgnore
    private String diagnosisInstanceStatus;

    public String getMarker() {
        return marker;
    }

    public ListDiagnosisRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public ListDiagnosisRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public String getResourceType() {
        return resourceType;
    }

    public ListDiagnosisRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public String getDiagnosisInstanceStatus() {
        return diagnosisInstanceStatus;
    }

    public ListDiagnosisRequest setDiagnosisInstanceStatus(String diagnosisInstanceStatus) {
        this.diagnosisInstanceStatus = diagnosisInstanceStatus;
        return this;
    }

}
