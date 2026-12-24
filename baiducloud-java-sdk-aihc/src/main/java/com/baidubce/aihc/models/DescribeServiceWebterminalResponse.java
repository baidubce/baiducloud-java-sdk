package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceWebterminalResponse extends BaseBceResponse {

    /**
    * 请求ID
    */
    private String requestId;

    /**
    * WebTerminal的连接地址，WebSocket（wss）协议
    */
    private String webTerminalUrl;

    public String getRequestId() {
        return requestId;
    }

    public DescribeServiceWebterminalResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getWebTerminalUrl() {
        return webTerminalUrl;
    }

    public DescribeServiceWebterminalResponse setWebTerminalUrl(String webTerminalUrl) {
        this.webTerminalUrl = webTerminalUrl;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServiceWebterminalResponse{" + "requestId=" + requestId + "\n" + "webTerminalUrl=" + webTerminalUrl + "\n" + "}";
    }

}
