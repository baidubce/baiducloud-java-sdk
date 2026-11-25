package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.VersionUpgradeMigrationEvaluationApiRequest;
import com.baidubce.rds.models.VersionUpgradeMigrationEvaluationApiResponse;

public class ExampleVersionUpgradeMigrationEvaluationApi {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        VersionUpgradeMigrationEvaluationApiRequest versionUpgradeMigrationEvaluationApiRequest = new VersionUpgradeMigrationEvaluationApiRequest();
        versionUpgradeMigrationEvaluationApiRequest.setInstanceId("");
        try {
            VersionUpgradeMigrationEvaluationApiResponse response = client.versionUpgradeMigrationEvaluationApi(versionUpgradeMigrationEvaluationApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
