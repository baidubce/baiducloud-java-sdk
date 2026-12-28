package com.baidubce.apm.models;

import com.baidubce.model.AbstractBceStreamResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.InputStream;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExportCompareExperimentResultsResponse extends AbstractBceStreamResponse {

    /**
    * 响应数据流
    */
    @JsonIgnore
    private InputStream objectContent;

    public InputStream getObjectContent() {
        return objectContent;
    }

    public ExportCompareExperimentResultsResponse setObjectContent(InputStream objectContent) {
        this.objectContent = objectContent;
        return this;
    }

    /**
     * 将响应流写入用户指定的流字段（由 BceStreamResponseHandler 自动调用）
     */
    @Override
    public void populateStream(InputStream stream) {
        this.objectContent = stream;
    }
}
