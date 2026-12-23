package com.baidubce.finance;

import com.baidubce.AbstractBceClient;
import com.baidubce.http.handler.HttpResponseHandler;
import com.baidubce.http.handler.BceErrorResponseHandler;
import com.baidubce.http.handler.BceJsonResponseHandler;
import com.baidubce.http.handler.BceMetadataResponseHandler;
import com.baidubce.BceClientConfiguration;
import com.baidubce.internal.InternalRequest;
import com.baidubce.http.HttpMethodName;
import com.baidubce.model.AbstractBceRequest;
import com.baidubce.auth.SignOptions;
import com.baidubce.util.RequestBodyUtils;
import java.util.Arrays;
import java.util.HashSet;
import com.baidubce.common.BaseBceResponse;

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

public class FinanceClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String VERSION_V1 = "v1";
    private static final String CONSTANT_BILL = "bill";
    private static final String CONSTANT_SHARE = "share";
    private static final String CONSTANT_RESOURCE = "resource";
    private static final String CONSTANT_MONTH = "month";
    private static final String CONSTANT_RENEW = "renew";
    private static final String CONSTANT_LIST = "list";
    private static final String CONSTANT_SUMMARY = "summary";
    private static final String CONSTANT_COST = "cost";
    private static final String CONSTANT_SPLIT = "split";
    private static final String CONSTANT_RULE = "rule";
    private static final String CONSTANT_CREATE = "create";
    private static final String CONSTANT_CHARGEITEM = "chargeitem";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public FinanceClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public FinanceClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * createRenewResourceRule
     * 
     * @param request 入参结构体
     */
    public void createRenewResourceRule(CreateRenewResourceRuleRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_RENEW, CONSTANT_RESOURCE, CONSTANT_RULE, CONSTANT_CREATE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * getRenewResourceList
     * 
     * @param request 入参结构体
     * @return GetRenewResourceListResponse
     */
    public GetRenewResourceListResponse getRenewResourceList(GetRenewResourceListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_RENEW, CONSTANT_RESOURCE, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, GetRenewResourceListResponse.class);
    }

    /**
     * queryChargeItemBill
     * 
     * @param request 入参结构体
     * @return QueryChargeItemBillResponse
     */
    public QueryChargeItemBillResponse queryChargeItemBill(QueryChargeItemBillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_BILL, CONSTANT_RESOURCE, CONSTANT_CHARGEITEM);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryChargeItemBillResponse.class);
    }

    /**
     * queryCostShareBill
     * 
     * @param request 入参结构体
     * @return QueryCostShareBillResponse
     */
    public QueryCostShareBillResponse queryCostShareBill(QueryCostShareBillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_BILL, CONSTANT_SHARE, CONSTANT_BILL);
        if (request.getPageNo() != null) {
            internalRequest.addParameter("pageNo", String.valueOf(request.getPageNo()));
        }
        if (request.getPageSize() != null) {
            internalRequest.addParameter("pageSize", String.valueOf(request.getPageSize()));
        }
        if (request.getMonth() != null) {
            internalRequest.addParameter("month", request.getMonth());
        }
        if (request.getStartDay() != null) {
            internalRequest.addParameter("startDay", request.getStartDay());
        }
        if (request.getEndDay() != null) {
            internalRequest.addParameter("endDay", request.getEndDay());
        }
        if (request.getQueryAccountId() != null) {
            internalRequest.addParameter("queryAccountId", request.getQueryAccountId());
        }
        if (request.getProductType() != null) {
            internalRequest.addParameter("productType", request.getProductType());
        }
        if (request.getServiceType() != null) {
            internalRequest.addParameter("serviceType", request.getServiceType());
        }
        if (request.getShowDeductPrice() != null) {
            internalRequest.addParameter("showDeductPrice", String.valueOf(request.getShowDeductPrice()));
        }
        if (request.getShowControversial() != null) {
            internalRequest.addParameter("showControversial", String.valueOf(request.getShowControversial()));
        }
        if (request.getDisplaySystemUnit() != null) {
            internalRequest.addParameter("displaySystemUnit", request.getDisplaySystemUnit());
        }
        return invokeHttpClient(internalRequest, QueryCostShareBillResponse.class);
    }

    /**
     * queryCostSplitBill
     * 
     * @param request 入参结构体
     * @return QueryCostSplitBillResponse
     */
    public QueryCostSplitBillResponse queryCostSplitBill(QueryCostSplitBillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_BILL, CONSTANT_COST, CONSTANT_SPLIT, CONSTANT_BILL, CONSTANT_LIST);
        if (request.getPageNo() != null) {
            internalRequest.addParameter("pageNo", String.valueOf(request.getPageNo()));
        }
        if (request.getPageSize() != null) {
            internalRequest.addParameter("pageSize", String.valueOf(request.getPageSize()));
        }
        if (request.getMonth() != null) {
            internalRequest.addParameter("month", request.getMonth());
        }
        if (request.getStartDay() != null) {
            internalRequest.addParameter("startDay", request.getStartDay());
        }
        if (request.getEndDay() != null) {
            internalRequest.addParameter("endDay", request.getEndDay());
        }
        if (request.getQueryAccountId() != null) {
            internalRequest.addParameter("queryAccountId", request.getQueryAccountId());
        }
        if (request.getProductType() != null) {
            internalRequest.addParameter("productType", request.getProductType());
        }
        if (request.getServiceType() != null) {
            internalRequest.addParameter("serviceType", request.getServiceType());
        }
        if (request.getInstanceId() != null) {
            internalRequest.addParameter("instanceId", request.getInstanceId());
        }
        return invokeHttpClient(internalRequest, QueryCostSplitBillResponse.class);
    }

    /**
     * queryMonthlyProductBill
     * 
     * @param request 入参结构体
     * @return QueryMonthlyProductBillResponse
     */
    public QueryMonthlyProductBillResponse queryMonthlyProductBill(QueryMonthlyProductBillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_BILL, CONSTANT_MONTH, CONSTANT_SUMMARY);
        if (request.getBillMonth() != null) {
            internalRequest.addParameter("billMonth", request.getBillMonth());
        }
        if (request.getStartDay() != null) {
            internalRequest.addParameter("startDay", request.getStartDay());
        }
        if (request.getEndDay() != null) {
            internalRequest.addParameter("endDay", request.getEndDay());
        }
        if (request.getServiceType() != null) {
            internalRequest.addParameter("serviceType", request.getServiceType());
        }
        if (request.getProductType() != null) {
            internalRequest.addParameter("productType", request.getProductType());
        }
        if (request.getQueryAccountId() != null) {
            internalRequest.addParameter("queryAccountId", request.getQueryAccountId());
        }
        return invokeHttpClient(internalRequest, QueryMonthlyProductBillResponse.class);
    }

    /**
     * queryResourceMonthBill
     * 
     * @param request 入参结构体
     * @return QueryResourceMonthBillResponse
     */
    public QueryResourceMonthBillResponse queryResourceMonthBill(QueryResourceMonthBillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_BILL, CONSTANT_RESOURCE, CONSTANT_MONTH);
        if (request.getProductType() != null) {
            internalRequest.addParameter("productType", request.getProductType());
        }
        if (request.getMonth() != null) {
            internalRequest.addParameter("month", request.getMonth());
        }
        if (request.getBeginTime() != null) {
            internalRequest.addParameter("beginTime", request.getBeginTime());
        }
        if (request.getEndTime() != null) {
            internalRequest.addParameter("endTime", request.getEndTime());
        }
        if (request.getGranularity() != null) {
            internalRequest.addParameter("granularity", request.getGranularity());
        }
        if (request.getServiceType() != null) {
            internalRequest.addParameter("serviceType", request.getServiceType());
        }
        if (request.getInstanceId() != null) {
            internalRequest.addParameter("instanceId", request.getInstanceId());
        }
        if (request.getQueryAccountId() != null) {
            internalRequest.addParameter("queryAccountId", request.getQueryAccountId());
        }
        if (request.getShowControversial() != null) {
            internalRequest.addParameter("showControversial", String.valueOf(request.getShowControversial()));
        }
        if (request.getDisplaySystemUnit() != null) {
            internalRequest.addParameter("displaySystemUnit", request.getDisplaySystemUnit());
        }
        if (request.getPageNo() != null) {
            internalRequest.addParameter("pageNo", String.valueOf(request.getPageNo()));
        }
        if (request.getPageSize() != null) {
            internalRequest.addParameter("pageSize", String.valueOf(request.getPageSize()));
        }
        return invokeHttpClient(internalRequest, QueryResourceMonthBillResponse.class);
    }

    /**
    * Creates and initializes a new request object for the specified resource.
    *
    * @param bceRequest    The original BCE request created by the user.
    * @param httpMethod    The HTTP method to use when sending the request.
    * @param pathVariables The optional variables used in the URI path.
    * @return A new request object populated with endpoint, resource path and specific
    *         parameters to send.
    */
    protected InternalRequest createRequest(AbstractBceRequest bceRequest, HttpMethodName httpMethod, String... pathVariables) {
        return super.createRequest(bceRequest, httpMethod, createSignOptions(), pathVariables);
    }

    /**
    * 创建签名选项
    *
    * @return 配置了服务所需签名头的 SignOptions
    */
    private SignOptions createSignOptions() {
        SignOptions signOptions = new SignOptions();
        signOptions.setHeadersToSign(new HashSet<String>(Arrays.asList(HEADERS_TO_SIGN)));
        return signOptions;
    }
}
