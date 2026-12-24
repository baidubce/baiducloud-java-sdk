package com.baidubce.waf.models;

/**
 * Gets or Sets WafType
 */
public enum WafType {

    SAAS("saas"),

    NATIVE("native"),

    CDN("cdn");

    private String value;

    WafType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

}