package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeletePipelinesRequest extends BaseBceRequest {

    /**
    * Pipeline ID 列表，允许批量删除。
    */
    private List<String> ids;

    public List<String> getIds() {
        return ids;
    }

    public DeletePipelinesRequest setIds(List<String> ids) {
        this.ids = ids;
        return this;
    }

}
