package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecretRef {
    /**
     * Secret名称
     */
    private String name;

    /**
     * Secret所在命名空间
     */
    private String namespace;

    public SecretRef setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public SecretRef setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }

    public String getNamespace() {
        return this.namespace;
    }

    @Override
    public String toString() {
        return "SecretRef{" + "name=" + name + "\n" + "namespace=" + namespace + "\n" + "}";
    }

}