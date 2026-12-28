package com.baidubce.cprom.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cprom.CpromClient;
import com.baidubce.cprom.models.ListPodMonitorsRequest;
import com.baidubce.cprom.models.ListPodMonitorsResponse;

public class ExampleListPodMonitors {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CpromClient client = new CpromClient(bceClientConfig);
        ListPodMonitorsRequest listPodMonitorsRequest = new ListPodMonitorsRequest();
        listPodMonitorsRequest.setInstanceId("");
        listPodMonitorsRequest.setAgentId("");
        listPodMonitorsRequest.setPageNo(0);
        listPodMonitorsRequest.setPageSize(0);
        listPodMonitorsRequest.setKeywordType("");
        listPodMonitorsRequest.setKeyword("");
        listPodMonitorsRequest.setOrderBy("");
        listPodMonitorsRequest.setOrder("");
        try {
            ListPodMonitorsResponse response = client.listPodMonitors(listPodMonitorsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
