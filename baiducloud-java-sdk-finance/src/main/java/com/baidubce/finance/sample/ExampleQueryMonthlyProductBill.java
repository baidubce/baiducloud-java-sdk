package com.baidubce.finance.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.finance.FinanceClient;
import com.baidubce.finance.models.QueryMonthlyProductBillRequest;
import com.baidubce.finance.models.QueryMonthlyProductBillResponse;

public class ExampleQueryMonthlyProductBill {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        FinanceClient client = new FinanceClient(bceClientConfig);
        QueryMonthlyProductBillRequest queryMonthlyProductBillRequest = new QueryMonthlyProductBillRequest();
        queryMonthlyProductBillRequest.setBillMonth("");
        queryMonthlyProductBillRequest.setStartDay("");
        queryMonthlyProductBillRequest.setEndDay("");
        queryMonthlyProductBillRequest.setServiceType("");
        queryMonthlyProductBillRequest.setProductType("");
        queryMonthlyProductBillRequest.setQueryAccountId("");
        try {
            QueryMonthlyProductBillResponse response = client.queryMonthlyProductBill(queryMonthlyProductBillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
