package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.ViewInstanceUpgradableMinorVersionsRequest;
import com.baidubce.rds.models.ViewInstanceUpgradableMinorVersionsResponse;

public class ExampleViewInstanceUpgradableMinorVersions {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        ViewInstanceUpgradableMinorVersionsRequest viewInstanceUpgradableMinorVersionsRequest = new ViewInstanceUpgradableMinorVersionsRequest();
        viewInstanceUpgradableMinorVersionsRequest.setInstanceId("");
        viewInstanceUpgradableMinorVersionsRequest.setLocale("");
        try {
            ViewInstanceUpgradableMinorVersionsResponse response = client.viewInstanceUpgradableMinorVersions(viewInstanceUpgradableMinorVersionsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
