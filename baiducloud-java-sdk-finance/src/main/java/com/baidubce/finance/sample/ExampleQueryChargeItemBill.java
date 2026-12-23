package com.baidubce.finance.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.finance.FinanceClient;
import com.baidubce.finance.models.QueryChargeItemBillRequest;
import com.baidubce.finance.models.QueryChargeItemBillResponse;

public class ExampleQueryChargeItemBill {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        FinanceClient client = new FinanceClient(bceClientConfig);
        QueryChargeItemBillRequest queryChargeItemBillRequest = new QueryChargeItemBillRequest();
        queryChargeItemBillRequest.setBillMonth("");
        queryChargeItemBillRequest.setBeginTime("");
        queryChargeItemBillRequest.setEndTime("");
        queryChargeItemBillRequest.setServiceType("");
        queryChargeItemBillRequest.setQueryAccountId("");
        queryChargeItemBillRequest.setPageNo(0);
        queryChargeItemBillRequest.setPageSize(0);
        try {
            QueryChargeItemBillResponse response = client.queryChargeItemBill(queryChargeItemBillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
