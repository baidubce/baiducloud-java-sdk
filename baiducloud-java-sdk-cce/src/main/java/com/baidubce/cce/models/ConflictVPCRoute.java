package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConflictVPCRoute {
    /**
     * routeRule
     */
    private RouteRule routeRule;

    public ConflictVPCRoute setRouteRule(RouteRule routeRule) {
        this.routeRule = routeRule;
        return this;
    }

    public RouteRule getRouteRule() {
        return this.routeRule;
    }

    @Override
    public String toString() {
        return "ConflictVPCRoute{" + "routeRule=" + routeRule + "\n" + "}";
    }

}