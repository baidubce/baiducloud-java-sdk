package com.baidubce.cloudflow.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cloudflow.CloudflowClient;
import com.baidubce.cloudflow.models.CreateMigrationTaskRequest;
import com.baidubce.cloudflow.models.DestinationConfig;
import com.baidubce.cloudflow.models.CreateMigrationTaskResponse;
import com.baidubce.cloudflow.models.SourceConfig;
import com.baidubce.cloudflow.models.ValidationMethodConfig;
import com.baidubce.cloudflow.models.MigrationType;
import com.baidubce.cloudflow.models.DailySchedule;
import java.util.ArrayList;

public class ExampleCreateMigrationTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CloudflowClient client = new CloudflowClient(bceClientConfig);
        SourceConfig sourceConfig = new SourceConfig();
        sourceConfig.setProvider("");
        sourceConfig.setAk("");
        sourceConfig.setSk("");
        sourceConfig.setSessionToken("");
        sourceConfig.setEndpoint("");
        sourceConfig.setRegion("");
        sourceConfig.setBucket("");
        sourceConfig.setPrefixes(new ArrayList<>());
        sourceConfig.setObjectBeginTime(0);
        sourceConfig.setObjectEndTime(0);
        sourceConfig.setUrlList("");
        sourceConfig.setKeepPath(0);
        sourceConfig.setShareCode("");
        sourceConfig.setShareLink("");
        sourceConfig.setAppID("");
        sourceConfig.setSpaceToken("");

        DestinationConfig destinationConfig = new DestinationConfig();
        destinationConfig.setAk("");
        destinationConfig.setSk("");
        destinationConfig.setSessionToken("");
        destinationConfig.setBucket("");
        destinationConfig.setPrefix("");
        destinationConfig.setRegion("");
        destinationConfig.setAcl("");
        destinationConfig.setStorageClass("");
        destinationConfig.setEndpoint("");
        destinationConfig.setProvider("");
        destinationConfig.setRenameMode("");
        destinationConfig.setAppID("");
        destinationConfig.setSpaceToken("");

        MigrationType migrationType = new MigrationType();
        migrationType.setType("");
        migrationType.setIncreaseScanIntervalInHours(0);
        migrationType.setIncreaseTimes(0);

        DailySchedule dailySchedule = new DailySchedule();
        dailySchedule.setStart("");
        dailySchedule.setEnd("");

        ValidationMethodConfig validationMethodConfig = new ValidationMethodConfig();
        validationMethodConfig.setEnableCRC64ECMAValidation(false);
        validationMethodConfig.setEnableMD5Validation(false);

        CreateMigrationTaskRequest createMigrationTaskRequest = new CreateMigrationTaskRequest();
        createMigrationTaskRequest.setName("");
        createMigrationTaskRequest.setScheduleStartTime(0);
        createMigrationTaskRequest.setStrategy("");
        createMigrationTaskRequest.setSourceConfig(sourceConfig);
        createMigrationTaskRequest.setDestinationConfig(destinationConfig);
        createMigrationTaskRequest.setQps(0);
        createMigrationTaskRequest.setPerformanceSetting(new ArrayList<>());
        createMigrationTaskRequest.setNotIncludeContent(new ArrayList<>());
        createMigrationTaskRequest.setMigrationType(migrationType);
        createMigrationTaskRequest.setMigrationMode("");
        createMigrationTaskRequest.setDailySchedule(dailySchedule);
        createMigrationTaskRequest.setValidationMethodConfig(validationMethodConfig);
        createMigrationTaskRequest.setAgentName("");
        try {
            CreateMigrationTaskResponse response = client.createMigrationTask(createMigrationTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
