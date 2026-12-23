package com.baidubce.finance.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.finance.FinanceClient;
import com.baidubce.finance.models.QueryCostShareBillRequest;
import com.baidubce.finance.models.QueryCostShareBillResponse;

public class ExampleQueryCostShareBill {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        FinanceClient client = new FinanceClient(bceClientConfig);
        QueryCostShareBillRequest queryCostShareBillRequest = new QueryCostShareBillRequest();
        queryCostShareBillRequest.setPageNo(0);
        queryCostShareBillRequest.setPageSize(0);
        queryCostShareBillRequest.setMonth("");
        queryCostShareBillRequest.setStartDay("");
        queryCostShareBillRequest.setEndDay("");
        queryCostShareBillRequest.setQueryAccountId("");
        queryCostShareBillRequest.setProductType("");
        queryCostShareBillRequest.setServiceType("");
        queryCostShareBillRequest.setShowDeductPrice(false);
        queryCostShareBillRequest.setShowControversial(false);
        queryCostShareBillRequest.setDisplaySystemUnit("");
        try {
            QueryCostShareBillResponse response = client.queryCostShareBill(queryCostShareBillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
