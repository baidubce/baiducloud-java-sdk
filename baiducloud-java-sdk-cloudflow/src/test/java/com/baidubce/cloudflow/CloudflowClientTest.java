package com.baidubce.cloudflow;

import com.baidubce.cloudflow.models.CreateMigrationFromListRequest;
import com.baidubce.cloudflow.models.CreateMigrationFromListResponse;
import com.baidubce.cloudflow.models.CreateMigrationTaskRequest;
import com.baidubce.cloudflow.models.CreateMigrationTaskResponse;
import com.baidubce.cloudflow.models.DeleteMigrationTaskRequest;
import com.baidubce.cloudflow.models.DeleteMigrationTaskResponse;
import com.baidubce.cloudflow.models.GetMigrationResultRequest;
import com.baidubce.cloudflow.models.GetMigrationResultResponse;
import com.baidubce.cloudflow.models.GetMigrationTaskRequest;
import com.baidubce.cloudflow.models.GetMigrationTaskResponse;
import com.baidubce.cloudflow.models.ListAgentsResponse;
import com.baidubce.cloudflow.models.ListMigrationTasksSimpleResponse;
import com.baidubce.cloudflow.models.PauseMigrationTaskRequest;
import com.baidubce.cloudflow.models.PauseMigrationTaskResponse;
import com.baidubce.cloudflow.models.ResumeMigrationTaskRequest;
import com.baidubce.cloudflow.models.ResumeMigrationTaskResponse;
import com.baidubce.cloudflow.models.RetryMigrationTaskRequest;
import com.baidubce.cloudflow.models.RetryMigrationTaskResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.ArrayList;

/**
 * API tests for CloudflowClient
 */
public class CloudflowClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private CloudflowClient cloudflowClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        cloudflowClient = new CloudflowClient(config);
    }

    /**
     * createMigrationFromList
     *
     */
    @Test
    public void createMigrationFromListTest() {
        CreateMigrationFromListRequest createMigrationFromListRequest = new CreateMigrationFromListRequest();
        createMigrationFromListRequest.setName("");
        createMigrationFromListRequest.setScheduleStartTime(0);
        createMigrationFromListRequest.setStrategy("");
        createMigrationFromListRequest.setSourceConfig(null);
        createMigrationFromListRequest.setDestinationConfig(null);
        createMigrationFromListRequest.setQps(0);
        createMigrationFromListRequest.setPerformanceSetting(new ArrayList<>());
        createMigrationFromListRequest.setMigrationType(null);
        createMigrationFromListRequest.setMigrationMode("");
        createMigrationFromListRequest.setDailySchedule(null);
        createMigrationFromListRequest.setValidationMethodConfig(null);
        createMigrationFromListRequest.setReportLocation("");
        createMigrationFromListRequest.setAgentName("");
        CreateMigrationFromListResponse response = cloudflowClient.createMigrationFromList(createMigrationFromListRequest);
        System.out.println(response);
    }
    /**
     * createMigrationTask
     *
     */
    @Test
    public void createMigrationTaskTest() {
        CreateMigrationTaskRequest createMigrationTaskRequest = new CreateMigrationTaskRequest();
        createMigrationTaskRequest.setName("");
        createMigrationTaskRequest.setScheduleStartTime(0);
        createMigrationTaskRequest.setStrategy("");
        createMigrationTaskRequest.setSourceConfig(null);
        createMigrationTaskRequest.setDestinationConfig(null);
        createMigrationTaskRequest.setQps(0);
        createMigrationTaskRequest.setPerformanceSetting(new ArrayList<>());
        createMigrationTaskRequest.setNotIncludeContent(new ArrayList<>());
        createMigrationTaskRequest.setMigrationType(null);
        createMigrationTaskRequest.setMigrationMode("");
        createMigrationTaskRequest.setDailySchedule(null);
        createMigrationTaskRequest.setValidationMethodConfig(null);
        createMigrationTaskRequest.setAgentName("");
        CreateMigrationTaskResponse response = cloudflowClient.createMigrationTask(createMigrationTaskRequest);
        System.out.println(response);
    }
    /**
     * deleteMigrationTask
     *
     */
    @Test
    public void deleteMigrationTaskTest() {
        DeleteMigrationTaskRequest deleteMigrationTaskRequest = new DeleteMigrationTaskRequest();
        deleteMigrationTaskRequest.setTaskID("");
        DeleteMigrationTaskResponse response = cloudflowClient.deleteMigrationTask(deleteMigrationTaskRequest);
        System.out.println(response);
    }
    /**
     * getMigrationResult
     *
     */
    @Test
    public void getMigrationResultTest() {
        GetMigrationResultRequest getMigrationResultRequest = new GetMigrationResultRequest();
        getMigrationResultRequest.setTaskID("");
        GetMigrationResultResponse response = cloudflowClient.getMigrationResult(getMigrationResultRequest);
        System.out.println(response);
    }
    /**
     * getMigrationTask
     *
     */
    @Test
    public void getMigrationTaskTest() {
        GetMigrationTaskRequest getMigrationTaskRequest = new GetMigrationTaskRequest();
        getMigrationTaskRequest.setTaskID("");
        GetMigrationTaskResponse response = cloudflowClient.getMigrationTask(getMigrationTaskRequest);
        System.out.println(response);
    }
    /**
     * listAgents
     *
     */
    @Test
    public void listAgentsTest() {
        ListAgentsResponse response = cloudflowClient.listAgents();
        System.out.println(response);
    }
    /**
     * listMigrationTasksSimple
     *
     */
    @Test
    public void listMigrationTasksSimpleTest() {
        ListMigrationTasksSimpleResponse response = cloudflowClient.listMigrationTasksSimple();
        System.out.println(response);
    }
    /**
     * pauseMigrationTask
     *
     */
    @Test
    public void pauseMigrationTaskTest() {
        PauseMigrationTaskRequest pauseMigrationTaskRequest = new PauseMigrationTaskRequest();
        pauseMigrationTaskRequest.setTaskID("");
        PauseMigrationTaskResponse response = cloudflowClient.pauseMigrationTask(pauseMigrationTaskRequest);
        System.out.println(response);
    }
    /**
     * resumeMigrationTask
     *
     */
    @Test
    public void resumeMigrationTaskTest() {
        ResumeMigrationTaskRequest resumeMigrationTaskRequest = new ResumeMigrationTaskRequest();
        resumeMigrationTaskRequest.setTaskID("");
        ResumeMigrationTaskResponse response = cloudflowClient.resumeMigrationTask(resumeMigrationTaskRequest);
        System.out.println(response);
    }
    /**
     * retryMigrationTask
     *
     */
    @Test
    public void retryMigrationTaskTest() {
        RetryMigrationTaskRequest retryMigrationTaskRequest = new RetryMigrationTaskRequest();
        retryMigrationTaskRequest.setTaskID("");
        RetryMigrationTaskResponse response = cloudflowClient.retryMigrationTask(retryMigrationTaskRequest);
        System.out.println(response);
    }
}
