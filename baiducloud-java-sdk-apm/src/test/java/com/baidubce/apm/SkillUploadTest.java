package com.baidubce.apm;

import com.baidubce.apm.models.DescribeEvaluationResultResponse;
import com.baidubce.http.Headers;
import com.baidubce.http.HttpMethodName;
import com.baidubce.internal.InternalRequest;
import com.baidubce.util.JsonUtils;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import org.apache.commons.io.IOUtils;
import org.junit.Test;

import static org.junit.Assert.*;

public class SkillUploadTest {
    private InternalRequest request() {
        return new InternalRequest(HttpMethodName.POST, URI.create("http://localhost/v1/apm"));
    }

    @Test
    public void preservesFormAndBytes() throws Exception {
        for (String key : new String[]{"name", "id"}) {
            InternalRequest r = request();
            byte[] zip = new byte[]{80, 75, 3, 4, 0, (byte) 255};
            SkillUpload.fill(r, key, "demo", "订单", "/tmp/order.ZIP", new ByteArrayInputStream(zip));
            String type = r.getHeaders().get(Headers.CONTENT_TYPE);
            assertTrue(type.startsWith("multipart/form-data; boundary="));
            String boundary = "--" + type.substring(type.indexOf('=') + 1);
            String body = new String(IOUtils.toByteArray(r.getContent()), StandardCharsets.ISO_8859_1);
            assertTrue(body.startsWith(boundary + "\r\n"));
            assertTrue(body.contains("name=\"" + key + "\"\r\n\r\ndemo\r\n"));
            String desc = new String("订单".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
            assertTrue(body.contains("name=\"description\"\r\n\r\n" + desc + "\r\n"));
            assertTrue(body.contains("name=\"file\"; filename=\"order.ZIP\""));
            assertTrue(body.endsWith("\r\n\r\n" + new String(zip, StandardCharsets.ISO_8859_1)
                    + "\r\n" + boundary + "--\r\n"));
        }
    }

    @Test
    public void rejectsInvalidInput() {
        for (int length : new int[]{0, 10 * 1024 * 1024 + 1}) {
            assertThrows(IllegalArgumentException.class, () -> SkillUpload.fill(request(), "id", "x", "test",
                    "test.zip", new ByteArrayInputStream(new byte[length])));
        }
        assertThrows(IllegalArgumentException.class, () -> SkillUpload.fill(request(), "name", "x", "test",
                "bad\r\nfile.zip", new ByteArrayInputStream(new byte[]{1})));
    }

    @Test
    public void responseHeadersRemainSeparateFromEvaluationMetadata() throws Exception {
        DescribeEvaluationResultResponse r = new DescribeEvaluationResultResponse();
        r.setMetadata(Collections.singletonMap("x-bce-request-id", "req-test"));
        String json = "{\"metadata\":{\"traceId\":\"tr-test\",\"dataTimestamp\":0}}";
        JsonUtils.load(new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8)), r);
        assertEquals("req-test", r.getMetadata().get("x-bce-request-id"));
        assertEquals("tr-test", r.getEvaluationMetadata().getTraceId());
        assertEquals(JsonUtils.jsonNodeOf(json), JsonUtils.jsonNodeOf(r.toJsonString()));
    }
}
