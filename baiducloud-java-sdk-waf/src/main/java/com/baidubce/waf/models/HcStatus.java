package com.baidubce.waf.models;

/**
 * Gets or Sets HcStatus
 */
public enum HcStatus {

    VALUE_1(1),

    VALUE_2(2),

    VALUE_3(3);

    private Integer value;

    HcStatus(Integer value) {
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

}