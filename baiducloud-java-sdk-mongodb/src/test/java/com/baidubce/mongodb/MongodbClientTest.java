package com.baidubce.mongodb;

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
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.ArrayList;

/**
 * API tests for MongodbClient
 */
public class MongodbClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private MongodbClient mongodbClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        mongodbClient = new MongodbClient(config);
    }

    /**
     * addReadOnlyNodesToReplicaSetInstances
     *
     */
    @Test
    public void addReadOnlyNodesToReplicaSetInstancesTest() {
        AddReadOnlyNodesToReplicaSetInstancesRequest addReadOnlyNodesToReplicaSetInstancesRequest = new AddReadOnlyNodesToReplicaSetInstancesRequest();
        addReadOnlyNodesToReplicaSetInstancesRequest.setClientToken("");
        addReadOnlyNodesToReplicaSetInstancesRequest.setDbInstanceId("");
        addReadOnlyNodesToReplicaSetInstancesRequest.setReadonlyNodeNum(0);
        addReadOnlyNodesToReplicaSetInstancesRequest.setSubnet(null);
        AddReadOnlyNodesToReplicaSetInstancesResponse response = mongodbClient.addReadOnlyNodesToReplicaSetInstances(addReadOnlyNodesToReplicaSetInstancesRequest);
        System.out.println(response);
    }
    /**
     * addShardSetInstanceComponent
     *
     */
    @Test
    public void addShardSetInstanceComponentTest() {
        AddShardSetInstanceComponentRequest addShardSetInstanceComponentRequest = new AddShardSetInstanceComponentRequest();
        addShardSetInstanceComponentRequest.setClientToken("");
        addShardSetInstanceComponentRequest.setDbInstanceId("");
        addShardSetInstanceComponentRequest.setNodeCpuCount(0);
        addShardSetInstanceComponentRequest.setNodeMemoryCapacity(0);
        addShardSetInstanceComponentRequest.setNodeStorage(0);
        addShardSetInstanceComponentRequest.setNodeType("");
        addShardSetInstanceComponentRequest.setPurchaseCount(0);
        AddShardSetInstanceComponentResponse response = mongodbClient.addShardSetInstanceComponent(addShardSetInstanceComponentRequest);
        System.out.println(response);
    }
    /**
     * applyForInternalNetworkAccessToShardAndConfigServerComponents
     *
     */
    @Test
    public void applyForInternalNetworkAccessToShardAndConfigServerComponentsTest() {
        ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest applyForInternalNetworkAccessToShardAndConfigServerComponentsRequest =
                new ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest();
        applyForInternalNetworkAccessToShardAndConfigServerComponentsRequest.setInstanceId("");
        applyForInternalNetworkAccessToShardAndConfigServerComponentsRequest.setDbInstanceId("");
        applyForInternalNetworkAccessToShardAndConfigServerComponentsRequest.setNodeIds(new ArrayList<>());
        applyForInternalNetworkAccessToShardAndConfigServerComponentsRequest.setAccountPassword("");
        mongodbClient.applyForInternalNetworkAccessToShardAndConfigServerComponents(applyForInternalNetworkAccessToShardAndConfigServerComponentsRequest);
    }
    /**
     * applyParameterTemplatesToInstances
     *
     */
    @Test
    public void applyParameterTemplatesToInstancesTest() {
        ApplyParameterTemplatesToInstancesRequest applyParameterTemplatesToInstancesRequest = new ApplyParameterTemplatesToInstancesRequest();
        applyParameterTemplatesToInstancesRequest.setInstanceId("");
        applyParameterTemplatesToInstancesRequest.setTemplateId("");
        applyParameterTemplatesToInstancesRequest.setExecutionMode("");
        mongodbClient.applyParameterTemplatesToInstances(applyParameterTemplatesToInstancesRequest);
    }
    /**
     * billingServiceSuspension
     *
     */
    @Test
    public void billingServiceSuspensionTest() {
        BillingServiceSuspensionRequest billingServiceSuspensionRequest = new BillingServiceSuspensionRequest();
        billingServiceSuspensionRequest.setDbInstanceId("");
        mongodbClient.billingServiceSuspension(billingServiceSuspensionRequest);
    }
    /**
     * bindUnbindTags
     *
     */
    @Test
    public void bindUnbindTagsTest() {
        BindUnbindTagsRequest bindUnbindTagsRequest = new BindUnbindTagsRequest();
        bindUnbindTagsRequest.setAction("");
        bindUnbindTagsRequest.setDbInstanceId("");
        bindUnbindTagsRequest.setTags(new ArrayList<>());
        mongodbClient.bindUnbindTags(bindUnbindTagsRequest);
    }
    /**
     * changeAccountPassword
     *
     */
    @Test
    public void changeAccountPasswordTest() {
        ChangeAccountPasswordRequest changeAccountPasswordRequest = new ChangeAccountPasswordRequest();
        changeAccountPasswordRequest.setDbInstanceId("");
        changeAccountPasswordRequest.setAccountPassword("");
        changeAccountPasswordRequest.setAccountName("");
        mongodbClient.changeAccountPassword(changeAccountPasswordRequest);
    }
    /**
     * changeBackupNotes
     *
     */
    @Test
    public void changeBackupNotesTest() {
        ChangeBackupNotesRequest changeBackupNotesRequest = new ChangeBackupNotesRequest();
        changeBackupNotesRequest.setDbInstanceId("");
        changeBackupNotesRequest.setBackupId("");
        changeBackupNotesRequest.setBackupDescription("");
        mongodbClient.changeBackupNotes(changeBackupNotesRequest);
    }
    /**
     * changeBackupStrategy
     *
     */
    @Test
    public void changeBackupStrategyTest() {
        ChangeBackupStrategyRequest changeBackupStrategyRequest = new ChangeBackupStrategyRequest();
        changeBackupStrategyRequest.setDbInstanceId("");
        changeBackupStrategyRequest.setAutoBackupEnable("");
        changeBackupStrategyRequest.setPreferredBackupPeriod("");
        changeBackupStrategyRequest.setPreferredBackupTime("");
        changeBackupStrategyRequest.setBackupMethod("");
        changeBackupStrategyRequest.setEnableIncrementBackup(0);
        changeBackupStrategyRequest.setBackupRetentionPeriod(0);
        changeBackupStrategyRequest.setIncrBackupRetentionPeriod(0);
        mongodbClient.changeBackupStrategy(changeBackupStrategyRequest);
    }
    /**
     * changeInstanceName
     *
     */
    @Test
    public void changeInstanceNameTest() {
        ChangeInstanceNameRequest changeInstanceNameRequest = new ChangeInstanceNameRequest();
        changeInstanceNameRequest.setDbInstanceId("");
        changeInstanceNameRequest.setDbInstanceName("");
        mongodbClient.changeInstanceName(changeInstanceNameRequest);
    }
    /**
     * changeShardInstanceConfiguration
     *
     */
    @Test
    public void changeShardInstanceConfigurationTest() {
        ChangeShardInstanceConfigurationRequest changeShardInstanceConfigurationRequest = new ChangeShardInstanceConfigurationRequest();
        changeShardInstanceConfigurationRequest.setClientToken("");
        changeShardInstanceConfigurationRequest.setDbInstanceId("");
        changeShardInstanceConfigurationRequest.setNodeId("");
        changeShardInstanceConfigurationRequest.setNodeCpuCount(0);
        changeShardInstanceConfigurationRequest.setNodeMemoryCapacity(0);
        changeShardInstanceConfigurationRequest.setNodeStorage(0);
        mongodbClient.changeShardInstanceConfiguration(changeShardInstanceConfigurationRequest);
    }
    /**
     * changeTheInstanceComponentNameOfTheShardSet
     *
     */
    @Test
    public void changeTheInstanceComponentNameOfTheShardSetTest() {
        ChangeTheInstanceComponentNameOfTheShardSetRequest changeTheInstanceComponentNameOfTheShardSetRequest = new ChangeTheInstanceComponentNameOfTheShardSetRequest();
        changeTheInstanceComponentNameOfTheShardSetRequest.setDbInstanceId("");
        changeTheInstanceComponentNameOfTheShardSetRequest.setNodeId("");
        changeTheInstanceComponentNameOfTheShardSetRequest.setNodeName("");
        mongodbClient.changeTheInstanceComponentNameOfTheShardSet(changeTheInstanceComponentNameOfTheShardSetRequest);
    }
    /**
     * changeTheInstanceConfigurationOfTheReplicaSet
     *
     */
    @Test
    public void changeTheInstanceConfigurationOfTheReplicaSetTest() {
        ChangeTheInstanceConfigurationOfTheReplicaSetRequest changeTheInstanceConfigurationOfTheReplicaSetRequest = new ChangeTheInstanceConfigurationOfTheReplicaSetRequest();
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setClientToken("");
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceId("");
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceCpuCount(0);
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceMemoryCapacity(0);
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setDbInstanceStorage(0);
        changeTheInstanceConfigurationOfTheReplicaSetRequest.setVotingMemberNum(0);
        mongodbClient.changeTheInstanceConfigurationOfTheReplicaSet(changeTheInstanceConfigurationOfTheReplicaSetRequest);
    }
    /**
     * checkTheWhitelist
     *
     */
    @Test
    public void checkTheWhitelistTest() {
        CheckTheWhitelistRequest checkTheWhitelistRequest = new CheckTheWhitelistRequest();
        checkTheWhitelistRequest.setDbInstanceId("");
        CheckTheWhitelistResponse response = mongodbClient.checkTheWhitelist(checkTheWhitelistRequest);
        System.out.println(response);
    }
    /**
     * createAReplicaSetInstance
     *
     */
    @Test
    public void createAReplicaSetInstanceTest() {
        CreateAReplicaSetInstanceRequest createAReplicaSetInstanceRequest = new CreateAReplicaSetInstanceRequest();
        createAReplicaSetInstanceRequest.setClientToken("");
        createAReplicaSetInstanceRequest.setBilling(null);
        createAReplicaSetInstanceRequest.setPurchaseCount(0);
        createAReplicaSetInstanceRequest.setDbInstanceName("");
        createAReplicaSetInstanceRequest.setStorageEngine("");
        createAReplicaSetInstanceRequest.setEngineVersion("");
        createAReplicaSetInstanceRequest.setDbInstanceType("");
        createAReplicaSetInstanceRequest.setDbInstanceCpuCount(0);
        createAReplicaSetInstanceRequest.setDbInstanceMemoryCapacity(0);
        createAReplicaSetInstanceRequest.setDbInstanceStorage(0);
        createAReplicaSetInstanceRequest.setAccountPassword("");
        createAReplicaSetInstanceRequest.setDbInstanceStorageType("");
        createAReplicaSetInstanceRequest.setVotingMemberNum(0);
        createAReplicaSetInstanceRequest.setReadonlyNodeNum(0);
        createAReplicaSetInstanceRequest.setSrcDbInstanceId("");
        createAReplicaSetInstanceRequest.setBackupId("");
        createAReplicaSetInstanceRequest.setVpcId("");
        createAReplicaSetInstanceRequest.setSubnets(null);
        createAReplicaSetInstanceRequest.setRestoreTime("");
        createAReplicaSetInstanceRequest.setResGroupId("");
        createAReplicaSetInstanceRequest.setTags(null);
        CreateAReplicaSetInstanceResponse response = mongodbClient.createAReplicaSetInstance(createAReplicaSetInstanceRequest);
        System.out.println(response);
    }
    /**
     * createBackup
     *
     */
    @Test
    public void createBackupTest() {
        CreateBackupRequest createBackupRequest = new CreateBackupRequest();
        createBackupRequest.setDbInstanceId("");
        createBackupRequest.setBackupMethod("");
        createBackupRequest.setBackupDescription("");
        CreateBackupResponse response = mongodbClient.createBackup(createBackupRequest);
        System.out.println(response);
    }
    /**
     * createCustomParameterTemplate
     *
     */
    @Test
    public void createCustomParameterTemplateTest() {
        CreateCustomParameterTemplateRequest createCustomParameterTemplateRequest = new CreateCustomParameterTemplateRequest();
        createCustomParameterTemplateRequest.setName("");
        createCustomParameterTemplateRequest.setClusterType("");
        createCustomParameterTemplateRequest.setEngineVersion("");
        createCustomParameterTemplateRequest.setDescription("");
        createCustomParameterTemplateRequest.setSourceTemplateId("");
        createCustomParameterTemplateRequest.setParameters(null);
        createCustomParameterTemplateRequest.setParametersName("");
        createCustomParameterTemplateRequest.setParametersValue("");
        mongodbClient.createCustomParameterTemplate(createCustomParameterTemplateRequest);
    }
    /**
     * createShardSetInstance
     *
     */
    @Test
    public void createShardSetInstanceTest() {
        CreateShardSetInstanceRequest createShardSetInstanceRequest = new CreateShardSetInstanceRequest();
        createShardSetInstanceRequest.setClientToken("");
        createShardSetInstanceRequest.setBilling(null);
        createShardSetInstanceRequest.setPurchaseCount(0);
        createShardSetInstanceRequest.setDbInstanceName("");
        createShardSetInstanceRequest.setStorageEngine("");
        createShardSetInstanceRequest.setEngineVersion("");
        createShardSetInstanceRequest.setDbInstanceType("");
        createShardSetInstanceRequest.setMongosCount(0);
        createShardSetInstanceRequest.setMongosCpuCount(0);
        createShardSetInstanceRequest.setMongosMemoryCapacity(0);
        createShardSetInstanceRequest.setShardCount(0);
        createShardSetInstanceRequest.setShardCpuCount(0);
        createShardSetInstanceRequest.setShardMemoryCapacity(0);
        createShardSetInstanceRequest.setShardStorage(0);
        createShardSetInstanceRequest.setShardStorageType("");
        createShardSetInstanceRequest.setAccountPassword("");
        createShardSetInstanceRequest.setSrcDbInstanceId("");
        createShardSetInstanceRequest.setBackupId("");
        createShardSetInstanceRequest.setVpcId("");
        createShardSetInstanceRequest.setSubnets(new ArrayList<>());
        createShardSetInstanceRequest.setRestoreTime("");
        createShardSetInstanceRequest.setResGroupId("");
        createShardSetInstanceRequest.setTags(new ArrayList<>());
        CreateShardSetInstanceResponse response = mongodbClient.createShardSetInstance(createShardSetInstanceRequest);
        System.out.println(response);
    }
    /**
     * createUser
     *
     */
    @Test
    public void createUserTest() {
        CreateUserRequest createUserRequest = new CreateUserRequest();
        createUserRequest.setInstanceId("");
        createUserRequest.setName("");
        createUserRequest.setPassword("");
        createUserRequest.setDescription("");
        createUserRequest.setRoles(new ArrayList<>());
        mongodbClient.createUser(createUserRequest);
    }
    /**
     * createUserDatabase
     *
     */
    @Test
    public void createUserDatabaseTest() {
        CreateUserDatabaseRequest createUserDatabaseRequest = new CreateUserDatabaseRequest();
        createUserDatabaseRequest.setInstanceId("");
        createUserDatabaseRequest.setName("");
        createUserDatabaseRequest.setCollectionName("");
        createUserDatabaseRequest.setDescription("");
        mongodbClient.createUserDatabase(createUserDatabaseRequest);
    }
    /**
     * createWhitelistGrouping
     *
     */
    @Test
    public void createWhitelistGroupingTest() {
        CreateWhitelistGroupingRequest createWhitelistGroupingRequest = new CreateWhitelistGroupingRequest();
        createWhitelistGroupingRequest.setInstanceId("");
        createWhitelistGroupingRequest.setName("");
        createWhitelistGroupingRequest.setIps(new ArrayList<>());
        CreateWhitelistGroupingResponse response = mongodbClient.createWhitelistGrouping(createWhitelistGroupingRequest);
        System.out.println(response);
    }
    /**
     * deleteBackup
     *
     */
    @Test
    public void deleteBackupTest() {
        DeleteBackupRequest deleteBackupRequest = new DeleteBackupRequest();
        deleteBackupRequest.setDbInstanceId("");
        deleteBackupRequest.setBackupId("");
        mongodbClient.deleteBackup(deleteBackupRequest);
    }
    /**
     * deleteCustomParameterTemplate
     *
     */
    @Test
    public void deleteCustomParameterTemplateTest() {
        DeleteCustomParameterTemplateRequest deleteCustomParameterTemplateRequest = new DeleteCustomParameterTemplateRequest();
        deleteCustomParameterTemplateRequest.setTemplateId("");
        mongodbClient.deleteCustomParameterTemplate(deleteCustomParameterTemplateRequest);
    }
    /**
     * deleteUser
     *
     */
    @Test
    public void deleteUserTest() {
        DeleteUserRequest deleteUserRequest = new DeleteUserRequest();
        deleteUserRequest.setInstanceId("");
        deleteUserRequest.setName("");
        mongodbClient.deleteUser(deleteUserRequest);
    }
    /**
     * deleteUserDatabase
     *
     */
    @Test
    public void deleteUserDatabaseTest() {
        DeleteUserDatabaseRequest deleteUserDatabaseRequest = new DeleteUserDatabaseRequest();
        deleteUserDatabaseRequest.setInstanceId("");
        deleteUserDatabaseRequest.setName("");
        mongodbClient.deleteUserDatabase(deleteUserDatabaseRequest);
    }
    /**
     * deleteWhitelistGrouping
     *
     */
    @Test
    public void deleteWhitelistGroupingTest() {
        DeleteWhitelistGroupingRequest deleteWhitelistGroupingRequest = new DeleteWhitelistGroupingRequest();
        deleteWhitelistGroupingRequest.setInstanceId("");
        deleteWhitelistGroupingRequest.setUuid("");
        DeleteWhitelistGroupingResponse response = mongodbClient.deleteWhitelistGrouping(deleteWhitelistGroupingRequest);
        System.out.println(response);
    }
    /**
     * enableAuditLogService
     *
     */
    @Test
    public void enableAuditLogServiceTest() {
        EnableAuditLogServiceRequest enableAuditLogServiceRequest = new EnableAuditLogServiceRequest();
        enableAuditLogServiceRequest.setInstanceId("");
        enableAuditLogServiceRequest.setType("");
        enableAuditLogServiceRequest.setType("");
        mongodbClient.enableAuditLogService(enableAuditLogServiceRequest);
    }
    /**
     * getReadOnlyNodeList
     *
     */
    @Test
    public void getReadOnlyNodeListTest() {
        GetReadOnlyNodeListRequest getReadOnlyNodeListRequest = new GetReadOnlyNodeListRequest();
        getReadOnlyNodeListRequest.setDbInstanceId("");
        GetReadOnlyNodeListResponse response = mongodbClient.getReadOnlyNodeList(getReadOnlyNodeListRequest);
        System.out.println(response);
    }
    /**
     * masterSlaveSwitchingOfReplicaSetInstances
     *
     */
    @Test
    public void masterSlaveSwitchingOfReplicaSetInstancesTest() {
        MasterSlaveSwitchingOfReplicaSetInstancesRequest masterSlaveSwitchingOfReplicaSetInstancesRequest = new MasterSlaveSwitchingOfReplicaSetInstancesRequest();
        masterSlaveSwitchingOfReplicaSetInstancesRequest.setDbInstanceId("");
        mongodbClient.masterSlaveSwitchingOfReplicaSetInstances(masterSlaveSwitchingOfReplicaSetInstancesRequest);
    }
    /**
     * masterSlaveSwitchingOfShardInstanceComponents
     *
     */
    @Test
    public void masterSlaveSwitchingOfShardInstanceComponentsTest() {
        MasterSlaveSwitchingOfShardInstanceComponentsRequest masterSlaveSwitchingOfShardInstanceComponentsRequest = new MasterSlaveSwitchingOfShardInstanceComponentsRequest();
        masterSlaveSwitchingOfShardInstanceComponentsRequest.setDbInstanceId("");
        masterSlaveSwitchingOfShardInstanceComponentsRequest.setNodeId("");
        mongodbClient.masterSlaveSwitchingOfShardInstanceComponents(masterSlaveSwitchingOfShardInstanceComponentsRequest);
    }
    /**
     * migrationOfAvailabilityZone
     *
     */
    @Test
    public void migrationOfAvailabilityZoneTest() {
        MigrationOfAvailabilityZoneRequest migrationOfAvailabilityZoneRequest = new MigrationOfAvailabilityZoneRequest();
        migrationOfAvailabilityZoneRequest.setDbInstanceId("");
        migrationOfAvailabilityZoneRequest.setSubnets(null);
        migrationOfAvailabilityZoneRequest.setSubnetId("");
        migrationOfAvailabilityZoneRequest.setZoneName("");
        migrationOfAvailabilityZoneRequest.setMembers(null);
        migrationOfAvailabilityZoneRequest.setRole("");
        mongodbClient.migrationOfAvailabilityZone(migrationOfAvailabilityZoneRequest);
    }
    /**
     * minorVersionUpgrade
     *
     */
    @Test
    public void minorVersionUpgradeTest() {
        MinorVersionUpgradeRequest minorVersionUpgradeRequest = new MinorVersionUpgradeRequest();
        minorVersionUpgradeRequest.setInstanceId("");
        minorVersionUpgradeRequest.setExecutionMode("");
        MinorVersionUpgradeResponse response = mongodbClient.minorVersionUpgrade(minorVersionUpgradeRequest);
        System.out.println(response);
    }
    /**
     * modifySecurityGroupBindOrUnbind
     *
     */
    @Test
    public void modifySecurityGroupBindOrUnbindTest() {
        ModifySecurityGroupBindOrUnbindRequest modifySecurityGroupBindOrUnbindRequest = new ModifySecurityGroupBindOrUnbindRequest();
        modifySecurityGroupBindOrUnbindRequest.setInstanceId("");
        modifySecurityGroupBindOrUnbindRequest.setAction("");
        modifySecurityGroupBindOrUnbindRequest.setSecurityGroupIds(new ArrayList<>());
        mongodbClient.modifySecurityGroupBindOrUnbind(modifySecurityGroupBindOrUnbindRequest);
    }
    /**
     * obtainRecoverableTimeIntervals
     *
     */
    @Test
    public void obtainRecoverableTimeIntervalsTest() {
        ObtainRecoverableTimeIntervalsRequest obtainRecoverableTimeIntervalsRequest = new ObtainRecoverableTimeIntervalsRequest();
        obtainRecoverableTimeIntervalsRequest.setDbInstanceId("");
        ObtainRecoverableTimeIntervalsResponse response = mongodbClient.obtainRecoverableTimeIntervals(obtainRecoverableTimeIntervalsRequest);
        System.out.println(response);
    }
    /**
     * openOperationLog
     *
     */
    @Test
    public void openOperationLogTest() {
        OpenOperationLogRequest openOperationLogRequest = new OpenOperationLogRequest();
        openOperationLogRequest.setDbInstanceId("");
        openOperationLogRequest.setType("");
        mongodbClient.openOperationLog(openOperationLogRequest);
    }
    /**
     * putASingleInstanceIntoTheRecycleBin
     *
     */
    @Test
    public void putASingleInstanceIntoTheRecycleBinTest() {
        PutASingleInstanceIntoTheRecycleBinRequest putASingleInstanceIntoTheRecycleBinRequest = new PutASingleInstanceIntoTheRecycleBinRequest();
        putASingleInstanceIntoTheRecycleBinRequest.setDbInstanceId("");
        mongodbClient.putASingleInstanceIntoTheRecycleBin(putASingleInstanceIntoTheRecycleBinRequest);
    }
    /**
     * putMultipleInstancesIntoTheRecycleBin
     *
     */
    @Test
    public void putMultipleInstancesIntoTheRecycleBinTest() {
        PutMultipleInstancesIntoTheRecycleBinRequest putMultipleInstancesIntoTheRecycleBinRequest = new PutMultipleInstancesIntoTheRecycleBinRequest();
        putMultipleInstancesIntoTheRecycleBinRequest.setDbInstanceIds("");
        mongodbClient.putMultipleInstancesIntoTheRecycleBin(putMultipleInstancesIntoTheRecycleBinRequest);
    }
    /**
     * queryAuditLogRecords
     *
     */
    @Test
    public void queryAuditLogRecordsTest() {
        QueryAuditLogRecordsRequest queryAuditLogRecordsRequest = new QueryAuditLogRecordsRequest();
        queryAuditLogRecordsRequest.setInstanceId("");
        queryAuditLogRecordsRequest.setStartTime("");
        queryAuditLogRecordsRequest.setEndTime("");
        queryAuditLogRecordsRequest.setLimit("");
        queryAuditLogRecordsRequest.setOpType("");
        queryAuditLogRecordsRequest.setDatabase("");
        queryAuditLogRecordsRequest.setCollection("");
        queryAuditLogRecordsRequest.setUser("");
        queryAuditLogRecordsRequest.setRemoteIp("");
        QueryAuditLogRecordsResponse response = mongodbClient.queryAuditLogRecords(queryAuditLogRecordsRequest);
        System.out.println(response);
    }
    /**
     * queryBackupDetails
     *
     */
    @Test
    public void queryBackupDetailsTest() {
        QueryBackupDetailsRequest queryBackupDetailsRequest = new QueryBackupDetailsRequest();
        queryBackupDetailsRequest.setDbInstanceId("");
        queryBackupDetailsRequest.setBackupId("");
        QueryBackupDetailsResponse response = mongodbClient.queryBackupDetails(queryBackupDetailsRequest);
        System.out.println(response);
    }
    /**
     * queryBackupList
     *
     */
    @Test
    public void queryBackupListTest() {
        QueryBackupListRequest queryBackupListRequest = new QueryBackupListRequest();
        queryBackupListRequest.setDbInstanceId("");
        queryBackupListRequest.setMarker("");
        queryBackupListRequest.setMaxKeys(0);
        QueryBackupListResponse response = mongodbClient.queryBackupList(queryBackupListRequest);
        System.out.println(response);
    }
    /**
     * queryBackupStrategy
     *
     */
    @Test
    public void queryBackupStrategyTest() {
        QueryBackupStrategyRequest queryBackupStrategyRequest = new QueryBackupStrategyRequest();
        queryBackupStrategyRequest.setDbInstanceId("");
        QueryBackupStrategyResponse response = mongodbClient.queryBackupStrategy(queryBackupStrategyRequest);
        System.out.println(response);
    }
    /**
     * queryErrorLogs
     *
     */
    @Test
    public void queryErrorLogsTest() {
        QueryErrorLogsRequest queryErrorLogsRequest = new QueryErrorLogsRequest();
        queryErrorLogsRequest.setInstanceId("");
        queryErrorLogsRequest.setQueryErrorLogRecords("");
        queryErrorLogsRequest.setMemberId("");
        queryErrorLogsRequest.setStartTime("");
        queryErrorLogsRequest.setEndTime("");
        queryErrorLogsRequest.setLimit(0);
        queryErrorLogsRequest.setMarker("");
        QueryErrorLogsResponse response = mongodbClient.queryErrorLogs(queryErrorLogsRequest);
        System.out.println(response);
    }
    /**
     * queryInstanceDetails
     *
     */
    @Test
    public void queryInstanceDetailsTest() {
        QueryInstanceDetailsRequest queryInstanceDetailsRequest = new QueryInstanceDetailsRequest();
        queryInstanceDetailsRequest.setDbInstanceId("");
        QueryInstanceDetailsResponse response = mongodbClient.queryInstanceDetails(queryInstanceDetailsRequest);
        System.out.println(response);
    }
    /**
     * queryInstanceList
     *
     */
    @Test
    public void queryInstanceListTest() {
        QueryInstanceListRequest queryInstanceListRequest = new QueryInstanceListRequest();
        queryInstanceListRequest.setMarker("");
        queryInstanceListRequest.setMaxKeys(0);
        queryInstanceListRequest.setEngineVersion("");
        queryInstanceListRequest.setStorageEngine("");
        queryInstanceListRequest.setDbInstanceType("");
        queryInstanceListRequest.setIp("");
        QueryInstanceListResponse response = mongodbClient.queryInstanceList(queryInstanceListRequest);
        System.out.println(response);
    }
    /**
     * queryParameterTemplateApplicationRecords
     *
     */
    @Test
    public void queryParameterTemplateApplicationRecordsTest() {
        QueryParameterTemplateApplicationRecordsRequest queryParameterTemplateApplicationRecordsRequest = new QueryParameterTemplateApplicationRecordsRequest();
        queryParameterTemplateApplicationRecordsRequest.setTemplateId("");
        queryParameterTemplateApplicationRecordsRequest.setPageNo(0);
        queryParameterTemplateApplicationRecordsRequest.setPageSize(0);
        QueryParameterTemplateApplicationRecordsResponse response = mongodbClient.queryParameterTemplateApplicationRecords(queryParameterTemplateApplicationRecordsRequest);
        System.out.println(response);
    }
    /**
     * queryParameterTemplateDetails
     *
     */
    @Test
    public void queryParameterTemplateDetailsTest() {
        QueryParameterTemplateDetailsRequest queryParameterTemplateDetailsRequest = new QueryParameterTemplateDetailsRequest();
        queryParameterTemplateDetailsRequest.setTemplateId("");
        QueryParameterTemplateDetailsResponse response = mongodbClient.queryParameterTemplateDetails(queryParameterTemplateDetailsRequest);
        System.out.println(response);
    }
    /**
     * queryParameterTemplateList
     *
     */
    @Test
    public void queryParameterTemplateListTest() {
        QueryParameterTemplateListRequest queryParameterTemplateListRequest = new QueryParameterTemplateListRequest();
        queryParameterTemplateListRequest.setType("");
        queryParameterTemplateListRequest.setClusterType("");
        queryParameterTemplateListRequest.setEngineVersion("");
        QueryParameterTemplateListResponse response = mongodbClient.queryParameterTemplateList(queryParameterTemplateListRequest);
        System.out.println(response);
    }
    /**
     * queryRegion
     *
     */
    @Test
    public void queryRegionTest() {
        QueryRegionResponse response = mongodbClient.queryRegion();
        System.out.println(response);
    }
    /**
     * queryTheListOfRunningLogs
     *
     */
    @Test
    public void queryTheListOfRunningLogsTest() {
        QueryTheListOfRunningLogsRequest queryTheListOfRunningLogsRequest = new QueryTheListOfRunningLogsRequest();
        queryTheListOfRunningLogsRequest.setDbInstanceId("");
        queryTheListOfRunningLogsRequest.setMemberId("");
        queryTheListOfRunningLogsRequest.setType("");
        queryTheListOfRunningLogsRequest.setStartTime("");
        queryTheListOfRunningLogsRequest.setEndTime("");
        QueryTheListOfRunningLogsResponse response = mongodbClient.queryTheListOfRunningLogs(queryTheListOfRunningLogsRequest);
        System.out.println(response);
    }
    /**
     * queryTheSecurityGroupListInTheWhitelist
     *
     */
    @Test
    public void queryTheSecurityGroupListInTheWhitelistTest() {
        QueryTheSecurityGroupListInTheWhitelistRequest queryTheSecurityGroupListInTheWhitelistRequest = new QueryTheSecurityGroupListInTheWhitelistRequest();
        queryTheSecurityGroupListInTheWhitelistRequest.setInstanceId("");
        queryTheSecurityGroupListInTheWhitelistRequest.setListSecurityGroupsInWhitelist("");
        QueryTheSecurityGroupListInTheWhitelistResponse response = mongodbClient.queryTheSecurityGroupListInTheWhitelist(queryTheSecurityGroupListInTheWhitelistRequest);
        System.out.println(response);
    }
    /**
     * queryTheWhitelistGroupingList
     *
     */
    @Test
    public void queryTheWhitelistGroupingListTest() {
        QueryTheWhitelistGroupingListRequest queryTheWhitelistGroupingListRequest = new QueryTheWhitelistGroupingListRequest();
        queryTheWhitelistGroupingListRequest.setInstanceId("");
        QueryTheWhitelistGroupingListResponse response = mongodbClient.queryTheWhitelistGroupingList(queryTheWhitelistGroupingListRequest);
        System.out.println(response);
    }
    /**
     * removeFromRecycleBin
     *
     */
    @Test
    public void removeFromRecycleBinTest() {
        RemoveFromRecycleBinRequest removeFromRecycleBinRequest = new RemoveFromRecycleBinRequest();
        removeFromRecycleBinRequest.setDbInstanceIds("");
        mongodbClient.removeFromRecycleBin(removeFromRecycleBinRequest);
    }
    /**
     * removeFromWhitelist
     *
     */
    @Test
    public void removeFromWhitelistTest() {
        RemoveFromWhitelistRequest removeFromWhitelistRequest = new RemoveFromWhitelistRequest();
        removeFromWhitelistRequest.setDbInstanceId("");
        removeFromWhitelistRequest.setSecurityIps(new ArrayList<>());
        mongodbClient.removeFromWhitelist(removeFromWhitelistRequest);
    }
    /**
     * restartASingleInstance
     *
     */
    @Test
    public void restartASingleInstanceTest() {
        RestartASingleInstanceRequest restartASingleInstanceRequest = new RestartASingleInstanceRequest();
        restartASingleInstanceRequest.setDbInstanceId("");
        mongodbClient.restartASingleInstance(restartASingleInstanceRequest);
    }
    /**
     * restartMultipleInstances
     *
     */
    @Test
    public void restartMultipleInstancesTest() {
        RestartMultipleInstancesRequest restartMultipleInstancesRequest = new RestartMultipleInstancesRequest();
        restartMultipleInstancesRequest.setDbInstanceIds(new ArrayList<>());
        mongodbClient.restartMultipleInstances(restartMultipleInstancesRequest);
    }
    /**
     * restartTheShardInstanceComponent
     *
     */
    @Test
    public void restartTheShardInstanceComponentTest() {
        RestartTheShardInstanceComponentRequest restartTheShardInstanceComponentRequest = new RestartTheShardInstanceComponentRequest();
        restartTheShardInstanceComponentRequest.setDbInstanceId("");
        restartTheShardInstanceComponentRequest.setNodeId("");
        mongodbClient.restartTheShardInstanceComponent(restartTheShardInstanceComponentRequest);
    }
    /**
     * restoreFromRecycleBin
     *
     */
    @Test
    public void restoreFromRecycleBinTest() {
        RestoreFromRecycleBinRequest restoreFromRecycleBinRequest = new RestoreFromRecycleBinRequest();
        restoreFromRecycleBinRequest.setDbInstanceIds("");
        mongodbClient.restoreFromRecycleBin(restoreFromRecycleBinRequest);
    }
    /**
     * restoreTheDatabaseTableToANewInstance
     *
     */
    @Test
    public void restoreTheDatabaseTableToANewInstanceTest() {
        RestoreTheDatabaseTableToANewInstanceRequest restoreTheDatabaseTableToANewInstanceRequest = new RestoreTheDatabaseTableToANewInstanceRequest();
        restoreTheDatabaseTableToANewInstanceRequest.setSrcDbInstanceId("");
        restoreTheDatabaseTableToANewInstanceRequest.setSrcRegion("");
        restoreTheDatabaseTableToANewInstanceRequest.setRestoreTime("");
        restoreTheDatabaseTableToANewInstanceRequest.setBackupId("");
        restoreTheDatabaseTableToANewInstanceRequest.setTableRestore(false);
        restoreTheDatabaseTableToANewInstanceRequest.setTableRestoreParams(new ArrayList<>());
        mongodbClient.restoreTheDatabaseTableToANewInstance(restoreTheDatabaseTableToANewInstanceRequest);
    }
    /**
     * restoreTheDatabaseTableToTheOriginalInstance
     *
     */
    @Test
    public void restoreTheDatabaseTableToTheOriginalInstanceTest() {
        mongodbClient.restoreTheDatabaseTableToTheOriginalInstance();
    }
    /**
     * shutDownTheAuditLogService
     *
     */
    @Test
    public void shutDownTheAuditLogServiceTest() {
        ShutDownTheAuditLogServiceRequest shutDownTheAuditLogServiceRequest = new ShutDownTheAuditLogServiceRequest();
        shutDownTheAuditLogServiceRequest.setInstanceId("");
        shutDownTheAuditLogServiceRequest.setType("");
        shutDownTheAuditLogServiceRequest.setDbInstanceId("");
        shutDownTheAuditLogServiceRequest.setType("");
        mongodbClient.shutDownTheAuditLogService(shutDownTheAuditLogServiceRequest);
    }
    /**
     * startServiceAfterBillingShutdown
     *
     */
    @Test
    public void startServiceAfterBillingShutdownTest() {
        StartServiceAfterBillingShutdownRequest startServiceAfterBillingShutdownRequest = new StartServiceAfterBillingShutdownRequest();
        startServiceAfterBillingShutdownRequest.setDbInstanceId("");
        mongodbClient.startServiceAfterBillingShutdown(startServiceAfterBillingShutdownRequest);
    }
    /**
     * updateCustomParameterTemplate
     *
     */
    @Test
    public void updateCustomParameterTemplateTest() {
        UpdateCustomParameterTemplateRequest updateCustomParameterTemplateRequest = new UpdateCustomParameterTemplateRequest();
        updateCustomParameterTemplateRequest.setTemplateId("");
        updateCustomParameterTemplateRequest.setName("");
        updateCustomParameterTemplateRequest.setClusterType("");
        updateCustomParameterTemplateRequest.setEngineVersion("");
        updateCustomParameterTemplateRequest.setDescription("");
        updateCustomParameterTemplateRequest.setParameters(null);
        updateCustomParameterTemplateRequest.setParametersName("");
        updateCustomParameterTemplateRequest.setParametersValue("");
        mongodbClient.updateCustomParameterTemplate(updateCustomParameterTemplateRequest);
    }
    /**
     * updateTagBindingRelationship
     *
     */
    @Test
    public void updateTagBindingRelationshipTest() {
        UpdateTagBindingRelationshipRequest updateTagBindingRelationshipRequest = new UpdateTagBindingRelationshipRequest();
        updateTagBindingRelationshipRequest.setDbInstanceId("");
        updateTagBindingRelationshipRequest.setTags(new ArrayList<>());
        mongodbClient.updateTagBindingRelationship(updateTagBindingRelationshipRequest);
    }
    /**
     * updateUserPermissions
     *
     */
    @Test
    public void updateUserPermissionsTest() {
        UpdateUserPermissionsRequest updateUserPermissionsRequest = new UpdateUserPermissionsRequest();
        updateUserPermissionsRequest.setInstanceId("");
        updateUserPermissionsRequest.setName("");
        updateUserPermissionsRequest.setRoles(new ArrayList<>());
        mongodbClient.updateUserPermissions(updateUserPermissionsRequest);
    }
    /**
     * updateWhitelistGrouping
     *
     */
    @Test
    public void updateWhitelistGroupingTest() {
        UpdateWhitelistGroupingRequest updateWhitelistGroupingRequest = new UpdateWhitelistGroupingRequest();
        updateWhitelistGroupingRequest.setInstanceId("");
        updateWhitelistGroupingRequest.setUuid("");
        updateWhitelistGroupingRequest.setName("");
        updateWhitelistGroupingRequest.setIps(new ArrayList<>());
        UpdateWhitelistGroupingResponse response = mongodbClient.updateWhitelistGrouping(updateWhitelistGroupingRequest);
        System.out.println(response);
    }
    /**
     * viewUserDatabaseList
     *
     */
    @Test
    public void viewUserDatabaseListTest() {
        ViewUserDatabaseListRequest viewUserDatabaseListRequest = new ViewUserDatabaseListRequest();
        viewUserDatabaseListRequest.setInstanceId("");
        viewUserDatabaseListRequest.setMarker("");
        viewUserDatabaseListRequest.setMaxKeys(0);
        ViewUserDatabaseListResponse response = mongodbClient.viewUserDatabaseList(viewUserDatabaseListRequest);
        System.out.println(response);
    }
    /**
     * viewUserList
     *
     */
    @Test
    public void viewUserListTest() {
        ViewUserListRequest viewUserListRequest = new ViewUserListRequest();
        viewUserListRequest.setInstanceId("");
        viewUserListRequest.setMarker("");
        viewUserListRequest.setMaxKeys(0);
        ViewUserListResponse response = mongodbClient.viewUserList(viewUserListRequest);
        System.out.println(response);
    }
    /**
     * whitelistAddition
     *
     */
    @Test
    public void whitelistAdditionTest() {
        WhitelistAdditionRequest whitelistAdditionRequest = new WhitelistAdditionRequest();
        whitelistAdditionRequest.setDbInstanceId("");
        whitelistAdditionRequest.setSecurityIps(new ArrayList<>());
        mongodbClient.whitelistAddition(whitelistAdditionRequest);
    }
}
