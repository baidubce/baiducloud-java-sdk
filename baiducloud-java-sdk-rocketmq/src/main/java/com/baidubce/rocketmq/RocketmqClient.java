package com.baidubce.rocketmq;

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

import com.baidubce.rocketmq.models.CreateClusterRequest;
import com.baidubce.rocketmq.models.CreateClusterResponse;
import com.baidubce.rocketmq.models.DeleteClusterRequest;
import com.baidubce.rocketmq.models.DeleteClusterResponse;
import com.baidubce.rocketmq.models.QueryClusterListRequest;
import com.baidubce.rocketmq.models.QueryClusterListResponse;

public class RocketmqClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String VERSION_V1 = "v1";
    private static final String CONSTANT_CLUSTERS = "clusters";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public RocketmqClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public RocketmqClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * createCluster
     * 
     * @param request 入参结构体
     * @return CreateClusterResponse
     */
    public CreateClusterResponse createCluster(CreateClusterRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_CLUSTERS);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateClusterResponse.class);
    }

    /**
     * deleteCluster
     * 
     * @param request 入参结构体
     * @return DeleteClusterResponse
     */
    public DeleteClusterResponse deleteCluster(DeleteClusterRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_CLUSTERS, request.getClusterId());
        return invokeHttpClient(internalRequest, DeleteClusterResponse.class);
    }

    /**
     * queryClusterList
     * 
     * @param request 入参结构体
     * @return QueryClusterListResponse
     */
    public QueryClusterListResponse queryClusterList(QueryClusterListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_CLUSTERS);
        if (request.getPayment() != null) {
            internalRequest.addParameter("payment", request.getPayment());
        }
        if (request.getState() != null) {
            internalRequest.addParameter("state", request.getState());
        }
        if (request.getClusterName() != null) {
            internalRequest.addParameter("clusterName", request.getClusterName());
        }
        if (request.getRocketmqVersion() != null) {
            internalRequest.addParameter("rocketmqVersion", request.getRocketmqVersion());
        }
        if (request.getArch() != null) {
            internalRequest.addParameter("arch", request.getArch());
        }
        if (request.getTagKey() != null) {
            internalRequest.addParameter("tagKey", request.getTagKey());
        }
        if (request.getTagValue() != null) {
            internalRequest.addParameter("tagValue", request.getTagValue());
        }
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", request.getMaxKeys());
        }
        return invokeHttpClient(internalRequest, QueryClusterListResponse.class);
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
