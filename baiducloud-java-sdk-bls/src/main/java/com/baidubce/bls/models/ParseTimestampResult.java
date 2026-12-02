package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ParseTimestampResult {
    /**
     * 从样例日志中按 `timestampKey` 和 `dateFormat` 匹配到的原始时间串。未匹配到时为空串
     */
    private String srcTimestamp;

    /**
     * 解析后的时间。未匹配到时为空串
     */
    private String parsedTimestamp;

    public ParseTimestampResult setSrcTimestamp(String srcTimestamp) {
        this.srcTimestamp = srcTimestamp;
        return this;
    }

    public String getSrcTimestamp() {
        return this.srcTimestamp;
    }

    public ParseTimestampResult setParsedTimestamp(String parsedTimestamp) {
        this.parsedTimestamp = parsedTimestamp;
        return this;
    }

    public String getParsedTimestamp() {
        return this.parsedTimestamp;
    }

    @Override
    public String toString() {
        return "ParseTimestampResult{" + "srcTimestamp=" + srcTimestamp + "\n" + "parsedTimestamp=" + parsedTimestamp + "\n" + "}";
    }

}