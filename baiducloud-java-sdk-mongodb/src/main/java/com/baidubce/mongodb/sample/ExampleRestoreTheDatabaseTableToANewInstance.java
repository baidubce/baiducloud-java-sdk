package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.RestoreTheDatabaseTableToANewInstanceRequest;
import java.util.ArrayList;

public class ExampleRestoreTheDatabaseTableToANewInstance {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        RestoreTheDatabaseTableToANewInstanceRequest restoreTheDatabaseTableToANewInstanceRequest = new RestoreTheDatabaseTableToANewInstanceRequest();
        restoreTheDatabaseTableToANewInstanceRequest.setSrcDbInstanceId("");
        restoreTheDatabaseTableToANewInstanceRequest.setSrcRegion("");
        restoreTheDatabaseTableToANewInstanceRequest.setRestoreTime("");
        restoreTheDatabaseTableToANewInstanceRequest.setBackupId("");
        restoreTheDatabaseTableToANewInstanceRequest.setTableRestore(false);
        restoreTheDatabaseTableToANewInstanceRequest.setTableRestoreParams(new ArrayList<>());
        try {
            client.restoreTheDatabaseTableToANewInstance(restoreTheDatabaseTableToANewInstanceRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
