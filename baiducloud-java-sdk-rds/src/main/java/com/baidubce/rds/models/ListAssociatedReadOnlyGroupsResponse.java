package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListAssociatedReadOnlyGroupsResponse extends BaseBceResponse {

    /**
    * 只读组列表
    */
    private List<RoGroup> roGroupList;

    public List<RoGroup> getRoGroupList() {
        return roGroupList;
    }

    public ListAssociatedReadOnlyGroupsResponse setRoGroupList(List<RoGroup> roGroupList) {
        this.roGroupList = roGroupList;
        return this;
    }

    @Override
    public String toString() {
        return "ListAssociatedReadOnlyGroupsResponse{" + "roGroupList=" + roGroupList + "\n" + "}";
    }

}
