package com.baidubce.nds;

import com.baidubce.nds.models.CreateAnalysisPathRequest;
import com.baidubce.nds.models.CreateAnalysisPathResponse;
import com.baidubce.nds.models.CreateDiagnoseRequest;
import com.baidubce.nds.models.CreateDiagnoseResponse;
import com.baidubce.nds.models.CreateMirrorSessionRequest;
import com.baidubce.nds.models.CreateMirrorSessionResponse;
import com.baidubce.nds.models.CreateRuleGroupRequest;
import com.baidubce.nds.models.CreateRuleGroupResponse;
import com.baidubce.nds.models.CreateRuleRequest;
import com.baidubce.nds.models.CreateRuleResponse;
import com.baidubce.nds.models.DeleteAnalysisPathRequest;
import com.baidubce.nds.models.DeleteAnalysisReportRequest;
import com.baidubce.nds.models.DeleteRuleGroupRequest;
import com.baidubce.nds.models.DeleteRuleRequest;
import com.baidubce.nds.models.DeleteTrafficImageSessionRequest;
import com.baidubce.nds.models.GetAnalysisReportRequest;
import com.baidubce.nds.models.GetAnalysisReportResponse;
import com.baidubce.nds.models.GetDiagnosisDetailRequest;
import com.baidubce.nds.models.GetDiagnosisDetailResponse;
import com.baidubce.nds.models.ListDiagnosisRequest;
import com.baidubce.nds.models.ListDiagnosisResponse;
import com.baidubce.nds.models.ListHistoryDiagnosisRequest;
import com.baidubce.nds.models.ListHistoryDiagnosisResponse;
import com.baidubce.nds.models.ListMirrorSessionsRequest;
import com.baidubce.nds.models.ListMirrorSessionsResponse;
import com.baidubce.nds.models.ListRuleGroupsRequest;
import com.baidubce.nds.models.ListRuleGroupsResponse;
import com.baidubce.nds.models.StartAnalysisRequest;
import com.baidubce.nds.models.StartAnalysisResponse;
import com.baidubce.nds.models.StartMirrorSessionRequest;
import com.baidubce.nds.models.StopMirrorSessionRequest;
import com.baidubce.nds.models.UpdateRuleGroupRequest;
import com.baidubce.nds.models.UpdateRuleRequest;
import com.baidubce.nds.models.UpdateTrafficImageSessionRequest;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.ArrayList;

/**
 * API tests for NdsClient
 */
public class NdsClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private NdsClient ndsClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        ndsClient = new NdsClient(config);
    }

    /**
     * createAnalysisPath
     *
     */
    @Test
    public void createAnalysisPathTest() {
        CreateAnalysisPathRequest createAnalysisPathRequest = new CreateAnalysisPathRequest();
        createAnalysisPathRequest.setClientToken("");
        createAnalysisPathRequest.setName("");
        createAnalysisPathRequest.setDescription("");
        createAnalysisPathRequest.setSourceType("");
        createAnalysisPathRequest.setSourceRegion("");
        createAnalysisPathRequest.setSourceVpcId("");
        createAnalysisPathRequest.setSourceIp("");
        createAnalysisPathRequest.setSourcePort(0);
        createAnalysisPathRequest.setSourceId("");
        createAnalysisPathRequest.setDestType("");
        createAnalysisPathRequest.setDestRegion("");
        createAnalysisPathRequest.setDestVpcId("");
        createAnalysisPathRequest.setDestIp("");
        createAnalysisPathRequest.setDestPort(0);
        createAnalysisPathRequest.setDestId("");
        createAnalysisPathRequest.setProtocol("");
        CreateAnalysisPathResponse response = ndsClient.createAnalysisPath(createAnalysisPathRequest);
        System.out.println(response);
    }
    /**
     * createDiagnose
     *
     */
    @Test
    public void createDiagnoseTest() {
        CreateDiagnoseRequest createDiagnoseRequest = new CreateDiagnoseRequest();
        createDiagnoseRequest.setClientToken("");
        createDiagnoseRequest.setResourceInstanceId("");
        createDiagnoseRequest.setResourceType("");
        createDiagnoseRequest.setResourceRegion("");
        createDiagnoseRequest.setDescription("");
        CreateDiagnoseResponse response = ndsClient.createDiagnose(createDiagnoseRequest);
        System.out.println(response);
    }
    /**
     * createMirrorSession
     *
     */
    @Test
    public void createMirrorSessionTest() {
        CreateMirrorSessionRequest createMirrorSessionRequest = new CreateMirrorSessionRequest();
        createMirrorSessionRequest.setClientToken("");
        createMirrorSessionRequest.setName("");
        createMirrorSessionRequest.setDescription("");
        createMirrorSessionRequest.setSourceType("");
        createMirrorSessionRequest.setSourceId("");
        createMirrorSessionRequest.setSourceRootId("");
        createMirrorSessionRequest.setDestType("");
        createMirrorSessionRequest.setDestId("");
        createMirrorSessionRequest.setTrafficMirrorRuleGroupId("");
        createMirrorSessionRequest.setVni(0);
        createMirrorSessionRequest.setPacketLength(0);
        CreateMirrorSessionResponse response = ndsClient.createMirrorSession(createMirrorSessionRequest);
        System.out.println(response);
    }
    /**
     * createRule
     *
     */
    @Test
    public void createRuleTest() {
        CreateRuleRequest createRuleRequest = new CreateRuleRequest();
        createRuleRequest.setTrafficMirrorRuleGroupId("");
        createRuleRequest.setClientToken("");
        createRuleRequest.setStrategy("");
        createRuleRequest.setDescription("");
        createRuleRequest.setDirection("");
        createRuleRequest.setIpVersion(0);
        createRuleRequest.setPriority(0);
        createRuleRequest.setProtocol("");
        createRuleRequest.setSrcIp("");
        createRuleRequest.setSrcPortRange("");
        createRuleRequest.setDestIp("");
        createRuleRequest.setDestPortRange("");
        CreateRuleResponse response = ndsClient.createRule(createRuleRequest);
        System.out.println(response);
    }
    /**
     * createRuleGroup
     *
     */
    @Test
    public void createRuleGroupTest() {
        CreateRuleGroupRequest createRuleGroupRequest = new CreateRuleGroupRequest();
        createRuleGroupRequest.setClientToken("");
        createRuleGroupRequest.setName("");
        createRuleGroupRequest.setDescription("");
        createRuleGroupRequest.setRules(new ArrayList<>());
        CreateRuleGroupResponse response = ndsClient.createRuleGroup(createRuleGroupRequest);
        System.out.println(response);
    }
    /**
     * deleteAnalysisPath
     *
     */
    @Test
    public void deleteAnalysisPathTest() {
        DeleteAnalysisPathRequest deleteAnalysisPathRequest = new DeleteAnalysisPathRequest();
        deleteAnalysisPathRequest.setPathId("");
        deleteAnalysisPathRequest.setClientToken("");
        ndsClient.deleteAnalysisPath(deleteAnalysisPathRequest);
    }
    /**
     * deleteAnalysisReport
     *
     */
    @Test
    public void deleteAnalysisReportTest() {
        DeleteAnalysisReportRequest deleteAnalysisReportRequest = new DeleteAnalysisReportRequest();
        deleteAnalysisReportRequest.setReportId("");
        deleteAnalysisReportRequest.setClientToken("");
        ndsClient.deleteAnalysisReport(deleteAnalysisReportRequest);
    }
    /**
     * deleteRule
     *
     */
    @Test
    public void deleteRuleTest() {
        DeleteRuleRequest deleteRuleRequest = new DeleteRuleRequest();
        deleteRuleRequest.setTrafficMirrorRuleId("");
        deleteRuleRequest.setClientToken("");
        ndsClient.deleteRule(deleteRuleRequest);
    }
    /**
     * deleteRuleGroup
     *
     */
    @Test
    public void deleteRuleGroupTest() {
        DeleteRuleGroupRequest deleteRuleGroupRequest = new DeleteRuleGroupRequest();
        deleteRuleGroupRequest.setTrafficMirrorRuleGroupId("");
        deleteRuleGroupRequest.setClientToken("");
        ndsClient.deleteRuleGroup(deleteRuleGroupRequest);
    }
    /**
     * deleteTrafficImageSession
     *
     */
    @Test
    public void deleteTrafficImageSessionTest() {
        DeleteTrafficImageSessionRequest deleteTrafficImageSessionRequest = new DeleteTrafficImageSessionRequest();
        deleteTrafficImageSessionRequest.setTrafficMirrorSessionId("");
        deleteTrafficImageSessionRequest.setClientToken("");
        ndsClient.deleteTrafficImageSession(deleteTrafficImageSessionRequest);
    }
    /**
     * getAnalysisReport
     *
     */
    @Test
    public void getAnalysisReportTest() {
        GetAnalysisReportRequest getAnalysisReportRequest = new GetAnalysisReportRequest();
        getAnalysisReportRequest.setReportId("");
        GetAnalysisReportResponse response = ndsClient.getAnalysisReport(getAnalysisReportRequest);
        System.out.println(response);
    }
    /**
     * getDiagnosisDetail
     *
     */
    @Test
    public void getDiagnosisDetailTest() {
        GetDiagnosisDetailRequest getDiagnosisDetailRequest = new GetDiagnosisDetailRequest();
        getDiagnosisDetailRequest.setDiagnosisInstanceId("");
        GetDiagnosisDetailResponse response = ndsClient.getDiagnosisDetail(getDiagnosisDetailRequest);
        System.out.println(response);
    }
    /**
     * listDiagnosis
     *
     */
    @Test
    public void listDiagnosisTest() {
        ListDiagnosisRequest listDiagnosisRequest = new ListDiagnosisRequest();
        listDiagnosisRequest.setMarker("");
        listDiagnosisRequest.setMaxKeys(0);
        listDiagnosisRequest.setResourceType("");
        listDiagnosisRequest.setDiagnosisInstanceStatus("");
        ListDiagnosisResponse response = ndsClient.listDiagnosis(listDiagnosisRequest);
        System.out.println(response);
    }
    /**
     * listHistoryDiagnosis
     *
     */
    @Test
    public void listHistoryDiagnosisTest() {
        ListHistoryDiagnosisRequest listHistoryDiagnosisRequest = new ListHistoryDiagnosisRequest();
        listHistoryDiagnosisRequest.setResourceInstanceId("");
        listHistoryDiagnosisRequest.setMarker("");
        listHistoryDiagnosisRequest.setMaxKeys(0);
        ListHistoryDiagnosisResponse response = ndsClient.listHistoryDiagnosis(listHistoryDiagnosisRequest);
        System.out.println(response);
    }
    /**
     * listMirrorSessions
     *
     */
    @Test
    public void listMirrorSessionsTest() {
        ListMirrorSessionsRequest listMirrorSessionsRequest = new ListMirrorSessionsRequest();
        listMirrorSessionsRequest.setSourceType("");
        listMirrorSessionsRequest.setMarker("");
        listMirrorSessionsRequest.setMaxKeys(0);
        ListMirrorSessionsResponse response = ndsClient.listMirrorSessions(listMirrorSessionsRequest);
        System.out.println(response);
    }
    /**
     * listRuleGroups
     *
     */
    @Test
    public void listRuleGroupsTest() {
        ListRuleGroupsRequest listRuleGroupsRequest = new ListRuleGroupsRequest();
        listRuleGroupsRequest.setMarker("");
        listRuleGroupsRequest.setMaxKeys(0);
        ListRuleGroupsResponse response = ndsClient.listRuleGroups(listRuleGroupsRequest);
        System.out.println(response);
    }
    /**
     * startAnalysis
     *
     */
    @Test
    public void startAnalysisTest() {
        StartAnalysisRequest startAnalysisRequest = new StartAnalysisRequest();
        startAnalysisRequest.setPathId("");
        startAnalysisRequest.setClientToken("");
        StartAnalysisResponse response = ndsClient.startAnalysis(startAnalysisRequest);
        System.out.println(response);
    }
    /**
     * startMirrorSession
     *
     */
    @Test
    public void startMirrorSessionTest() {
        StartMirrorSessionRequest startMirrorSessionRequest = new StartMirrorSessionRequest();
        startMirrorSessionRequest.setTrafficMirrorSessionId("");
        startMirrorSessionRequest.setAction("");
        startMirrorSessionRequest.setClientToken("");
        ndsClient.startMirrorSession(startMirrorSessionRequest);
    }
    /**
     * stopMirrorSession
     *
     */
    @Test
    public void stopMirrorSessionTest() {
        StopMirrorSessionRequest stopMirrorSessionRequest = new StopMirrorSessionRequest();
        stopMirrorSessionRequest.setTrafficMirrorSessionId("");
        stopMirrorSessionRequest.setAction("");
        stopMirrorSessionRequest.setClientToken("");
        ndsClient.stopMirrorSession(stopMirrorSessionRequest);
    }
    /**
     * updateRule
     *
     */
    @Test
    public void updateRuleTest() {
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        updateRuleRequest.setTrafficMirrorRuleId("");
        updateRuleRequest.setAction("");
        updateRuleRequest.setClientToken("");
        updateRuleRequest.setStrategy("");
        updateRuleRequest.setDescription("");
        updateRuleRequest.setDirection("");
        updateRuleRequest.setPriority(0);
        updateRuleRequest.setProtocol("");
        updateRuleRequest.setSrcIp("");
        updateRuleRequest.setSrcPortRange("");
        updateRuleRequest.setDestIp("");
        updateRuleRequest.setDestPortRange("");
        ndsClient.updateRule(updateRuleRequest);
    }
    /**
     * updateRuleGroup
     *
     */
    @Test
    public void updateRuleGroupTest() {
        UpdateRuleGroupRequest updateRuleGroupRequest = new UpdateRuleGroupRequest();
        updateRuleGroupRequest.setTrafficMirrorRuleGroupId("");
        updateRuleGroupRequest.setAction("");
        updateRuleGroupRequest.setClientToken("");
        updateRuleGroupRequest.setName("");
        updateRuleGroupRequest.setDescription("");
        ndsClient.updateRuleGroup(updateRuleGroupRequest);
    }
    /**
     * updateTrafficImageSession
     *
     */
    @Test
    public void updateTrafficImageSessionTest() {
        UpdateTrafficImageSessionRequest updateTrafficImageSessionRequest = new UpdateTrafficImageSessionRequest();
        updateTrafficImageSessionRequest.setTrafficMirrorSessionId("");
        updateTrafficImageSessionRequest.setAction("");
        updateTrafficImageSessionRequest.setClientToken("");
        updateTrafficImageSessionRequest.setName("");
        updateTrafficImageSessionRequest.setDescription("");
        updateTrafficImageSessionRequest.setTrafficMirrorRuleGroupId("");
        updateTrafficImageSessionRequest.setVni(0);
        updateTrafficImageSessionRequest.setPacketLength(0);
        ndsClient.updateTrafficImageSession(updateTrafficImageSessionRequest);
    }
}
