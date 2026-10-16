package com.baidubce.cfc.models;

import com.baidubce.util.JsonUtils;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ExecutionResponseTest {

    private static final String RESPONSE = "{\"startedTime\":1640608416307,\"stoppedTime\":1640608416308}";

    @Test
    public void shouldDeserialize64BitTimestamps() {
        StartExecutionResponse start = JsonUtils.fromJsonString(RESPONSE, StartExecutionResponse.class);
        StopExecutionResponse stop = JsonUtils.fromJsonString(RESPONSE, StopExecutionResponse.class);
        DescribeExecutionResponse describe = JsonUtils.fromJsonString(RESPONSE, DescribeExecutionResponse.class);

        assertEquals(Long.valueOf(1640608416307L), start.getStartedTime());
        assertEquals(Long.valueOf(1640608416308L), stop.getStoppedTime());
        assertEquals(Long.valueOf(1640608416307L), describe.getStartedTime());
    }

    @Test
    public void shouldDeserializeDeadLetterTopic() {
        FunctionConfiguration configuration = JsonUtils.fromJsonString(
                "{\"DeadLetterTopic\":\"topic-brn\"}", FunctionConfiguration.class);

        assertEquals("topic-brn", configuration.getDeadLetterTopic());
    }

    @Test
    public void shouldDeserializeNestedExecutionHistoryEvents() {
        String responseBody = "{\"events\":[{\"costTime\":86,\"eventDetail\":\"{}\","
                + "\"eventId\":\"1\",\"executionId\":\"execution-id\",\"stateName\":\"state\","
                + "\"time\":1640608954782,\"type\":\"ExecutionStarted\"}],"
                + "\"executionName\":\"execution-name\"}";

        GetExecutionHistoryResponse response = JsonUtils.fromJsonString(
                responseBody, GetExecutionHistoryResponse.class);

        assertEquals(1, response.getEvents().size());
        assertEquals(Long.valueOf(86L), response.getEvents().get(0).getCostTime());
        assertEquals(Long.valueOf(1640608954782L), response.getEvents().get(0).getTime());
        assertEquals("execution-name", response.getExecutionName());
    }
}
