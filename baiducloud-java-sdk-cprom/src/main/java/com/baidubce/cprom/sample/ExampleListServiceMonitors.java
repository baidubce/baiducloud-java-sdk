package com.baidubce.cprom.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cprom.CpromClient;
import com.baidubce.cprom.models.ListServiceMonitorsRequest;
import com.baidubce.cprom.models.ListServiceMonitorsResponse;

public class ExampleListServiceMonitors {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CpromClient client = new CpromClient(bceClientConfig);
        ListServiceMonitorsRequest listServiceMonitorsRequest = new ListServiceMonitorsRequest();
        listServiceMonitorsRequest.setInstanceId("");
        listServiceMonitorsRequest.setAgentId("");
        listServiceMonitorsRequest.setPageNo(0);
        listServiceMonitorsRequest.setPageSize(0);
        listServiceMonitorsRequest.setKeywordType("");
        listServiceMonitorsRequest.setKeyword("");
        listServiceMonitorsRequest.setOrderBy("");
        listServiceMonitorsRequest.setOrder("");
        try {
            ListServiceMonitorsResponse response = client.listServiceMonitors(listServiceMonitorsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
