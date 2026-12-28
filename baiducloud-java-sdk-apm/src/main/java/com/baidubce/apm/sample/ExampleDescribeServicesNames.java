package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeServicesNamesRequest;
import com.baidubce.apm.models.DescribeServicesNamesResponse;
import com.baidubce.apm.models.Tag;
import java.util.ArrayList;

public class ExampleDescribeServicesNames {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        Tag tag = new Tag();
        tag.setKey("");
        tag.setValue("");

        DescribeServicesNamesRequest describeServicesNamesRequest = new DescribeServicesNamesRequest();
        describeServicesNamesRequest.setBeginDatetime("");
        describeServicesNamesRequest.setEndDatetime("");
        describeServicesNamesRequest.setServiceName("");
        describeServicesNamesRequest.setServiceId("");
        describeServicesNamesRequest.setLanguage("");
        describeServicesNamesRequest.setEnv("");
        describeServicesNamesRequest.setSource("");
        describeServicesNamesRequest.setTag(tag);
        describeServicesNamesRequest.setOrderBy("");
        describeServicesNamesRequest.setOrder("");
        describeServicesNamesRequest.setMetricFilters(new ArrayList<>());
        try {
            DescribeServicesNamesResponse response = client.describeServicesNames(describeServicesNamesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
