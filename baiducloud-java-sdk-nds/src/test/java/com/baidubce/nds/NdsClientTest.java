package com.baidubce.nds;

import com.baidubce.nds.models.CreateAnalysisPathRequest;
import com.baidubce.nds.models.CreateAnalysisPathResponse;
import com.baidubce.nds.models.CreateDiagnoseRequest;
import com.baidubce.nds.models.CreateDiagnoseResponse;
import com.baidubce.nds.models.DeleteAnalysisPathRequest;
import com.baidubce.nds.models.DeleteAnalysisReportRequest;
import com.baidubce.nds.models.GetAnalysisReportRequest;
import com.baidubce.nds.models.GetAnalysisReportResponse;
import com.baidubce.nds.models.GetDiagnosisDetailRequest;
import com.baidubce.nds.models.GetDiagnosisDetailResponse;
import com.baidubce.nds.models.ListDiagnosisRequest;
import com.baidubce.nds.models.ListDiagnosisResponse;
import com.baidubce.nds.models.ListHistoryDiagnosisRequest;
import com.baidubce.nds.models.ListHistoryDiagnosisResponse;
import com.baidubce.nds.models.StartAnalysisRequest;
import com.baidubce.nds.models.StartAnalysisResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;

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
}
