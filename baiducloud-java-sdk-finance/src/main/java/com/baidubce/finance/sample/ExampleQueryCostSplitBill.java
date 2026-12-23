package com.baidubce.finance.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.finance.FinanceClient;
import com.baidubce.finance.models.QueryCostSplitBillRequest;
import com.baidubce.finance.models.QueryCostSplitBillResponse;

public class ExampleQueryCostSplitBill {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        FinanceClient client = new FinanceClient(bceClientConfig);
        QueryCostSplitBillRequest queryCostSplitBillRequest = new QueryCostSplitBillRequest();
        queryCostSplitBillRequest.setPageNo(0);
        queryCostSplitBillRequest.setPageSize(0);
        queryCostSplitBillRequest.setMonth("");
        queryCostSplitBillRequest.setStartDay("");
        queryCostSplitBillRequest.setEndDay("");
        queryCostSplitBillRequest.setQueryAccountId("");
        queryCostSplitBillRequest.setProductType("");
        queryCostSplitBillRequest.setServiceType("");
        queryCostSplitBillRequest.setInstanceId("");
        try {
            QueryCostSplitBillResponse response = client.queryCostSplitBill(queryCostSplitBillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
