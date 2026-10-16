package com.baidubce.cfc.models;

import java.util.Arrays;
import java.util.List;

import com.baidubce.util.JsonUtils;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RelationConfigurationTest {

    @Test
    public void shouldDeserializeBosEventTypeArray() {
        RelationConfiguration configuration = JsonUtils.fromJsonString(
                "{\"EventType\":[\"PutObject\",\"DeleteObject\"]}",
                RelationConfiguration.class);

        assertTrue(configuration.getEventType() instanceof List);
        assertEquals(Arrays.asList("PutObject", "DeleteObject"), configuration.getEventType());
    }

    @Test
    public void shouldDeserializeCdnEventTypeString() {
        RelationConfiguration configuration = JsonUtils.fromJsonString(
                "{\"EventType\":\"CachedObjectsBlocked\"}",
                RelationConfiguration.class);

        assertEquals("CachedObjectsBlocked", configuration.getEventType());
    }
}
