package com.baidubce.cfc.models;

import com.baidubce.util.JsonUtils;
import org.junit.Assert;
import org.junit.Test;

public class EventSourceMappingTest {
    @Test
    public void requestAndResponseJson() throws Exception {
        CreateEventSourceMappingRequest request = new CreateEventSourceMappingRequest()
                .setType("rocketmq").setClusterID("rocketmq-test")
                .setConsumerGroupId("group").setEnabled(false);
        String json = JsonUtils.toJsonString(request);
        Assert.assertTrue(json.contains("\"ClusterID\":\"rocketmq-test\""));
        Assert.assertTrue(json.contains("\"ConsumerGroupId\":\"group\""));
        Assert.assertTrue(json.contains("\"Enabled\":false"));

        EventSourceMapping mapping = JsonUtils.fromJsonString(
                "{\"UUID\":\"u\",\"clusterID\":\"rocketmq-test\",\"State\":\"Disabled\"}",
                EventSourceMapping.class);
        Assert.assertEquals("u", mapping.getUuid());
        Assert.assertEquals("rocketmq-test", mapping.getClusterID());
    }
}
