package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExportAnnotationQueueItemsRequest extends BaseBceRequest {

    /**
    * 标注队列 ID。
    */
    private String queueId;

    /**
    * 只导出勾选的 Trace。省略时导出整个队列，传 []、null 或空白 ID 返回 400。
    */
    private List<String> traceIds;

    /**
    * 下载文件格式。支持 CSV 和 JSONL，区分大小写。
    */
    private String exportFormat;

    public String getQueueId() {
        return queueId;
    }

    public ExportAnnotationQueueItemsRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public List<String> getTraceIds() {
        return traceIds;
    }

    public ExportAnnotationQueueItemsRequest setTraceIds(List<String> traceIds) {
        this.traceIds = traceIds;
        return this;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public ExportAnnotationQueueItemsRequest setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
        return this;
    }

}
