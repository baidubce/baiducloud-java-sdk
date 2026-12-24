package com.baidubce.waf.models;

/**
 * Gets or Sets Action
 */
public enum Action {

    LOG("log"),

    DENY("deny"),

    BLOCK_FORBIDDEN("block_forbidden"),

    SLIDER_CAPTCHA("slider_captcha"),

    STRICT_SLIDER_CAPTCHA("strict_slider_captcha"),

    HUSC("husc"),

    SIGCHL("sigchl"),

    SOURCE_MARK("source_mark");

    private String value;

    Action(String value) {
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