package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAnalysisPathResponse extends BaseBceResponse {

    /**
    * 创建的路径ID
    */
    private String pathId;

    public String getPathId() {
        return pathId;
    }

    public CreateAnalysisPathResponse setPathId(String pathId) {
        this.pathId = pathId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateAnalysisPathResponse{" + "pathId=" + pathId + "\n" + "}";
    }

}
