package com.baidubce.finance.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.finance.FinanceClient;
import com.baidubce.finance.models.QueryResourceMonthBillRequest;
import com.baidubce.finance.models.QueryResourceMonthBillResponse;

public class ExampleQueryResourceMonthBill {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        FinanceClient client = new FinanceClient(bceClientConfig);
        QueryResourceMonthBillRequest queryResourceMonthBillRequest = new QueryResourceMonthBillRequest();
        queryResourceMonthBillRequest.setProductType("");
        queryResourceMonthBillRequest.setMonth("");
        queryResourceMonthBillRequest.setBeginTime("");
        queryResourceMonthBillRequest.setEndTime("");
        queryResourceMonthBillRequest.setGranularity("");
        queryResourceMonthBillRequest.setServiceType("");
        queryResourceMonthBillRequest.setInstanceId("");
        queryResourceMonthBillRequest.setQueryAccountId("");
        queryResourceMonthBillRequest.setShowControversial(false);
        queryResourceMonthBillRequest.setDisplaySystemUnit("");
        queryResourceMonthBillRequest.setPageNo(0);
        queryResourceMonthBillRequest.setPageSize(0);
        try {
            QueryResourceMonthBillResponse response = client.queryResourceMonthBill(queryResourceMonthBillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
