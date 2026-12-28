package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RouteRule {
    /**
     * 路由规则 ID。
     */
    private String routeRuleId;

    /**
     * 路由表 ID。
     */
    private String routeTableId;

    /**
     * 源地址。
     */
    private String sourceAddress;

    /**
     * 目的地址。
     */
    private String destinationAddress;

    /**
     * 下一跳 ID。
     */
    private String nexthopId;

    /**
     * 下一跳类型。
     */
    private String nexthopType;

    /**
     * 描述。
     */
    private String description;

    public RouteRule setRouteRuleId(String routeRuleId) {
        this.routeRuleId = routeRuleId;
        return this;
    }

    public String getRouteRuleId() {
        return this.routeRuleId;
    }

    public RouteRule setRouteTableId(String routeTableId) {
        this.routeTableId = routeTableId;
        return this;
    }

    public String getRouteTableId() {
        return this.routeTableId;
    }

    public RouteRule setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
        return this;
    }

    public String getSourceAddress() {
        return this.sourceAddress;
    }

    public RouteRule setDestinationAddress(String destinationAddress) {
        this.destinationAddress = destinationAddress;
        return this;
    }

    public String getDestinationAddress() {
        return this.destinationAddress;
    }

    public RouteRule setNexthopId(String nexthopId) {
        this.nexthopId = nexthopId;
        return this;
    }

    public String getNexthopId() {
        return this.nexthopId;
    }

    public RouteRule setNexthopType(String nexthopType) {
        this.nexthopType = nexthopType;
        return this;
    }

    public String getNexthopType() {
        return this.nexthopType;
    }

    public RouteRule setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        return "RouteRule{" + "routeRuleId=" + routeRuleId + "\n" + "routeTableId=" + routeTableId + "\n" + "sourceAddress=" + sourceAddress + "\n" + "destinationAddress="
                + destinationAddress + "\n" + "nexthopId=" + nexthopId + "\n" + "nexthopType=" + nexthopType + "\n" + "description=" + description + "\n" + "}";
    }

}