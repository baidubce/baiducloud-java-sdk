package com.baidubce.agentworks;

import com.baidubce.http.BceHttpResponse;
import com.baidubce.http.Headers;
import com.baidubce.http.handler.HttpResponseHandler;
import com.baidubce.model.AbstractBceResponse;
import com.baidubce.util.JsonUtils;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.Map;

/**
 * AgentWorks 模块 JSON 响应处理器：在模块内解包成功响应的
 * {"result": &lt;payload&gt;, "requestId": "&lt;id&gt;"} 外壳后再绑定到响应模型。
 *
 * <p>不改动公共 core 的 BceJsonResponseHandler，避免影响响应本身带 result 字段的其他产品
 * （如 mongodb / rds / aigw 的单字段 result 响应）。</p>
 */
public class AgentworksJsonResponseHandler implements HttpResponseHandler {
    @Override
    public boolean handle(BceHttpResponse httpResponse, AbstractBceResponse response) throws Exception {
        InputStream content = httpResponse.getContent();
        if (content != null) {
            try {
                if (!isEmptyContentLength(response)) {
                    int firstByte = content.read();
                    if (firstByte != -1) {
                        InputStream restoredContent = new SequenceInputStream(
                                new ByteArrayInputStream(new byte[] {(byte) firstByte}),
                                content);
                        loadJson(restoredContent, response);
                    }
                }
            } finally {
                content.close();
            }
        }
        return true;
    }

    private boolean isEmptyContentLength(AbstractBceResponse response) {
        Map<String, String> metadata = response.getMetadata();
        if (metadata == null) {
            return false;
        }
        String length = metadata.get(Headers.CONTENT_LENGTH);
        if (length == null) {
            return false;
        }
        try {
            return Long.parseLong(length) == 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void loadJson(InputStream content, AbstractBceResponse response) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = content.read(buf)) != -1) {
            out.write(buf, 0, n);
        }
        byte[] raw = out.toByteArray();
        if (raw.length == 0) {
            return;
        }
        JsonNode root = JsonUtils.getObjectMapper().readTree(raw);
        if (root != null && root.isObject() && root.size() <= 2) {
            JsonNode resultNode = root.get("result");
            boolean hasRequestId = root.has("requestId");
            if (resultNode != null && (hasRequestId || root.size() == 1)) {
                JsonUtils.getObjectMapper().readerForUpdating(response).readValue(resultNode);
                return;
            }
        }
        JsonUtils.getObjectMapper().readerForUpdating(response).readValue(root);
    }
}
