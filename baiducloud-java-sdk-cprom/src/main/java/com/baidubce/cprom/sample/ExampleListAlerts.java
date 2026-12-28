package com.baidubce.cprom.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cprom.CpromClient;
import com.baidubce.cprom.models.ListAlertsRequest;
import com.baidubce.cprom.models.ListAlertsResponse;

public class ExampleListAlerts {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CpromClient client = new CpromClient(bceClientConfig);
        ListAlertsRequest listAlertsRequest = new ListAlertsRequest();
        listAlertsRequest.setInstanceId("");
        listAlertsRequest.setPageSize(0);
        listAlertsRequest.setPageNo(0);
        listAlertsRequest.setKeywordType("");
        listAlertsRequest.setKeyword("");
        try {
            ListAlertsResponse response = client.listAlerts(listAlertsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
