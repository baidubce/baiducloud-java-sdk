package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerTokenExtractor {
    /**
     * 令牌来源，可取 header、query、cookie 或 form。
     */
    private String source;

    /**
     * 令牌参数名称。
     */
    private String name;

    /**
     * 可选的令牌前缀。
     */
    private String prefix;

    public TriggerTokenExtractor setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public TriggerTokenExtractor setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TriggerTokenExtractor setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public String getPrefix() {
        return this.prefix;
    }

    @Override
    public String toString() {
        return "TriggerTokenExtractor{" + "source=" + source + "\n" + "name=" + name + "\n" + "prefix=" + prefix + "\n" + "}";
    }

}