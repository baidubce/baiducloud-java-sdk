package com.baidubce.finance;

import com.baidubce.finance.models.CreateRenewResourceRuleRequest;
import com.baidubce.finance.models.GetRenewResourceListRequest;
import com.baidubce.finance.models.GetRenewResourceListResponse;
import com.baidubce.finance.models.QueryChargeItemBillRequest;
import com.baidubce.finance.models.QueryChargeItemBillResponse;
import com.baidubce.finance.models.QueryCostShareBillRequest;
import com.baidubce.finance.models.QueryCostShareBillResponse;
import com.baidubce.finance.models.QueryCostSplitBillRequest;
import com.baidubce.finance.models.QueryCostSplitBillResponse;
import com.baidubce.finance.models.QueryMonthlyProductBillRequest;
import com.baidubce.finance.models.QueryMonthlyProductBillResponse;
import com.baidubce.finance.models.QueryResourceMonthBillRequest;
import com.baidubce.finance.models.QueryResourceMonthBillResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.ArrayList;

/**
 * API tests for FinanceClient
 */
public class FinanceClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private FinanceClient financeClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        financeClient = new FinanceClient(config);
    }

    /**
     * createRenewResourceRule
     *
     */
    @Test
    public void createRenewResourceRuleTest() {
        CreateRenewResourceRuleRequest createRenewResourceRuleRequest = new CreateRenewResourceRuleRequest();
        createRenewResourceRuleRequest.setAccountId("");
        createRenewResourceRuleRequest.setServiceType("");
        createRenewResourceRuleRequest.setRegion("");
        createRenewResourceRuleRequest.setInstanceId("");
        createRenewResourceRuleRequest.setRenewTimeUnit("");
        createRenewResourceRuleRequest.setRenewTime("");
        financeClient.createRenewResourceRule(createRenewResourceRuleRequest);
    }
    /**
     * getRenewResourceList
     *
     */
    @Test
    public void getRenewResourceListTest() {
        GetRenewResourceListRequest getRenewResourceListRequest = new GetRenewResourceListRequest();
        getRenewResourceListRequest.setQueryAccountId("");
        getRenewResourceListRequest.setServiceType("");
        getRenewResourceListRequest.setRegion("");
        getRenewResourceListRequest.setExpiredDays(0);
        getRenewResourceListRequest.setShortOrInstanceIds(new ArrayList<>());
        getRenewResourceListRequest.setPageNo(0);
        getRenewResourceListRequest.setPageSize(0);
        GetRenewResourceListResponse response = financeClient.getRenewResourceList(getRenewResourceListRequest);
        System.out.println(response);
    }
    /**
     * queryChargeItemBill
     *
     */
    @Test
    public void queryChargeItemBillTest() {
        QueryChargeItemBillRequest queryChargeItemBillRequest = new QueryChargeItemBillRequest();
        queryChargeItemBillRequest.setBillMonth("");
        queryChargeItemBillRequest.setBeginTime("");
        queryChargeItemBillRequest.setEndTime("");
        queryChargeItemBillRequest.setServiceType("");
        queryChargeItemBillRequest.setQueryAccountId("");
        queryChargeItemBillRequest.setPageNo(0);
        queryChargeItemBillRequest.setPageSize(0);
        QueryChargeItemBillResponse response = financeClient.queryChargeItemBill(queryChargeItemBillRequest);
        System.out.println(response);
    }
    /**
     * queryCostShareBill
     *
     */
    @Test
    public void queryCostShareBillTest() {
        QueryCostShareBillRequest queryCostShareBillRequest = new QueryCostShareBillRequest();
        queryCostShareBillRequest.setMonth("");
        queryCostShareBillRequest.setStartDay("");
        queryCostShareBillRequest.setEndDay("");
        queryCostShareBillRequest.setQueryAccountId("");
        queryCostShareBillRequest.setProductType("");
        queryCostShareBillRequest.setServiceType("");
        queryCostShareBillRequest.setShowDeductPrice(false);
        queryCostShareBillRequest.setShowControversial(false);
        queryCostShareBillRequest.setDisplaySystemUnit("");
        queryCostShareBillRequest.setPageNo(0);
        queryCostShareBillRequest.setPageSize(0);
        QueryCostShareBillResponse response = financeClient.queryCostShareBill(queryCostShareBillRequest);
        System.out.println(response);
    }
    /**
     * queryCostSplitBill
     *
     */
    @Test
    public void queryCostSplitBillTest() {
        QueryCostSplitBillRequest queryCostSplitBillRequest = new QueryCostSplitBillRequest();
        queryCostSplitBillRequest.setMonth("");
        queryCostSplitBillRequest.setStartDay("");
        queryCostSplitBillRequest.setEndDay("");
        queryCostSplitBillRequest.setQueryAccountId("");
        queryCostSplitBillRequest.setProductType("");
        queryCostSplitBillRequest.setServiceType("");
        queryCostSplitBillRequest.setInstanceId("");
        queryCostSplitBillRequest.setPageNo(0);
        queryCostSplitBillRequest.setPageSize(0);
        QueryCostSplitBillResponse response = financeClient.queryCostSplitBill(queryCostSplitBillRequest);
        System.out.println(response);
    }
    /**
     * queryMonthlyProductBill
     *
     */
    @Test
    public void queryMonthlyProductBillTest() {
        QueryMonthlyProductBillRequest queryMonthlyProductBillRequest = new QueryMonthlyProductBillRequest();
        queryMonthlyProductBillRequest.setBillMonth("");
        queryMonthlyProductBillRequest.setStartDay("");
        queryMonthlyProductBillRequest.setEndDay("");
        queryMonthlyProductBillRequest.setServiceType("");
        queryMonthlyProductBillRequest.setProductType("");
        queryMonthlyProductBillRequest.setQueryAccountId("");
        QueryMonthlyProductBillResponse response = financeClient.queryMonthlyProductBill(queryMonthlyProductBillRequest);
        System.out.println(response);
    }
    /**
     * queryResourceMonthBill
     *
     */
    @Test
    public void queryResourceMonthBillTest() {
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
        QueryResourceMonthBillResponse response = financeClient.queryResourceMonthBill(queryResourceMonthBillRequest);
        System.out.println(response);
    }
}
