package com.baidubce.cloudflow.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cloudflow.CloudflowClient;
import com.baidubce.cloudflow.models.CreateMigrationFromListRequest;
import com.baidubce.cloudflow.models.DestinationConfig;
import com.baidubce.cloudflow.models.ValidationMethodConfig;
import com.baidubce.cloudflow.models.CreateMigrationFromListResponse;
import com.baidubce.cloudflow.models.MigrationType;
import com.baidubce.cloudflow.models.ListSourceConfig;
import com.baidubce.cloudflow.models.DailySchedule;
import java.util.ArrayList;

public class ExampleCreateMigrationFromList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CloudflowClient client = new CloudflowClient(bceClientConfig);
        ListSourceConfig sourceConfig = new ListSourceConfig();
        sourceConfig.setProvider("");
        sourceConfig.setAk("");
        sourceConfig.setSk("");
        sourceConfig.setSessionToken("");
        sourceConfig.setEndpoint("");
        sourceConfig.setRegion("");
        sourceConfig.setBucket("");
        sourceConfig.setListFileURL(new ArrayList<>());
        sourceConfig.setObjectListLocation("");
        sourceConfig.setManifestURL("");
        sourceConfig.setKeepPath(0);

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

        CreateMigrationFromListRequest createMigrationFromListRequest = new CreateMigrationFromListRequest();
        createMigrationFromListRequest.setName("");
        createMigrationFromListRequest.setScheduleStartTime(0);
        createMigrationFromListRequest.setStrategy("");
        createMigrationFromListRequest.setSourceConfig(sourceConfig);
        createMigrationFromListRequest.setDestinationConfig(destinationConfig);
        createMigrationFromListRequest.setQps(0);
        createMigrationFromListRequest.setPerformanceSetting(new ArrayList<>());
        createMigrationFromListRequest.setMigrationType(migrationType);
        createMigrationFromListRequest.setMigrationMode("");
        createMigrationFromListRequest.setDailySchedule(dailySchedule);
        createMigrationFromListRequest.setValidationMethodConfig(validationMethodConfig);
        createMigrationFromListRequest.setReportLocation("");
        createMigrationFromListRequest.setAgentName("");
        try {
            CreateMigrationFromListResponse response = client.createMigrationFromList(createMigrationFromListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
