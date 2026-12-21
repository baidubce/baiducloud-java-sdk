package com.baidubce.rabbitmq;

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

import com.baidubce.rabbitmq.models.CreateClusterRequest;
import com.baidubce.rabbitmq.models.CreateClusterResponse;
import com.baidubce.rabbitmq.models.DeleteClusterRequest;
import com.baidubce.rabbitmq.models.DeleteClusterResponse;
import com.baidubce.rabbitmq.models.GetAccessEndpointsByClusterIdRequest;
import com.baidubce.rabbitmq.models.GetAccessEndpointsByClusterIdResponse;
import com.baidubce.rabbitmq.models.GetClusterDetailRequest;
import com.baidubce.rabbitmq.models.GetClusterDetailResponse;
import com.baidubce.rabbitmq.models.GetNodesByClusterRequest;
import com.baidubce.rabbitmq.models.GetNodesByClusterResponse;
import com.baidubce.rabbitmq.models.GetOperationsDetailRequest;
import com.baidubce.rabbitmq.models.GetOperationsDetailResponse;
import com.baidubce.rabbitmq.models.QueryClusterListRequest;
import com.baidubce.rabbitmq.models.QueryClusterListResponse;
import com.baidubce.rabbitmq.models.QueryTaskDetailRequest;
import com.baidubce.rabbitmq.models.QueryTaskDetailResponse;
import com.baidubce.rabbitmq.models.QueryTaskListRequest;
import com.baidubce.rabbitmq.models.QueryTaskListResponse;
import com.baidubce.rabbitmq.models.StartClusterRequest;
import com.baidubce.rabbitmq.models.StartClusterResponse;
import com.baidubce.rabbitmq.models.StopClusterRequest;
import com.baidubce.rabbitmq.models.StopClusterResponse;
import com.baidubce.rabbitmq.models.SwitchEipRequest;
import com.baidubce.rabbitmq.models.SwitchEipResponse;
import com.baidubce.rabbitmq.models.UpdateBrokerCountRequest;
import com.baidubce.rabbitmq.models.UpdateBrokerCountResponse;
import com.baidubce.rabbitmq.models.UpdateBrokerNodeTypeRequest;
import com.baidubce.rabbitmq.models.UpdateBrokerNodeTypeResponse;
import com.baidubce.rabbitmq.models.UpdateSecurityGroupsRequest;
import com.baidubce.rabbitmq.models.UpdateSecurityGroupsResponse;
import com.baidubce.rabbitmq.models.UpdatebrokerDiskCapacityRequest;
import com.baidubce.rabbitmq.models.UpdatebrokerDiskCapacityResponse;

public class RabbitmqClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String VERSION_V2 = "v2";
    private static final String CONSTANT_CLUSTERS = "clusters";
    private static final String CONSTANT_EXPAND_BROKER_DISK_CAPACITY = "expand-broker-disk-capacity";
    private static final String CONSTANT_ACCESS_ENDPOINTS = "access-endpoints";
    private static final String CONSTANT_SECURITY_GROUPS = "security-groups";
    private static final String CONSTANT_ACTIONS = "actions";
    private static final String CONSTANT_START = "start";
    private static final String CONSTANT_INCREASE_BROKER_COUNT = "increase-broker-count";
    private static final String CONSTANT_EIPS = "eips";
    private static final String CONSTANT_SWITCH = "switch";
    private static final String CONSTANT_UPDATE_BROKER_NODE_TYPE = "update-broker-node-type";
    private static final String CONSTANT_OPERATIONS = "operations";
    private static final String CONSTANT_STOP = "stop";
    private static final String CONSTANT_NODES = "nodes";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public RabbitmqClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public RabbitmqClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * createCluster
     * 
     * @param request 入参结构体
     * @return CreateClusterResponse
     */
    public CreateClusterResponse createCluster(CreateClusterRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V2, CONSTANT_CLUSTERS);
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
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId());
        return invokeHttpClient(internalRequest, DeleteClusterResponse.class);
    }

    /**
     * getAccessEndpointsByClusterId
     * 
     * @param request 入参结构体
     * @return GetAccessEndpointsByClusterIdResponse
     */
    public GetAccessEndpointsByClusterIdResponse getAccessEndpointsByClusterId(GetAccessEndpointsByClusterIdRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_ACCESS_ENDPOINTS);
        return invokeHttpClient(internalRequest, GetAccessEndpointsByClusterIdResponse.class);
    }

    /**
     * getClusterDetail
     * 
     * @param request 入参结构体
     * @return GetClusterDetailResponse
     */
    public GetClusterDetailResponse getClusterDetail(GetClusterDetailRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId());
        return invokeHttpClient(internalRequest, GetClusterDetailResponse.class);
    }

    /**
     * getNodesByCluster
     * 
     * @param request 入参结构体
     * @return GetNodesByClusterResponse
     */
    public GetNodesByClusterResponse getNodesByCluster(GetNodesByClusterRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_NODES);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        if (request.getState() != null) {
            internalRequest.addParameter("state", request.getState());
        }
        return invokeHttpClient(internalRequest, GetNodesByClusterResponse.class);
    }

    /**
     * getOperationsDetail
     * 
     * @param request 入参结构体
     * @return GetOperationsDetailResponse
     */
    public GetOperationsDetailResponse getOperationsDetail(GetOperationsDetailRequest request) {
        InternalRequest internalRequest =
                this.createRequest(
                        request,
                        HttpMethodName.GET,
                        VERSION_V2,
                        CONSTANT_CLUSTERS,
                        request.getClusterId(),
                        CONSTANT_ACTIONS,
                        request.getActionId(),
                        CONSTANT_OPERATIONS,
                        request.getOperationId());
        return invokeHttpClient(internalRequest, GetOperationsDetailResponse.class);
    }

    /**
     * queryClusterList
     * 
     * @param request 入参结构体
     * @return QueryClusterListResponse
     */
    public QueryClusterListResponse queryClusterList(QueryClusterListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V2, CONSTANT_CLUSTERS);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        if (request.getClusterName() != null) {
            internalRequest.addParameter("clusterName", request.getClusterName());
        }
        if (request.getState() != null) {
            internalRequest.addParameter("state", request.getState());
        }
        if (request.getMode() != null) {
            internalRequest.addParameter("mode", request.getMode());
        }
        if (request.getRabbitmqVersion() != null) {
            internalRequest.addParameter("rabbitmqVersion", request.getRabbitmqVersion());
        }
        if (request.getPayment() != null) {
            internalRequest.addParameter("payment", request.getPayment());
        }
        if (request.getTagKey() != null) {
            internalRequest.addParameter("tagKey", request.getTagKey());
        }
        if (request.getTagValue() != null) {
            internalRequest.addParameter("tagValue", request.getTagValue());
        }
        return invokeHttpClient(internalRequest, QueryClusterListResponse.class);
    }

    /**
     * queryTaskDetail
     * 
     * @param request 入参结构体
     * @return QueryTaskDetailResponse
     */
    public QueryTaskDetailResponse queryTaskDetail(QueryTaskDetailRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_ACTIONS, request.getActionId());
        return invokeHttpClient(internalRequest, QueryTaskDetailResponse.class);
    }

    /**
     * queryTaskList
     * 
     * @param request 入参结构体
     * @return QueryTaskListResponse
     */
    public QueryTaskListResponse queryTaskList(QueryTaskListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_ACTIONS);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        if (request.getName() != null) {
            internalRequest.addParameter("name", request.getName());
        }
        return invokeHttpClient(internalRequest, QueryTaskListResponse.class);
    }

    /**
     * startCluster
     * 
     * @param request 入参结构体
     * @return StartClusterResponse
     */
    public StartClusterResponse startCluster(StartClusterRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_START);
        return invokeHttpClient(internalRequest, StartClusterResponse.class);
    }

    /**
     * stopCluster
     * 
     * @param request 入参结构体
     * @return StopClusterResponse
     */
    public StopClusterResponse stopCluster(StopClusterRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_STOP);
        return invokeHttpClient(internalRequest, StopClusterResponse.class);
    }

    /**
     * switchEip
     * 
     * @param request 入参结构体
     * @return SwitchEipResponse
     */
    public SwitchEipResponse switchEip(SwitchEipRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_EIPS, CONSTANT_SWITCH);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, SwitchEipResponse.class);
    }

    /**
     * updateBrokerCount
     * 
     * @param request 入参结构体
     * @return UpdateBrokerCountResponse
     */
    public UpdateBrokerCountResponse updateBrokerCount(UpdateBrokerCountRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_INCREASE_BROKER_COUNT);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateBrokerCountResponse.class);
    }

    /**
     * updateBrokerNodeType
     * 
     * @param request 入参结构体
     * @return UpdateBrokerNodeTypeResponse
     */
    public UpdateBrokerNodeTypeResponse updateBrokerNodeType(UpdateBrokerNodeTypeRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_UPDATE_BROKER_NODE_TYPE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateBrokerNodeTypeResponse.class);
    }

    /**
     * updateSecurityGroups
     * 
     * @param request 入参结构体
     * @return UpdateSecurityGroupsResponse
     */
    public UpdateSecurityGroupsResponse updateSecurityGroups(UpdateSecurityGroupsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_SECURITY_GROUPS);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateSecurityGroupsResponse.class);
    }

    /**
     * updatebrokerDiskCapacity
     * 
     * @param request 入参结构体
     * @return UpdatebrokerDiskCapacityResponse
     */
    public UpdatebrokerDiskCapacityResponse updatebrokerDiskCapacity(UpdatebrokerDiskCapacityRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V2, CONSTANT_CLUSTERS, request.getClusterId(), CONSTANT_EXPAND_BROKER_DISK_CAPACITY);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdatebrokerDiskCapacityResponse.class);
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
