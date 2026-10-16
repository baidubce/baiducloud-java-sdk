package com.baidubce.cfc.models;

import com.baidubce.model.AbstractBceStreamResponse;

/** Raw function invocation response. Close it after consuming {@link #getContent()}. */
public class InvocationsResponse extends AbstractBceStreamResponse {

    private static final String FUNCTION_ERROR_HEADER = "x-bce-function-error";
    private static final String LOG_RESULT_HEADER = "x-bce-log-result";

    public String getFunctionError() {
        return getMetadata() == null ? null : getMetadata().get(FUNCTION_ERROR_HEADER);
    }

    public String getLogResult() {
        return getMetadata() == null ? null : getMetadata().get(LOG_RESULT_HEADER);
    }
}
