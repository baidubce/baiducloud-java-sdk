package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeTrajectoriesRequest;
import com.baidubce.apm.models.DescribeTrajectoriesResponse;
import java.util.ArrayList;

public class ExampleDescribeTrajectories {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeTrajectoriesRequest describeTrajectoriesRequest = new DescribeTrajectoriesRequest();
        describeTrajectoriesRequest.setBeginTime("");
        describeTrajectoriesRequest.setEndTime("");
        describeTrajectoriesRequest.setFilters(new ArrayList<>());
        describeTrajectoriesRequest.setOrderBy("");
        describeTrajectoriesRequest.setOrder("");
        describeTrajectoriesRequest.setMarker("");
        try {
            DescribeTrajectoriesResponse response = client.describeTrajectories(describeTrajectoriesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
