package com.baidubce.waf.models;

/**
 * Gets or Sets DefenseSwitch
 */
public enum DefenseSwitch {

    VALUE_0(0),

    VALUE_1(1),

    VALUE_2(2);

    private Integer value;

    DefenseSwitch(Integer value) {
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