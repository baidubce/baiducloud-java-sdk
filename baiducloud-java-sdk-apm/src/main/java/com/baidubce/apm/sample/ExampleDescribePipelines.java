package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribePipelinesRequest;
import com.baidubce.apm.models.DescribePipelinesResponse;

public class ExampleDescribePipelines {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribePipelinesRequest describePipelinesRequest = new DescribePipelinesRequest();
        describePipelinesRequest.setName("");
        describePipelinesRequest.setDatasetName("");
        describePipelinesRequest.setMode("");
        describePipelinesRequest.setState("");
        describePipelinesRequest.setOrderBy("");
        describePipelinesRequest.setOrder("");
        describePipelinesRequest.setPageNo(0);
        describePipelinesRequest.setPageSize(0);
        try {
            DescribePipelinesResponse response = client.describePipelines(describePipelinesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
