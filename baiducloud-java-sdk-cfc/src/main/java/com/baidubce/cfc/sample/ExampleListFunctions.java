package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.ListFunctionsRequest;
import com.baidubce.cfc.models.ListFunctionsResponse;

public class ExampleListFunctions {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        ListFunctionsRequest listFunctionsRequest = new ListFunctionsRequest();
        listFunctionsRequest.setFunctionVersion("");
        listFunctionsRequest.setMarker("");
        listFunctionsRequest.setMaxItems(0);
        listFunctionsRequest.setPage(0);
        listFunctionsRequest.setPageSize(0);
        listFunctionsRequest.setSearchFN("");
        listFunctionsRequest.setRuntime("");
        listFunctionsRequest.setServiceName("");
        try {
            ListFunctionsResponse response = client.listFunctions(listFunctionsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
