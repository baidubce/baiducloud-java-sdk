package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteExperimentRunsRequest extends BaseBceRequest {

    /**
    * 实验记录ID列表。
    */
    private List<String> ids;

    public List<String> getIds() {
        return ids;
    }

    public DeleteExperimentRunsRequest setIds(List<String> ids) {
        this.ids = ids;
        return this;
    }

}
