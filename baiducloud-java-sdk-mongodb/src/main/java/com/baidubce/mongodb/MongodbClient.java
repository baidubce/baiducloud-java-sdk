package com.baidubce.mongodb;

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
import com.baidubce.common.BaseBceRequest;
import com.baidubce.common.BaseBceResponse;

import com.baidubce.mongodb.models.AddReadOnlyNodesToReplicaSetInstancesRequest;
import com.baidubce.mongodb.models.AddReadOnlyNodesToReplicaSetInstancesResponse;
import com.baidubce.mongodb.models.AddShardSetInstanceComponentRequest;
import com.baidubce.mongodb.models.AddShardSetInstanceComponentResponse;
import com.baidubce.mongodb.models.ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest;
import com.baidubce.mongodb.models.ApplyParameterTemplatesToInstancesRequest;
import com.baidubce.mongodb.models.BillingServiceSuspensionRequest;
import com.baidubce.mongodb.models.BindUnbindTagsRequest;
import com.baidubce.mongodb.models.ChangeAccountPasswordRequest;
import com.baidubce.mongodb.models.ChangeBackupNotesRequest;
import com.baidubce.mongodb.models.ChangeBackupStrategyRequest;
import com.baidubce.mongodb.models.ChangeInstanceNameRequest;
import com.baidubce.mongodb.models.ChangeShardInstanceConfigurationRequest;
import com.baidubce.mongodb.models.ChangeTheInstanceComponentNameOfTheShardSetRequest;
import com.baidubce.mongodb.models.ChangeTheInstanceConfigurationOfTheReplicaSetRequest;
import com.baidubce.mongodb.models.CheckTheWhitelistRequest;
import com.baidubce.mongodb.models.CheckTheWhitelistResponse;
import com.baidubce.mongodb.models.CreateAReplicaSetInstanceRequest;
import com.baidubce.mongodb.models.CreateAReplicaSetInstanceResponse;
import com.baidubce.mongodb.models.CreateBackupRequest;
import com.baidubce.mongodb.models.CreateBackupResponse;
import com.baidubce.mongodb.models.CreateCustomParameterTemplateRequest;
import com.baidubce.mongodb.models.CreateShardSetInstanceRequest;
import com.baidubce.mongodb.models.CreateShardSetInstanceResponse;
import com.baidubce.mongodb.models.CreateUserDatabaseRequest;
import com.baidubce.mongodb.models.CreateUserRequest;
import com.baidubce.mongodb.models.CreateWhitelistGroupingRequest;
import com.baidubce.mongodb.models.CreateWhitelistGroupingResponse;
import com.baidubce.mongodb.models.DeleteBackupRequest;
import com.baidubce.mongodb.models.DeleteCustomParameterTemplateRequest;
import com.baidubce.mongodb.models.DeleteUserDatabaseRequest;
import com.baidubce.mongodb.models.DeleteUserRequest;
import com.baidubce.mongodb.models.DeleteWhitelistGroupingRequest;
import com.baidubce.mongodb.models.DeleteWhitelistGroupingResponse;
import com.baidubce.mongodb.models.EnableAuditLogServiceRequest;
import com.baidubce.mongodb.models.GetReadOnlyNodeListRequest;
import com.baidubce.mongodb.models.GetReadOnlyNodeListResponse;
import com.baidubce.mongodb.models.MasterSlaveSwitchingOfReplicaSetInstancesRequest;
import com.baidubce.mongodb.models.MasterSlaveSwitchingOfShardInstanceComponentsRequest;
import com.baidubce.mongodb.models.MigrationOfAvailabilityZoneRequest;
import com.baidubce.mongodb.models.MinorVersionUpgradeRequest;
import com.baidubce.mongodb.models.MinorVersionUpgradeResponse;
import com.baidubce.mongodb.models.ModifySecurityGroupBindOrUnbindRequest;
import com.baidubce.mongodb.models.ObtainRecoverableTimeIntervalsRequest;
import com.baidubce.mongodb.models.ObtainRecoverableTimeIntervalsResponse;
import com.baidubce.mongodb.models.OpenOperationLogRequest;
import com.baidubce.mongodb.models.PutASingleInstanceIntoTheRecycleBinRequest;
import com.baidubce.mongodb.models.PutMultipleInstancesIntoTheRecycleBinRequest;
import com.baidubce.mongodb.models.QueryAuditLogRecordsRequest;
import com.baidubce.mongodb.models.QueryAuditLogRecordsResponse;
import com.baidubce.mongodb.models.QueryBackupDetailsRequest;
import com.baidubce.mongodb.models.QueryBackupDetailsResponse;
import com.baidubce.mongodb.models.QueryBackupListRequest;
import com.baidubce.mongodb.models.QueryBackupListResponse;
import com.baidubce.mongodb.models.QueryBackupStrategyRequest;
import com.baidubce.mongodb.models.QueryBackupStrategyResponse;
import com.baidubce.mongodb.models.QueryErrorLogsRequest;
import com.baidubce.mongodb.models.QueryErrorLogsResponse;
import com.baidubce.mongodb.models.QueryInstanceDetailsRequest;
import com.baidubce.mongodb.models.QueryInstanceDetailsResponse;
import com.baidubce.mongodb.models.QueryInstanceListRequest;
import com.baidubce.mongodb.models.QueryInstanceListResponse;
import com.baidubce.mongodb.models.QueryParameterTemplateApplicationRecordsRequest;
import com.baidubce.mongodb.models.QueryParameterTemplateApplicationRecordsResponse;
import com.baidubce.mongodb.models.QueryParameterTemplateDetailsRequest;
import com.baidubce.mongodb.models.QueryParameterTemplateDetailsResponse;
import com.baidubce.mongodb.models.QueryParameterTemplateListRequest;
import com.baidubce.mongodb.models.QueryParameterTemplateListResponse;
import com.baidubce.mongodb.models.QueryRegionResponse;
import com.baidubce.mongodb.models.QueryTheListOfRunningLogsRequest;
import com.baidubce.mongodb.models.QueryTheListOfRunningLogsResponse;
import com.baidubce.mongodb.models.QueryTheSecurityGroupListInTheWhitelistRequest;
import com.baidubce.mongodb.models.QueryTheSecurityGroupListInTheWhitelistResponse;
import com.baidubce.mongodb.models.QueryTheWhitelistGroupingListRequest;
import com.baidubce.mongodb.models.QueryTheWhitelistGroupingListResponse;
import com.baidubce.mongodb.models.RemoveFromRecycleBinRequest;
import com.baidubce.mongodb.models.RemoveFromWhitelistRequest;
import com.baidubce.mongodb.models.RestartASingleInstanceRequest;
import com.baidubce.mongodb.models.RestartMultipleInstancesRequest;
import com.baidubce.mongodb.models.RestartTheShardInstanceComponentRequest;
import com.baidubce.mongodb.models.RestoreFromRecycleBinRequest;
import com.baidubce.mongodb.models.RestoreTheDatabaseTableToANewInstanceRequest;
import com.baidubce.mongodb.models.ShutDownTheAuditLogServiceRequest;
import com.baidubce.mongodb.models.StartServiceAfterBillingShutdownRequest;
import com.baidubce.mongodb.models.UpdateCustomParameterTemplateRequest;
import com.baidubce.mongodb.models.UpdateTagBindingRelationshipRequest;
import com.baidubce.mongodb.models.UpdateUserPermissionsRequest;
import com.baidubce.mongodb.models.UpdateWhitelistGroupingRequest;
import com.baidubce.mongodb.models.UpdateWhitelistGroupingResponse;
import com.baidubce.mongodb.models.ViewUserDatabaseListRequest;
import com.baidubce.mongodb.models.ViewUserDatabaseListResponse;
import com.baidubce.mongodb.models.ViewUserListRequest;
import com.baidubce.mongodb.models.ViewUserListResponse;
import com.baidubce.mongodb.models.WhitelistAdditionRequest;

public class MongodbClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String VERSION_V1 = "v1";
    private static final String CONSTANT_INSTANCE = "instance";
    private static final String CONSTANT_NODE = "node";
    private static final String CONSTANT_V1 = "v1";
    private static final String CONSTANT_BACKUP = "backup";
    private static final String CONSTANT_QUERY_ERROR_LOG_RECORDS = "queryErrorLogRecords";
    private static final String CONSTANT_FLAVOR = "flavor";
    private static final String CONSTANT_AVAILABLE_REGION_LIST = "availableRegionList";
    private static final String CONSTANT_BACKUP_POLICY = "backupPolicy";
    private static final String CONSTANT_PARAMETER_TEMPLATE = "parameterTemplate";
    private static final String CONSTANT_ORIGINAL_INSTANCE_ID = "m-OTNFIS";
    private static final String CONSTANT_LIST_SECURITY_GROUPS_IN_WHITELIST = "listSecurityGroupsInWhitelist";
    private static final String CONSTANT_AUDIT_LOGS = "auditLogs";
    private static final String CONSTANT_TAGS = "tags";
    private static final String CONSTANT_API = "api";
    private static final String CONSTANT_MONGO = "mongo";
    private static final String CONSTANT_SECURITY_IP_GROUP = "securityIpGroup";
    private static final String CONSTANT_RECOVER = "recover";
    private static final String CONSTANT_APPLY_RECORD = "applyRecord";
    private static final String CONSTANT_DELETE_PERMANENT = "deletePermanent";
    private static final String CONSTANT_ALLOCATE_NODE_PRIVATE_ACCESS = "allocateNodePrivateAccess";
    private static final String CONSTANT_GET_READONLY_NODES = "getReadonlyNodes";
    private static final String CONSTANT_LIST = "list";
    private static final String CONSTANT_LOG = "log";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public MongodbClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public MongodbClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * addReadOnlyNodesToReplicaSetInstances
     * 
     * @param request 入参结构体
     * @return AddReadOnlyNodesToReplicaSetInstancesResponse
     */
    public AddReadOnlyNodesToReplicaSetInstancesResponse addReadOnlyNodesToReplicaSetInstances(AddReadOnlyNodesToReplicaSetInstancesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("resize", null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, AddReadOnlyNodesToReplicaSetInstancesResponse.class);
    }

    /**
     * addShardSetInstanceComponent
     * 
     * @param request 入参结构体
     * @return AddShardSetInstanceComponentResponse
     */
    public AddShardSetInstanceComponentResponse addShardSetInstanceComponent(AddShardSetInstanceComponentRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_NODE);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, AddShardSetInstanceComponentResponse.class);
    }

    /**
     * applyForInternalNetworkAccessToShardAndConfigServerComponents
     * 
     * @param request 入参结构体
     */
    public void applyForInternalNetworkAccessToShardAndConfigServerComponents(ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_INSTANCE, request.getInstanceId(), CONSTANT_ALLOCATE_NODE_PRIVATE_ACCESS);
        internalRequest.addParameter("allocateNodePrivateAccess", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * applyParameterTemplatesToInstances
     * 
     * @param request 入参结构体
     */
    public void applyParameterTemplatesToInstances(ApplyParameterTemplatesToInstancesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("applyParameterTemplate", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * billingServiceSuspension
     * 
     * @param request 入参结构体
     */
    public void billingServiceSuspension(BillingServiceSuspensionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, request.getVersion(), CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("stopService", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * bindUnbindTags
     * 
     * @param request 入参结构体
     */
    public void bindUnbindTags(BindUnbindTagsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_TAGS);
        if (request.getAction() != null) {
            internalRequest.addParameter("action", request.getAction());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * changeAccountPassword
     * 
     * @param request 入参结构体
     */
    public void changeAccountPassword(ChangeAccountPasswordRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("resetPassword", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * changeBackupNotes
     * 
     * @param request 入参结构体
     */
    public void changeBackupNotes(ChangeBackupNotesRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_BACKUP, request.getBackupId());
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * changeBackupStrategy
     * 
     * @param request 入参结构体
     */
    public void changeBackupStrategy(ChangeBackupStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_BACKUP_POLICY);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * changeInstanceName
     * 
     * @param request 入参结构体
     */
    public void changeInstanceName(ChangeInstanceNameRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("modifyName", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * changeShardInstanceConfiguration
     * 
     * @param request 入参结构体
     */
    public void changeShardInstanceConfiguration(ChangeShardInstanceConfigurationRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_NODE, request.getNodeId());
        internalRequest.addParameter("resize", null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * changeTheInstanceComponentNameOfTheShardSet
     * 
     * @param request 入参结构体
     */
    public void changeTheInstanceComponentNameOfTheShardSet(ChangeTheInstanceComponentNameOfTheShardSetRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_NODE, request.getNodeId());
        internalRequest.addParameter("modifyName", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * changeTheInstanceConfigurationOfTheReplicaSet
     * 
     * @param request 入参结构体
     */
    public void changeTheInstanceConfigurationOfTheReplicaSet(ChangeTheInstanceConfigurationOfTheReplicaSetRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("resize", null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * checkTheWhitelist
     * 
     * @param request 入参结构体
     * @return CheckTheWhitelistResponse
     */
    public CheckTheWhitelistResponse checkTheWhitelist(CheckTheWhitelistRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("describeSecurityIps", null);
        return invokeHttpClient(internalRequest, CheckTheWhitelistResponse.class);
    }

    /**
     * createAReplicaSetInstance
     * 
     * @param request 入参结构体
     * @return CreateAReplicaSetInstanceResponse
     */
    public CreateAReplicaSetInstanceResponse createAReplicaSetInstance(CreateAReplicaSetInstanceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateAReplicaSetInstanceResponse.class);
    }

    /**
     * createBackup
     * 
     * @param request 入参结构体
     * @return CreateBackupResponse
     */
    public CreateBackupResponse createBackup(CreateBackupRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_BACKUP);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateBackupResponse.class);
    }

    /**
     * createCustomParameterTemplate
     * 
     * @param request 入参结构体
     */
    public void createCustomParameterTemplate(CreateCustomParameterTemplateRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_PARAMETER_TEMPLATE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * createShardSetInstance
     * 
     * @param request 入参结构体
     * @return CreateShardSetInstanceResponse
     */
    public CreateShardSetInstanceResponse createShardSetInstance(CreateShardSetInstanceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateShardSetInstanceResponse.class);
    }

    /**
     * createUser
     * 
     * @param request 入参结构体
     */
    public void createUser(CreateUserRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("createUser", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * createUserDatabase
     * 
     * @param request 入参结构体
     */
    public void createUserDatabase(CreateUserDatabaseRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("createDatabase", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * createWhitelistGrouping
     * 
     * @param request 入参结构体
     * @return CreateWhitelistGroupingResponse
     */
    public CreateWhitelistGroupingResponse createWhitelistGrouping(CreateWhitelistGroupingRequest request) {
        InternalRequest internalRequest =
                this.createRequest(
                        request,
                        HttpMethodName.POST,
                        CONSTANT_V1,
                        CONSTANT_API,
                        CONSTANT_MONGO,
                        CONSTANT_INSTANCE,
                        request.getInstanceId(),
                        CONSTANT_SECURITY_IP_GROUP);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateWhitelistGroupingResponse.class);
    }

    /**
     * deleteBackup
     * 
     * @param request 入参结构体
     */
    public void deleteBackup(DeleteBackupRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_BACKUP, request.getBackupId());
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteCustomParameterTemplate
     * 
     * @param request 入参结构体
     */
    public void deleteCustomParameterTemplate(DeleteCustomParameterTemplateRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_PARAMETER_TEMPLATE, request.getTemplateId());
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteUser
     * 
     * @param request 入参结构体
     */
    public void deleteUser(DeleteUserRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("dropUser", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteUserDatabase
     * 
     * @param request 入参结构体
     */
    public void deleteUserDatabase(DeleteUserDatabaseRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("dropDatabase", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteWhitelistGrouping
     * 
     * @param request 入参结构体
     * @return DeleteWhitelistGroupingResponse
     */
    public DeleteWhitelistGroupingResponse deleteWhitelistGrouping(DeleteWhitelistGroupingRequest request) {
        InternalRequest internalRequest =
                this.createRequest(
                        request,
                        HttpMethodName.DELETE,
                        CONSTANT_V1,
                        CONSTANT_API,
                        CONSTANT_MONGO,
                        CONSTANT_INSTANCE,
                        request.getInstanceId(),
                        CONSTANT_SECURITY_IP_GROUP,
                        request.getUuid());
        return invokeHttpClient(internalRequest, DeleteWhitelistGroupingResponse.class);
    }

    /**
     * enableAuditLogService
     * 
     * @param request 入参结构体
     */
    public void enableAuditLogService(EnableAuditLogServiceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("startLogging", null);
        if (request.getType() != null) {
            internalRequest.addParameter("type", request.getType());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * getReadOnlyNodeList
     * 
     * @param request 入参结构体
     * @return GetReadOnlyNodeListResponse
     */
    public GetReadOnlyNodeListResponse getReadOnlyNodeList(GetReadOnlyNodeListRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, request.getVersion(), CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_GET_READONLY_NODES);
        return invokeHttpClient(internalRequest, GetReadOnlyNodeListResponse.class);
    }

    /**
     * masterSlaveSwitchingOfReplicaSetInstances
     * 
     * @param request 入参结构体
     */
    public void masterSlaveSwitchingOfReplicaSetInstances(MasterSlaveSwitchingOfReplicaSetInstancesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("switchHA", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * masterSlaveSwitchingOfShardInstanceComponents
     * 
     * @param request 入参结构体
     */
    public void masterSlaveSwitchingOfShardInstanceComponents(MasterSlaveSwitchingOfShardInstanceComponentsRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_NODE, request.getNodeId());
        internalRequest.addParameter("switchHA", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * migrationOfAvailabilityZone
     * 
     * @param request 入参结构体
     */
    public void migrationOfAvailabilityZone(MigrationOfAvailabilityZoneRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("migrateAzone", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * minorVersionUpgrade
     * 
     * @param request 入参结构体
     * @return MinorVersionUpgradeResponse
     */
    public MinorVersionUpgradeResponse minorVersionUpgrade(MinorVersionUpgradeRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("upgradeMinorEngineVersion", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, MinorVersionUpgradeResponse.class);
    }

    /**
     * modifySecurityGroupBindOrUnbind
     * 
     * @param request 入参结构体
     */
    public void modifySecurityGroupBindOrUnbind(ModifySecurityGroupBindOrUnbindRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("modifySecurityGroup", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * obtainRecoverableTimeIntervals
     * 
     * @param request 入参结构体
     * @return ObtainRecoverableTimeIntervalsResponse
     */
    public ObtainRecoverableTimeIntervalsResponse obtainRecoverableTimeIntervals(ObtainRecoverableTimeIntervalsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("getRecovableTimeRange", null);
        return invokeHttpClient(internalRequest, ObtainRecoverableTimeIntervalsResponse.class);
    }

    /**
     * openOperationLog
     * 
     * @param request 入参结构体
     */
    public void openOperationLog(OpenOperationLogRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("startLogging", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * putASingleInstanceIntoTheRecycleBin
     * 
     * @param request 入参结构体
     */
    public void putASingleInstanceIntoTheRecycleBin(PutASingleInstanceIntoTheRecycleBinRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * putMultipleInstancesIntoTheRecycleBin
     * 
     * @param request 入参结构体
     */
    public void putMultipleInstancesIntoTheRecycleBin(PutMultipleInstancesIntoTheRecycleBinRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_INSTANCE);
        if (request.getDbInstanceIds() != null) {
            internalRequest.addParameter("dbInstanceIds", request.getDbInstanceIds());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * queryAuditLogRecords
     * 
     * @param request 入参结构体
     * @return QueryAuditLogRecordsResponse
     */
    public QueryAuditLogRecordsResponse queryAuditLogRecords(QueryAuditLogRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId(), CONSTANT_AUDIT_LOGS);
        if (request.getStartTime() != null) {
            internalRequest.addParameter("startTime", request.getStartTime());
        }
        if (request.getEndTime() != null) {
            internalRequest.addParameter("endTime", request.getEndTime());
        }
        if (request.getLimit() != null) {
            internalRequest.addParameter("limit", request.getLimit());
        }
        if (request.getOpType() != null) {
            internalRequest.addParameter("opType", request.getOpType());
        }
        if (request.getDatabase() != null) {
            internalRequest.addParameter("database", request.getDatabase());
        }
        if (request.getCollection() != null) {
            internalRequest.addParameter("collection", request.getCollection());
        }
        if (request.getUser() != null) {
            internalRequest.addParameter("user", request.getUser());
        }
        if (request.getRemoteIp() != null) {
            internalRequest.addParameter("remoteIp", request.getRemoteIp());
        }
        return invokeHttpClient(internalRequest, QueryAuditLogRecordsResponse.class);
    }

    /**
     * queryBackupDetails
     * 
     * @param request 入参结构体
     * @return QueryBackupDetailsResponse
     */
    public QueryBackupDetailsResponse queryBackupDetails(QueryBackupDetailsRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_BACKUP, request.getBackupId());
        return invokeHttpClient(internalRequest, QueryBackupDetailsResponse.class);
    }

    /**
     * queryBackupList
     * 
     * @param request 入参结构体
     * @return QueryBackupListResponse
     */
    public QueryBackupListResponse queryBackupList(QueryBackupListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_BACKUP);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        return invokeHttpClient(internalRequest, QueryBackupListResponse.class);
    }

    /**
     * queryBackupStrategy
     * 
     * @param request 入参结构体
     * @return QueryBackupStrategyResponse
     */
    public QueryBackupStrategyResponse queryBackupStrategy(QueryBackupStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_BACKUP_POLICY);
        return invokeHttpClient(internalRequest, QueryBackupStrategyResponse.class);
    }

    /**
     * queryErrorLogs
     * 
     * @param request 入参结构体
     * @return QueryErrorLogsResponse
     */
    public QueryErrorLogsResponse queryErrorLogs(QueryErrorLogsRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_INSTANCE, request.getInstanceId(), CONSTANT_QUERY_ERROR_LOG_RECORDS);
        internalRequest.addParameter("queryErrorLogRecords", null);
        if (request.getQueryErrorLogRecords() != null) {
            internalRequest.addParameter("queryErrorLogRecords", request.getQueryErrorLogRecords());
        }
        if (request.getMemberId() != null) {
            internalRequest.addParameter("memberId", request.getMemberId());
        }
        if (request.getStartTime() != null) {
            internalRequest.addParameter("startTime", request.getStartTime());
        }
        if (request.getEndTime() != null) {
            internalRequest.addParameter("endTime", request.getEndTime());
        }
        if (request.getLimit() != null) {
            internalRequest.addParameter("limit", String.valueOf(request.getLimit()));
        }
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        return invokeHttpClient(internalRequest, QueryErrorLogsResponse.class);
    }

    /**
     * queryInstanceDetails
     * 
     * @param request 入参结构体
     * @return QueryInstanceDetailsResponse
     */
    public QueryInstanceDetailsResponse queryInstanceDetails(QueryInstanceDetailsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        return invokeHttpClient(internalRequest, QueryInstanceDetailsResponse.class);
    }

    /**
     * queryInstanceList
     * 
     * @param request 入参结构体
     * @return QueryInstanceListResponse
     */
    public QueryInstanceListResponse queryInstanceList(QueryInstanceListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        if (request.getEngineVersion() != null) {
            internalRequest.addParameter("engineVersion", request.getEngineVersion());
        }
        if (request.getStorageEngine() != null) {
            internalRequest.addParameter("storageEngine", request.getStorageEngine());
        }
        if (request.getDbInstanceType() != null) {
            internalRequest.addParameter("dbInstanceType", request.getDbInstanceType());
        }
        if (request.getIp() != null) {
            internalRequest.addParameter("ip", request.getIp());
        }
        return invokeHttpClient(internalRequest, QueryInstanceListResponse.class);
    }

    /**
     * queryParameterTemplateApplicationRecords
     * 
     * @param request 入参结构体
     * @return QueryParameterTemplateApplicationRecordsResponse
     */
    public QueryParameterTemplateApplicationRecordsResponse queryParameterTemplateApplicationRecords(QueryParameterTemplateApplicationRecordsRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_PARAMETER_TEMPLATE, request.getTemplateId(), CONSTANT_APPLY_RECORD);
        if (request.getPageNo() != null) {
            internalRequest.addParameter("pageNo", String.valueOf(request.getPageNo()));
        }
        if (request.getPageSize() != null) {
            internalRequest.addParameter("pageSize", String.valueOf(request.getPageSize()));
        }
        return invokeHttpClient(internalRequest, QueryParameterTemplateApplicationRecordsResponse.class);
    }

    /**
     * queryParameterTemplateDetails
     * 
     * @param request 入参结构体
     * @return QueryParameterTemplateDetailsResponse
     */
    public QueryParameterTemplateDetailsResponse queryParameterTemplateDetails(QueryParameterTemplateDetailsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_PARAMETER_TEMPLATE, request.getTemplateId());
        return invokeHttpClient(internalRequest, QueryParameterTemplateDetailsResponse.class);
    }

    /**
     * queryParameterTemplateList
     * 
     * @param request 入参结构体
     * @return QueryParameterTemplateListResponse
     */
    public QueryParameterTemplateListResponse queryParameterTemplateList(QueryParameterTemplateListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_PARAMETER_TEMPLATE, CONSTANT_LIST);
        if (request.getType() != null) {
            internalRequest.addParameter("type", request.getType());
        }
        if (request.getClusterType() != null) {
            internalRequest.addParameter("clusterType", request.getClusterType());
        }
        if (request.getEngineVersion() != null) {
            internalRequest.addParameter("engineVersion", request.getEngineVersion());
        }
        return invokeHttpClient(internalRequest, QueryParameterTemplateListResponse.class);
    }

    /**
     * queryRegion
     * 
     * @return QueryRegionResponse
     */
    public QueryRegionResponse queryRegion() {
        InternalRequest internalRequest =
                this.createRequest(new BaseBceRequest(), HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_FLAVOR, CONSTANT_AVAILABLE_REGION_LIST);
        return invokeHttpClient(internalRequest, QueryRegionResponse.class);
    }

    /**
     * queryTheListOfRunningLogs
     * 
     * @param request 入参结构体
     * @return QueryTheListOfRunningLogsResponse
     */
    public QueryTheListOfRunningLogsResponse queryTheListOfRunningLogs(QueryTheListOfRunningLogsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_LOG);
        internalRequest.addParameter("listLogFiles", null);
        return invokeHttpClient(internalRequest, QueryTheListOfRunningLogsResponse.class);
    }

    /**
     * queryTheSecurityGroupListInTheWhitelist
     * 
     * @param request 入参结构体
     * @return QueryTheSecurityGroupListInTheWhitelistResponse
     */
    public QueryTheSecurityGroupListInTheWhitelistResponse queryTheSecurityGroupListInTheWhitelist(QueryTheSecurityGroupListInTheWhitelistRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_INSTANCE, request.getInstanceId(), CONSTANT_LIST_SECURITY_GROUPS_IN_WHITELIST);
        internalRequest.addParameter("listSecurityGroupsInWhitelist", null);
        if (request.getListSecurityGroupsInWhitelist() != null) {
            internalRequest.addParameter("listSecurityGroupsInWhitelist", request.getListSecurityGroupsInWhitelist());
        }
        return invokeHttpClient(internalRequest, QueryTheSecurityGroupListInTheWhitelistResponse.class);
    }

    /**
     * queryTheWhitelistGroupingList
     * 
     * @param request 入参结构体
     * @return QueryTheWhitelistGroupingListResponse
     */
    public QueryTheWhitelistGroupingListResponse queryTheWhitelistGroupingList(QueryTheWhitelistGroupingListRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_API, CONSTANT_MONGO, CONSTANT_INSTANCE, request.getInstanceId(), CONSTANT_SECURITY_IP_GROUP);
        return invokeHttpClient(internalRequest, QueryTheWhitelistGroupingListResponse.class);
    }

    /**
     * removeFromRecycleBin
     * 
     * @param request 入参结构体
     */
    public void removeFromRecycleBin(RemoveFromRecycleBinRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_DELETE_PERMANENT);
        if (request.getDbInstanceIds() != null) {
            internalRequest.addParameter("dbInstanceIds", request.getDbInstanceIds());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * removeFromWhitelist
     * 
     * @param request 入参结构体
     */
    public void removeFromWhitelist(RemoveFromWhitelistRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("deleteSecurityIps", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * restartASingleInstance
     * 
     * @param request 入参结构体
     */
    public void restartASingleInstance(RestartASingleInstanceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("restart", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * restartMultipleInstances
     * 
     * @param request 入参结构体
     */
    public void restartMultipleInstances(RestartMultipleInstancesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE);
        internalRequest.addParameter("restart", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * restartTheShardInstanceComponent
     * 
     * @param request 入参结构体
     */
    public void restartTheShardInstanceComponent(RestartTheShardInstanceComponentRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId(), CONSTANT_NODE, request.getNodeId());
        internalRequest.addParameter("restart", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * restoreFromRecycleBin
     * 
     * @param request 入参结构体
     */
    public void restoreFromRecycleBin(RestoreFromRecycleBinRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_RECOVER);
        if (request.getDbInstanceIds() != null) {
            internalRequest.addParameter("dbInstanceIds", request.getDbInstanceIds());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * restoreTheDatabaseTableToANewInstance
     * 
     * @param request 入参结构体
     */
    public void restoreTheDatabaseTableToANewInstance(RestoreTheDatabaseTableToANewInstanceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_INSTANCE);
        internalRequest.addParameter("from", "api");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * restoreTheDatabaseTableToTheOriginalInstance
     * 
     */
    public void restoreTheDatabaseTableToTheOriginalInstance() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.PUT, CONSTANT_V1, CONSTANT_INSTANCE, CONSTANT_ORIGINAL_INSTANCE_ID);
        internalRequest.addParameter("restoreToSrc", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * shutDownTheAuditLogService
     * 
     * @param request 入参结构体
     */
    public void shutDownTheAuditLogService(ShutDownTheAuditLogServiceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("stopLogging", null);
        if (request.getType() != null) {
            internalRequest.addParameter("type", request.getType());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * startServiceAfterBillingShutdown
     * 
     * @param request 入参结构体
     */
    public void startServiceAfterBillingShutdown(StartServiceAfterBillingShutdownRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, request.getVersion(), CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("startService", null);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * updateCustomParameterTemplate
     * 
     * @param request 入参结构体
     */
    public void updateCustomParameterTemplate(UpdateCustomParameterTemplateRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_PARAMETER_TEMPLATE, request.getTemplateId());
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * updateTagBindingRelationship
     * 
     * @param request 入参结构体
     */
    public void updateTagBindingRelationship(UpdateTagBindingRelationshipRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, CONSTANT_TAGS);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * updateUserPermissions
     * 
     * @param request 入参结构体
     */
    public void updateUserPermissions(UpdateUserPermissionsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("updateRole", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * updateWhitelistGrouping
     * 
     * @param request 入参结构体
     * @return UpdateWhitelistGroupingResponse
     */
    public UpdateWhitelistGroupingResponse updateWhitelistGrouping(UpdateWhitelistGroupingRequest request) {
        InternalRequest internalRequest =
                this.createRequest(
                        request,
                        HttpMethodName.PUT,
                        CONSTANT_V1,
                        CONSTANT_API,
                        CONSTANT_MONGO,
                        CONSTANT_INSTANCE,
                        request.getInstanceId(),
                        CONSTANT_SECURITY_IP_GROUP,
                        request.getUuid());
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateWhitelistGroupingResponse.class);
    }

    /**
     * viewUserDatabaseList
     * 
     * @param request 入参结构体
     * @return ViewUserDatabaseListResponse
     */
    public ViewUserDatabaseListResponse viewUserDatabaseList(ViewUserDatabaseListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("listDatabases", null);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        return invokeHttpClient(internalRequest, ViewUserDatabaseListResponse.class);
    }

    /**
     * viewUserList
     * 
     * @param request 入参结构体
     * @return ViewUserListResponse
     */
    public ViewUserListResponse viewUserList(ViewUserListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_INSTANCE, request.getInstanceId());
        internalRequest.addParameter("listUsers", null);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        return invokeHttpClient(internalRequest, ViewUserListResponse.class);
    }

    /**
     * whitelistAddition
     * 
     * @param request 入参结构体
     */
    public void whitelistAddition(WhitelistAdditionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_INSTANCE, request.getDbInstanceId());
        internalRequest.addParameter("addSecurityIps", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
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
